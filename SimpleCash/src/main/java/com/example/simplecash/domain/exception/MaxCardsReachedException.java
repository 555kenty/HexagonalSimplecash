package com.example.simplecash.domain.exception;

public class MaxCardsReachedException extends RuntimeException {
    public MaxCardsReachedException(Long clientId) {
        super("Le client " + clientId + " a déjà atteint le maximum de 2 cartes");
    }
}
