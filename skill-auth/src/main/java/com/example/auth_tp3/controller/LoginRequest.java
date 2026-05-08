package com.example.auth_tp3.controller; // ⚠️ devrait être .dto

// @Data est une annotation Lombok qui génère automatiquement
// à la compilation :
//   - les getters  (getEmail(), getPassword())
//   - les setters  (setEmail(), setPassword())
//   - toString(), equals(), hashCode()
// Sans Lombok il faudrait écrire toutes ces méthodes à la main
import lombok.Data;

@Data
public class LoginRequest {

    // Ces deux champs correspondent exactement aux clés JSON
    // envoyées par React dans AuthContext.jsx :
    // { "email": "...", "password": "..." }
    // Spring Boot les mappe automatiquement grâce à @RequestBody
    private String email;
    private String password;
}
