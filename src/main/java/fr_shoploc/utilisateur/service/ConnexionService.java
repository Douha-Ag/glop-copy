package fr_shoploc.utilisateur.service;
import fr_shoploc.utilisateur.dto.ConnexionRecord;
import fr_shoploc.utilisateur.dto.TokenResponse;
import fr_shoploc.utilisateur.dto.UtilisateurResponse;
import fr_shoploc.utilisateur.entity.Utilisateur;
import fr_shoploc.utilisateur.repository.UtilisateurRepository;
import fr_shoploc.utilisateur.security.JWTService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConnexionService {
    private final AuthenticationManager authenticationManager;
    private final UtilisateurRepository utilisateurRepository;
    private final JWTService jwtService;

    public TokenResponse connecter(ConnexionRecord request) {
        String email = request.email().trim().toLowerCase();

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, request.motDePasse()));

        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable"));

        return new TokenResponse(jwtService.genererToken(utilisateur), "Bearer", jwtService.getExpirationSecondes());
    }

    public UtilisateurResponse moi(String email) {
        return utilisateurRepository.findByEmail(email)
                .map(UtilisateurResponse::from)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable"));
    }
}
