package com.example.simplecash.adapter.in.web.dto;

public record SimulationCreditResponse(
        Double montant,
        Integer dureeMois,
        Double tauxAnnuel,
        Double assuranceAnnuel,
        Double mensualite,
        Double coutTotal) {
}
