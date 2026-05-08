package com.example.auth_tp3;

import com.example.auth_tp3.service.AuthService;
import com.example.auth_tp3.entity.User;
import com.example.auth_tp3.exception.ResourceConflictException;
import com.example.auth_tp3.repository.UserRepository;
import com.example.auth_tp3.service.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.example.auth_tp3.controller.AuthController;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private JwtService jwtService;

    @Test
    void register_retourne201() throws Exception {
        User user = new User();
        user.setEmail("test@example.com");
        user.setNom("Dupont");
        user.setPrenom("Jean");
        user.setRole("apprenant");

        when(authService.register(any(), any(), any(), any(), any()))
            .thenReturn(user);

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "nom": "Dupont",
                        "prenom": "Jean",
                        "email": "test@example.com",
                        "password": "MotDePasse123!",
                        "role": "apprenant"
                    }
                    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Inscription réussie"));
    }

    @Test
    void login_retourne200AvecToken() throws Exception {
        User user = new User();
        user.setEmail("test@example.com");
        user.setNom("Dupont");
        user.setPrenom("Jean");
        user.setRole("apprenant");

        when(authService.login(any(), any()))
            .thenReturn("fake_jwt_token");
        
        when(userRepository.findByEmail("test@example.com"))
            .thenReturn(Optional.of(user));

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "email": "test@example.com",
                        "password": "MotDePasse123!"
                    }
                    """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accessToken").value("fake_jwt_token"))
                .andExpect(jsonPath("$.email").value("test@example.com"))
                .andExpect(jsonPath("$.nom").value("Dupont"))
                .andExpect(jsonPath("$.prenom").value("Jean"))
                .andExpect(jsonPath("$.role").value("apprenant"));
    }

    @Test
    void register_emailDejaUtilise_retourne409() throws Exception {
        when(authService.register(any(), any(), any(), any(), any()))
            .thenThrow(new ResourceConflictException("Email déjà utilisé"));

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "nom": "Dupont",
                        "prenom": "Jean",
                        "email": "test@example.com",
                        "password": "MotDePasse123!",
                        "role": "apprenant"
                    }
                    """))
                .andExpect(status().isConflict());
    }
}