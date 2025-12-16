package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Client;

public interface TransferClientUseCase {

    Client transferClient(TransferClientCommand command);

    record TransferClientCommand(
            Long clientId,
            Long newConseillerId) {
        public TransferClientCommand {
            if (clientId == null) {
                throw new IllegalArgumentException("L'id du client ne peut pas être null");
            }
            if (newConseillerId == null) {
                throw new IllegalArgumentException("L'id du nouveau conseiller ne peut pas être null");
            }
        }
    }
}
