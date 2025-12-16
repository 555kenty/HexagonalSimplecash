package com.example.simplecash.adapter.in.web.dto;

public record CreateConseillerRequest(
        String nom,
        String prenom,
        String email,
        String telephone,
        Long managerId) {
}
