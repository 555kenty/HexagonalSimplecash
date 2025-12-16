package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.model.TypeClient;

public interface UpdateClientUseCase {

    Client updateClient(UpdateClientCommand command);

    record UpdateClientCommand(
            Long id,
            String nom,
            String prenom,
            String adresse,
            String codePostal,
            String ville,
            String telephone,
            TypeClient typeClient) {
        public UpdateClientCommand {
            if (id == null) {
                throw new IllegalArgumentException("L'id ne peut pas être null");
            }
        }
    }
}
