package fr_shoploc.utilisateur.dto;

public record TokenResponse (
        String accessToken,
        String tokenType,
        long expiresIn
) {}
