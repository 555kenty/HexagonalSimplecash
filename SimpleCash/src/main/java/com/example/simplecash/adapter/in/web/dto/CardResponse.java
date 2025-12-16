package com.example.simplecash.adapter.in.web.dto;

import com.example.simplecash.domain.model.TypeCard;

import java.time.LocalDate;

public record CardResponse(
        Long id,
        TypeCard type,
        String numeroCarte,
        LocalDate dateExpiration,
        Long clientId) {
}
