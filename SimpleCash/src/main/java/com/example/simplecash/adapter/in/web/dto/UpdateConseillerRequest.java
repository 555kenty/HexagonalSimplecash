package com.example.simplecash.adapter.in.web.dto;

public record UpdateConseillerRequest(
        String nom,
        String prenom,
        String email,
        String telephone) {
}
