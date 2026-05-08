package com.example.auth_tp3.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import com.example.auth_tp3.entity.User;

/**
 * Repository pour accès aux données de la table "users" en base de données.
 * <p>
 * Cette interface étend {@link JpaRepository} et fournit automatiquement
 * les opérations CRUD de base sans écrire une seule ligne de SQL :
 * <ul>
 *   <li>{@code save(user)} → INSERT ou UPDATE</li>
 *   <li>{@code findById(id)} → SELECT WHERE id = ?</li>
 *   <li>{@code findAll()} → SELECT * FROM users</li>
 *   <li>{@code delete(user)} → DELETE WHERE id = ?</li>
 *   <li>{@code count()} → SELECT COUNT(*)</li>
 * </ul>
 * </p>
 * <p>
 * Les paramètres génériques :
 * <ul>
 *   <li>{@code User} : l'entité mappée sur la table</li>
 *   <li>{@code Long} : le type de la clé primaire (id)</li>
 * </ul>
 * </p>
 * 
 * @author auth-service
 * @see User
 * @see JpaRepository
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Recherche un utilisateur par son adresse email.
     * <p>
     * Spring Data JPA génère automatiquement la requête SQL à partir du nom
     * de la méthode :
     * {@code SELECT * FROM users WHERE email = ? LIMIT 1}
     * </p>
     * 
     * @param email l'adresse email de l'utilisateur à rechercher (non null)
     * @return un {@link Optional} contenant l'utilisateur trouvé,
     *         ou {@link Optional#empty()} si aucun utilisateur n'a cet email
     * 
     * @see Optional
     */
    Optional<User> findByEmail(@NonNull String email);

    /**
     * Vérifie si un utilisateur existe avec l'adresse email spécifiée.
     * <p>
     * Spring Data JPA génère automatiquement la requête SQL :
     * {@code SELECT COUNT(*) FROM users WHERE email = ?}
     * </p>
     * 
     * @param email l'adresse email à vérifier (non null)
     * @return {@code true} si au moins un utilisateur a cet email,
     *         {@code false} sinon
     */
    boolean existsByEmail(@NonNull String email);
}