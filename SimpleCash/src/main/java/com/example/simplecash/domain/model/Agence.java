package com.example.simplecash.domain.model;

import java.time.LocalDate;
import java.util.Objects;

public class Agence {
    private final String id;
    private final LocalDate dateCreation;
    private final Long managerId;

    private Agence(Builder builder) {
        this.id = builder.id;
        this.dateCreation = builder.dateCreation;
        this.managerId = builder.managerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Agence withManagerId(Long managerId) {
        return new Builder()
                .id(this.id)
                .dateCreation(this.dateCreation)
                .managerId(managerId)
                .build();
    }

    public void validate() {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant de l'agence ne peut pas être vide");
        }
    }

    // Getters
    public String getId() {
        return id;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public Long getManagerId() {
        return managerId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Agence agence = (Agence) o;
        return Objects.equals(id, agence.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public static class Builder {
        private String id;
        private LocalDate dateCreation;
        private Long managerId;

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder dateCreation(LocalDate dateCreation) {
            this.dateCreation = dateCreation;
            return this;
        }

        public Builder managerId(Long managerId) {
            this.managerId = managerId;
            return this;
        }

        public Agence build() {
            return new Agence(this);
        }
    }
}
