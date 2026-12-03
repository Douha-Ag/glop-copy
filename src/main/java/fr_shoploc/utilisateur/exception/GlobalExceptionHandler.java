package fr_shoploc.utilisateur.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // Inscription : email déjà utilisé → 409
    @ExceptionHandler(EmailException.class)
    public ProblemDetail emailDejaUtilise(EmailException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    // Formulaire invalide (inscription ou connexion) → 400 avec le détail des champs
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail donneesInvalides(MethodArgumentNotValidException e) {
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Données invalides");
        Map<String, String> erreurs = new HashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(erreur -> erreurs.put(erreur.getField(), erreur.getDefaultMessage()));
        probleme.setProperty("erreurs", erreurs);
        return probleme;
    }
    // Connexion : mauvais email ou mot de passe → 401
     @ExceptionHandler(BadCredentialsException.class)
    public ProblemDetail identifiantsInvalides() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect");
    }

    // /me : utilisateur du token introuvable → 404
    @ExceptionHandler(UsernameNotFoundException.class)
    public ProblemDetail utilisateurIntrouvable() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, "Utilisateur introuvable");
    }

}
