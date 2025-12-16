package com.example.simplecash.domain.model;

import java.time.LocalDate;
import java.util.Objects;

public class CompteCourant extends CompteBancaire {
    private final Double decouvertAutorise;

    private CompteCourant(Builder builder) {
        super(builder.id, builder.numeroCompte, builder.solde, builder.dateOuverture);
        this.decouvertAutorise = builder.decouvertAutorise;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Double getDecouvertAutorise() {
        return decouvertAutorise;
    }

    public boolean peutDebiter(Double montant) {
        return getSolde() - montant >= -decouvertAutorise;
    }

    public CompteCourant debiter(Double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        if (!peutDebiter(montant)) {
            throw new IllegalStateException("Fonds insuffisants");
        }
        return new Builder()
                .id(getId())
                .numeroCompte(getNumeroCompte())
                .solde(getSolde() - montant)
                .dateOuverture(getDateOuverture())
                .decouvertAutorise(this.decouvertAutorise)
                .build();
    }

    public CompteCourant crediter(Double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        return new Builder()
                .id(getId())
                .numeroCompte(getNumeroCompte())
                .solde(getSolde() + montant)
                .dateOuverture(getDateOuverture())
                .decouvertAutorise(this.decouvertAutorise)
                .build();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        CompteCourant that = (CompteCourant) o;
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
        private Double decouvertAutorise = 1000.0;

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

        public Builder decouvertAutorise(Double decouvertAutorise) {
            this.decouvertAutorise = decouvertAutorise;
            return this;
        }

        public CompteCourant build() {
            if (dateOuverture == null) {
                dateOuverture = LocalDate.now();
            }
            return new CompteCourant(this);
        }
    }
}
