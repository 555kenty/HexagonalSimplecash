package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.model.TypeClient;

public interface CreateClientUseCase {

    Client createClient(CreateClientCommand command);

    record CreateClientCommand(
            Long conseillerId,
            String nom,
            String prenom,
            String adresse,
            String codePostal,
            String ville,
            String telephone,
            TypeClient typeClient) {
        public CreateClientCommand {
            if (conseillerId == null) {
                throw new IllegalArgumentException("L'id du conseiller ne peut pas être null");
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
