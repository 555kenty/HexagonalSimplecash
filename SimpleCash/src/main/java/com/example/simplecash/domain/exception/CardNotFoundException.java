package com.example.simplecash.domain.exception;

public class CardNotFoundException extends RuntimeException {
    public CardNotFoundException(Long id) {
        super("Carte non trouvée avec l'id: " + id);
    }
}
