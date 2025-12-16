package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Conseiller;

public interface AddConseillerToManagerUseCase {

    Conseiller addConseillerToManager(AddConseillerToManagerCommand command);

    record AddConseillerToManagerCommand(
            Long managerId,
            String nom,
            String prenom,
            String email,
            String telephone) {
        public AddConseillerToManagerCommand {
            if (managerId == null) {
                throw new IllegalArgumentException("L'id du manager ne peut pas être null");
            }
            if (nom == null || nom.trim().isEmpty()) {
                throw new IllegalArgumentException("Le nom ne peut pas être vide");
            }
            if (prenom == null || prenom.trim().isEmpty()) {
                throw new IllegalArgumentException("Le prénom ne peut pas être vide");
            }
        }
    }
}
