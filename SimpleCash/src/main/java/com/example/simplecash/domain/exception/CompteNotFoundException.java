package com.example.simplecash.domain.exception;

public class CompteNotFoundException extends RuntimeException {
    public CompteNotFoundException(Long id) {
        super("Compte non trouvé avec l'id: " + id);
    }

    public CompteNotFoundException(String message) {
        super(message);
    }
}
