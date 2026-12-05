package fr_shoploc.utilisateur.service;

import fr_shoploc.utilisateur.dto.InscriptionEvent;
import fr_shoploc.utilisateur.dto.InscriptionRecord;
import fr_shoploc.utilisateur.entity.Utilisateur;
import fr_shoploc.utilisateur.exception.EmailException;
import fr_shoploc.utilisateur.kafka.UtilisateurProducer;
import fr_shoploc.utilisateur.repository.UtilisateurRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class InscriptionServiceTest {
    @Mock
    private UtilisateurRepository utilisateurRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private InscriptionService inscriptionService;
    @Mock
    private UtilisateurProducer utilisateurProducer;

    private final InscriptionRecord request = new InscriptionRecord("Test", "Douha","Doha@mail.fr", "0765342100","azerty123", null);
    @Test
    void inscrire_creerClientAvecMotDePasseHache(){
        when(utilisateurRepository.existsByEmail("doha@mail.fr")).thenReturn(false);
        when(passwordEncoder.encode("azerty123")).thenReturn("hash");
        when(utilisateurRepository.save(any(Utilisateur.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Utilisateur resultat = inscriptionService.inscrire(request);

        assertThat(resultat.getEmail()).isEqualTo("doha@mail.fr");
        assertThat(resultat.getMotDePasseHashed()).isEqualTo("hash");
        assertThat(resultat.getRole()).isEqualTo("CLIENT");
        verify(utilisateurProducer).sendMessage(any(InscriptionEvent.class));
    }
    @Test
    void inscrire_emailDejaUtilise_leveUneException() {
        when(utilisateurRepository.existsByEmail("doha@mail.fr")).thenReturn(true);

        assertThatThrownBy(() -> inscriptionService.inscrire(request))
                .isInstanceOf(EmailException.class);

        verify(utilisateurRepository, never()).save(any());
        verify(utilisateurProducer, never()).sendMessage(any());
    }
}
