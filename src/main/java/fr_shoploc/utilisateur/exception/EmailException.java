package fr_shoploc.utilisateur.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class EmailException extends RuntimeException{
    public EmailException(String email){
        super("Cet adresse mail "+email+" est déjà utilisée !");
    }
}
