package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Agence;

import java.time.LocalDate;

public interface CreateAgenceUseCase {

    Agence createAgence(CreateAgenceCommand command);

    record CreateAgenceCommand(
            String id,
            LocalDate dateCreation,
            Long managerId) {
        public CreateAgenceCommand {
            if (id == null || id.trim().isEmpty()) {
                throw new IllegalArgumentException("L'id ne peut pas être vide");
            }
        }
    }
}
