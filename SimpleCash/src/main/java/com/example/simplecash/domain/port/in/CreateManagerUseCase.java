package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Manager;

public interface CreateManagerUseCase {

    Manager createManager(CreateManagerCommand command);

    record CreateManagerCommand(
            String nom,
            String prenom,
            String email,
            String telephone) {
        public CreateManagerCommand {
            if (nom == null || nom.trim().isEmpty()) {
                throw new IllegalArgumentException("Le nom ne peut pas être vide");
            }
            if (prenom == null || prenom.trim().isEmpty()) {
                throw new IllegalArgumentException("Le prénom ne peut pas être vide");
            }
        }
    }
}
