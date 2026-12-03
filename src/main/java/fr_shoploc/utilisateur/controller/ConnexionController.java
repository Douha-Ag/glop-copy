package fr_shoploc.utilisateur.controller;
import fr_shoploc.utilisateur.dto.ConnexionRecord;
import fr_shoploc.utilisateur.dto.TokenResponse;
import fr_shoploc.utilisateur.dto.UtilisateurResponse;
import fr_shoploc.utilisateur.service.ConnexionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class ConnexionController {
    private final ConnexionService connexionService;

    @PostMapping("/login")
    public TokenResponse connecter(@Valid @RequestBody ConnexionRecord request) {
        return connexionService.connecter(request);
    }

    @GetMapping("/me")
    public UtilisateurResponse moi(@AuthenticationPrincipal Jwt jwt) {
        return connexionService.moi(jwt.getSubject());
    }
}
