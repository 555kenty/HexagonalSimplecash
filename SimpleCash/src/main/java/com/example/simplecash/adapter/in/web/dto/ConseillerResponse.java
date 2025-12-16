package com.example.simplecash.adapter.in.web.dto;

public record ConseillerResponse(
        Long id,
        String nom,
        String prenom,
        String email,
        String telephone,
        Long managerId) {
}
