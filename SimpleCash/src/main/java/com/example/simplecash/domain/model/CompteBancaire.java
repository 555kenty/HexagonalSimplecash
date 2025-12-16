package com.example.simplecash.domain.model;

import java.time.LocalDate;

public abstract class CompteBancaire {
    private final Long id;
    private final String numeroCompte;
    private final Double solde;
    private final LocalDate dateOuverture;

    protected CompteBancaire(Long id, String numeroCompte, Double solde, LocalDate dateOuverture) {
        this.id = id;
        this.numeroCompte = numeroCompte;
        this.solde = solde;
        this.dateOuverture = dateOuverture;
    }

    public Long getId() {
        return id;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }

    public Double getSolde() {
        return solde;
    }

    public LocalDate getDateOuverture() {
        return dateOuverture;
    }

    public void validate() {
        if (numeroCompte == null || numeroCompte.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro de compte ne peut pas être vide");
        }
        if (solde == null) {
            throw new IllegalArgumentException("Le solde ne peut pas être null");
        }
    }
}
