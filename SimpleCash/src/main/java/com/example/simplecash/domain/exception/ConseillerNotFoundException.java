package com.example.simplecash.domain.exception;

public class ConseillerNotFoundException extends RuntimeException {
    public ConseillerNotFoundException(Long id) {
        super("Conseiller non trouvé avec l'id: " + id);
    }
}
