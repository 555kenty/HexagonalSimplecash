package com.example.simplecash.domain.exception;

public class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(Double montant) {
        super("Montant invalide: " + montant);
    }

    public InvalidAmountException(String message) {
        super(message);
    }
}
