package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Card;
import com.example.simplecash.domain.model.TypeCard;

import java.time.LocalDate;

public interface CreateCardUseCase {

    Card createCard(CreateCardCommand command);

    record CreateCardCommand(
            Long clientId,
            TypeCard type,
            String numeroCarte,
            LocalDate dateExpiration) {
        public CreateCardCommand {
            if (clientId == null) {
                throw new IllegalArgumentException("L'id du client ne peut pas être null");
            }
            if (type == null) {
                throw new IllegalArgumentException("Le type de carte ne peut pas être null");
            }
        }
    }
}
