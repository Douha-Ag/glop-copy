package fr_shoploc.utilisateur.dto;

import fr_shoploc.utilisateur.entity.Utilisateur;

import java.util.UUID;

public record UtilisateurResponse(
        UUID id,
        String nom,
        String prenom,
        String email,
        String tel,
        String role
) {
   public static UtilisateurResponse from(Utilisateur u){
       return new UtilisateurResponse(u.getId(), u.getNom(), u.getPrenom(), u.getEmail(), u.getTel(), u.getRole());
   }

}
