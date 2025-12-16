package com.example.simplecash.domain.exception;

public class AgenceNotFoundException extends RuntimeException {
    public AgenceNotFoundException(String id) {
        super("Agence non trouvée avec l'id: " + id);
    }
}
