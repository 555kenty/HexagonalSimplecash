package com.example.simplecash.domain.exception;

public class ManagerNotFoundException extends RuntimeException {
    public ManagerNotFoundException(Long id) {
        super("Manager non trouvé avec l'id: " + id);
    }
}
