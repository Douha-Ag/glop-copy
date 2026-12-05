package fr_shoploc.utilisateur.service;

import fr_shoploc.utilisateur.dto.InscriptionEvent;
import fr_shoploc.utilisateur.dto.InscriptionRecord;
import fr_shoploc.utilisateur.entity.Utilisateur;
import fr_shoploc.utilisateur.exception.EmailException;
import fr_shoploc.utilisateur.kafka.UtilisateurProducer;
import fr_shoploc.utilisateur.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InscriptionService {
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final UtilisateurProducer utilisateurProducer;

    public Utilisateur inscrire(InscriptionRecord request) {
        String email = request.email().trim().toLowerCase();

        if (utilisateurRepository.existsByEmail(email)) {
            throw new EmailException(email);
        }

        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(request.nom());
        utilisateur.setPrenom(request.prenom());
        utilisateur.setEmail(email);
        utilisateur.setTel(request.tel());
        utilisateur.setMotDePasseHashed(passwordEncoder.encode(request.motDePasse()));
        utilisateur.setRole(request.role() == null ? "CLIENT" : request.role());
        Utilisateur enregistrement = utilisateurRepository.save(utilisateur);
        utilisateurProducer.sendMessage(new InscriptionEvent(enregistrement.getId()));

        return enregistrement;
    }
}
