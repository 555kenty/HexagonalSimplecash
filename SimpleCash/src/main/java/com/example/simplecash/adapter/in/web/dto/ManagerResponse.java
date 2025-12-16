package com.example.simplecash.adapter.in.web.dto;

public record ManagerResponse(
        Long id,
        String nom,
        String prenom,
        String email,
        String telephone,
        String agenceId) {
}
