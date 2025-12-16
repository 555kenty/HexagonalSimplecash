package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Agence;

import java.time.LocalDate;

public interface UpdateAgenceUseCase {

    Agence updateAgence(UpdateAgenceCommand command);

    record UpdateAgenceCommand(
            String id,
            LocalDate dateCreation,
            Long managerId) {
        public UpdateAgenceCommand {
            if (id == null || id.trim().isEmpty()) {
                throw new IllegalArgumentException("L'id ne peut pas être vide");
            }
        }
    }
}
