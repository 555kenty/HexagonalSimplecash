package com.example.simplecash.domain.model;

import java.time.LocalDate;
import java.util.Objects;

public class CompteEpargne extends CompteBancaire {
    private final Double tauxRemuneration;

    private CompteEpargne(Builder builder) {
        super(builder.id, builder.numeroCompte, builder.solde, builder.dateOuverture);
        this.tauxRemuneration = builder.tauxRemuneration;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Double getTauxRemuneration() {
        return tauxRemuneration;
    }

    public Double calculerInterets() {
        return getSolde() * tauxRemuneration;
    }

    public CompteEpargne crediter(Double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        return new Builder()
                .id(getId())
                .numeroCompte(getNumeroCompte())
                .solde(getSolde() + montant)
                .dateOuverture(getDateOuverture())
                .tauxRemuneration(this.tauxRemuneration)
                .build();
    }

    public CompteEpargne debiter(Double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        if (getSolde() < montant) {
            throw new IllegalStateException("Fonds insuffisants sur le compte épargne");
        }
        return new Builder()
                .id(getId())
                .numeroCompte(getNumeroCompte())
                .solde(getSolde() - montant)
                .dateOuverture(getDateOuverture())
                .tauxRemuneration(this.tauxRemuneration)
                .build();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        CompteEpargne that = (CompteEpargne) o;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    public static class Builder {
        private Long id;
        private String numeroCompte;
        private Double solde = 0.0;
        private LocalDate dateOuverture;
        private Double tauxRemuneration = 0.03;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder numeroCompte(String numeroCompte) {
            this.numeroCompte = numeroCompte;
            return this;
        }

        public Builder solde(Double solde) {
            this.solde = solde;
            return this;
        }

        public Builder dateOuverture(LocalDate dateOuverture) {
            this.dateOuverture = dateOuverture;
            return this;
        }

        public Builder tauxRemuneration(Double tauxRemuneration) {
            this.tauxRemuneration = tauxRemuneration;
            return this;
        }

        public CompteEpargne build() {
            if (dateOuverture == null) {
                dateOuverture = LocalDate.now();
            }
            return new CompteEpargne(this);
        }
    }
}
