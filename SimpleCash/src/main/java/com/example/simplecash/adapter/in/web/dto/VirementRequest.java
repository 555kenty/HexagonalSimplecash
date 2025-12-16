package com.example.simplecash.adapter.in.web.dto;

public record VirementRequest(
        Long clientSourceId,
        Long clientDestId,
        Double montant) {
}
