package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Conseiller;

public interface CreateConseillerUseCase {

    Conseiller createConseiller(CreateConseillerCommand command);

    record CreateConseillerCommand(
            String nom,
            String prenom,
            String email,
            String telephone,
            Long managerId) {
        public CreateConseillerCommand {
            if (nom == null || nom.trim().isEmpty()) {
                throw new IllegalArgumentException("Le nom ne peut pas être vide");
            }
            if (prenom == null || prenom.trim().isEmpty()) {
                throw new IllegalArgumentException("Le prénom ne peut pas être vide");
            }
        }
    }
}
