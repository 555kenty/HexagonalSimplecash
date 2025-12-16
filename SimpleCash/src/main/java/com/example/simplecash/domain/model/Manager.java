package com.example.simplecash.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Manager {
    private final Long id;
    private final String nom;
    private final String prenom;
    private final String email;
    private final String telephone;
    private final String agenceId;
    private final List<Long> conseillerIds;

    private Manager(Builder builder) {
        this.id = builder.id;
        this.nom = builder.nom;
        this.prenom = builder.prenom;
        this.email = builder.email;
        this.telephone = builder.telephone;
        this.agenceId = builder.agenceId;
        this.conseillerIds = builder.conseillerIds != null ? new ArrayList<>(builder.conseillerIds) : new ArrayList<>();
    }

    public static Builder builder() {
        return new Builder();
    }

    public Manager withId(Long id) {
        return new Builder()
                .id(id)
                .nom(this.nom)
                .prenom(this.prenom)
                .email(this.email)
                .telephone(this.telephone)
                .agenceId(this.agenceId)
                .conseillerIds(this.conseillerIds)
                .build();
    }

    public Manager withAgenceId(String agenceId) {
        return new Builder()
                .id(this.id)
                .nom(this.nom)
                .prenom(this.prenom)
                .email(this.email)
                .telephone(this.telephone)
                .agenceId(agenceId)
                .conseillerIds(this.conseillerIds)
                .build();
    }

    public Manager ajouterConseiller(Long conseillerId) {
        List<Long> nouveauxConseillerIds = new ArrayList<>(this.conseillerIds);
        nouveauxConseillerIds.add(conseillerId);
        return new Builder()
                .id(this.id)
                .nom(this.nom)
                .prenom(this.prenom)
                .email(this.email)
                .telephone(this.telephone)
                .agenceId(this.agenceId)
                .conseillerIds(nouveauxConseillerIds)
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

    public String getAgenceId() {
        return agenceId;
    }

    public List<Long> getConseillerIds() {
        return Collections.unmodifiableList(conseillerIds);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Manager manager = (Manager) o;
        return Objects.equals(id, manager.id);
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
        private String agenceId;
        private List<Long> conseillerIds = new ArrayList<>();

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

        public Builder agenceId(String agenceId) {
            this.agenceId = agenceId;
            return this;
        }

        public Builder conseillerIds(List<Long> conseillerIds) {
            this.conseillerIds = conseillerIds != null ? new ArrayList<>(conseillerIds) : new ArrayList<>();
            return this;
        }

        public Manager build() {
            return new Manager(this);
        }
    }
}
