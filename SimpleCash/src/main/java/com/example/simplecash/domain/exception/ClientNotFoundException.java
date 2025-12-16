package com.example.simplecash.domain.exception;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(Long id) {
        super("Client non trouvé avec l'id: " + id);
    }
}
