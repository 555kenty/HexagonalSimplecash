package com.example.simplecash.adapter.in.web.dto;

public record AddCompteCourantRequest(
        String numeroCompte,
        Double soldeInitial,
        Double decouvertAutorise) {
}
