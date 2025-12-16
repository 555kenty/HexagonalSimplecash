package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Client;

public interface AddCompteEpargneUseCase {

    Client addCompteEpargne(AddCompteEpargneCommand command);

    record AddCompteEpargneCommand(
            Long clientId,
            String numeroCompte,
            Double soldeInitial,
            Double tauxRemuneration) {
        public AddCompteEpargneCommand {
            if (clientId == null) {
                throw new IllegalArgumentException("L'id du client ne peut pas être null");
            }
        }
    }
}
