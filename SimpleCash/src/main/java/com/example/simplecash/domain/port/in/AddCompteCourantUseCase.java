package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Client;

public interface AddCompteCourantUseCase {

    Client addCompteCourant(AddCompteCourantCommand command);

    record AddCompteCourantCommand(
            Long clientId,
            String numeroCompte,
            Double soldeInitial,
            Double decouvertAutorise) {
        public AddCompteCourantCommand {
            if (clientId == null) {
                throw new IllegalArgumentException("L'id du client ne peut pas être null");
            }
        }
    }
}
