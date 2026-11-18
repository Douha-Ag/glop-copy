package fr_shoploc.utilisateur.exception;

public class EmailException extends RuntimeException{
    public EmailException(String email){
        super("Cet adresse mail "+email+" est déjà utilisée !");
    }
}
