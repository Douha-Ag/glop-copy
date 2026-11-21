package fr_shoploc.utilisateur.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ConnexionRecord (
    @NotBlank @Email String email,
    @NotBlank String motDePasse
){}
