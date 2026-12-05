package fr_shoploc.utilisateur.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;


public record InscriptionRecord(
        @NotBlank @Size(max = 50) String nom,
        @NotBlank @Size(max = 50) String prenom,
        @NotBlank @Email @Size(max = 100) String email,
        @Size(max = 10) String tel,
        @NotBlank @Size(min = 8, max = 72) String motDePasse,
        @Pattern(regexp = "CLIENT|COMMERCANT") String role
) {}

