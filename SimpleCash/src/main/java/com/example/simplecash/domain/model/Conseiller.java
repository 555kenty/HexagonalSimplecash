package com.example.simplecash.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Conseiller {
    private final Long id;
    private final String nom;
    private final String prenom;
    private final String email;
    private final String telephone;
    private final Long managerId;
    private final List<Long> clientIds;

    private Conseiller(Builder builder) {
        this.id = builder.id;
        this.nom = builder.nom;
        this.prenom = builder.prenom;
        this.email = builder.email;
        this.telephone = builder.telephone;
        this.managerId = builder.managerId;
        this.clientIds = builder.clientIds != null ? new ArrayList<>(builder.clientIds) : new ArrayList<>();
    }

    public static Builder builder() {
        return new Builder();
    }

    public Conseiller withId(Long id) {
        return new Builder()
                .id(id)
                .nom(this.nom)
                .prenom(this.prenom)
                .email(this.email)
                .telephone(this.telephone)
                .managerId(this.managerId)
                .clientIds(this.clientIds)
                .build();
    }

    public Conseiller withManagerId(Long managerId) {
        return new Builder()
                .id(this.id)
                .nom(this.nom)
                .prenom(this.prenom)
                .email(this.email)
                .telephone(this.telephone)
                .managerId(managerId)
                .clientIds(this.clientIds)
                .build();
    }

    public boolean peutAjouterClient() {
        return this.clientIds.size() < 10;
    }

    public Conseiller ajouterClient(Long clientId) {
        if (!peutAjouterClient()) {
            throw new IllegalStateException("Ce conseiller a déjà 10 clients");
        }
        List<Long> nouveauxClientIds = new ArrayList<>(this.clientIds);
        nouveauxClientIds.add(clientId);
        return new Builder()
                .id(this.id)
                .nom(this.nom)
                .prenom(this.prenom)
                .email(this.email)
                .telephone(this.telephone)
                .managerId(this.managerId)
                .clientIds(nouveauxClientIds)
                .build();
    }

    public void validate() {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        if (prenom == null || prenom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le prénom ne peut pas être vide");
        }
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    public Long getManagerId() {
        return managerId;
    }

    public List<Long> getClientIds() {
        return Collections.unmodifiableList(clientIds);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Conseiller that = (Conseiller) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public static class Builder {
        private Long id;
        private String nom;
        private String prenom;
        private String email;
        private String telephone;
        private Long managerId;
        private List<Long> clientIds = new ArrayList<>();

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder nom(String nom) {
            this.nom = nom;
            return this;
        }

        public Builder prenom(String prenom) {
            this.prenom = prenom;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder telephone(String telephone) {
            this.telephone = telephone;
            return this;
        }

        public Builder managerId(Long managerId) {
            this.managerId = managerId;
            return this;
        }

        public Builder clientIds(List<Long> clientIds) {
            this.clientIds = clientIds != null ? new ArrayList<>(clientIds) : new ArrayList<>();
            return this;
        }

        public Conseiller build() {
            return new Conseiller(this);
        }
    }
}
