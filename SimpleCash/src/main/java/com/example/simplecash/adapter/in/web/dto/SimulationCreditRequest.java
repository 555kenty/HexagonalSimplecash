package com.example.simplecash.adapter.in.web.dto;

public record SimulationCreditRequest(
        Double montant,
        Integer dureeMois,
        Double tauxAnnuel,
        Double assuranceAnnuel) {
}
