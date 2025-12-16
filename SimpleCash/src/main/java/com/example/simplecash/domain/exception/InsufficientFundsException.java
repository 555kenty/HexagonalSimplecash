package com.example.simplecash.domain.exception;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(Double soldeActuel, Double montantDemande) {
        super("Fonds insuffisants: solde actuel " + soldeActuel + ", montant demandé " + montantDemande);
    }

    public InsufficientFundsException(String message) {
        super(message);
    }
}
