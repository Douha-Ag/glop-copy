package fr_shoploc.utilisateur.repository;

import fr_shoploc.utilisateur.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, UUID> {
    boolean existsByEmail(String email);
    Optional<Utilisateur> findByEmail(String email);
}
