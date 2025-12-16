package com.example.simplecash.adapter.in.web.dto;

public record UpdateManagerRequest(
        String nom,
        String prenom,
        String email,
        String telephone) {
}
