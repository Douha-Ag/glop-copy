package fr_shoploc.utilisateur.dto;

import fr_shoploc.utilisateur.entity.Utilisateur;

import java.util.UUID;



public record InscriptionEvent (
        // id pour la création de la carte de fidelite
    UUID utilisateurId
){}
