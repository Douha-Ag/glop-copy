package fr_shoploc.utilisateur.controller;

import fr_shoploc.utilisateur.dto.InscriptionEvent;
import fr_shoploc.utilisateur.dto.InscriptionRecord;
import fr_shoploc.utilisateur.dto.UtilisateurResponse;
import fr_shoploc.utilisateur.kafka.UtilisateurProducer;
import fr_shoploc.utilisateur.service.InscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class InscriptionController {
    private final InscriptionService inscriptionService;


    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UtilisateurResponse inscrire(@Valid @RequestBody InscriptionRecord request){
        return UtilisateurResponse.from(inscriptionService.inscrire(request));


    }



}
