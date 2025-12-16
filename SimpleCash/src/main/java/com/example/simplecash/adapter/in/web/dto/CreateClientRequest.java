package com.example.simplecash.adapter.in.web.dto;

import com.example.simplecash.domain.model.TypeClient;

public record CreateClientRequest(
        String nom,
        String prenom,
        String adresse,
        String codePostal,
        String ville,
        String telephone,
        TypeClient typeClient) {
}
