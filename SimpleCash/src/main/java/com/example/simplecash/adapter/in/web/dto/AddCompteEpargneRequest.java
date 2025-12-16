package com.example.simplecash.adapter.in.web.dto;

public record AddCompteEpargneRequest(
        String numeroCompte,
        Double soldeInitial,
        Double tauxRemuneration) {
}
