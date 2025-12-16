package com.example.simplecash.domain.exception;

public class MaxClientsReachedException extends RuntimeException {
    public MaxClientsReachedException(Long conseillerId) {
        super("Le conseiller " + conseillerId + " a déjà atteint le maximum de 10 clients");
    }
}
