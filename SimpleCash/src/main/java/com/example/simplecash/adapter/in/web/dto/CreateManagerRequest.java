package com.example.simplecash.adapter.in.web.dto;

public record CreateManagerRequest(
        String nom,
        String prenom,
        String email,
        String telephone) {
}
