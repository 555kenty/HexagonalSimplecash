package com.example.simplecash.domain.model;

import java.time.LocalDate;
import java.util.Objects;

public class Card {
    private final Long id;
    private final TypeCard type;
    private final String numeroCarte;
    private final LocalDate dateExpiration;
    private final Long clientId;

    private Card(Builder builder) {
        this.id = builder.id;
        this.type = builder.type;
        this.numeroCarte = builder.numeroCarte;
        this.dateExpiration = builder.dateExpiration;
        this.clientId = builder.clientId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Card withId(Long id) {
        return new Builder()
                .id(id)
                .type(this.type)
                .numeroCarte(this.numeroCarte)
                .dateExpiration(this.dateExpiration)
                .clientId(this.clientId)
                .build();
    }

    public Card withClientId(Long clientId) {
        return new Builder()
                .id(this.id)
                .type(this.type)
                .numeroCarte(this.numeroCarte)
                .dateExpiration(this.dateExpiration)
                .clientId(clientId)
                .build();
    }

    public void validate() {
        if (type == null) {
            throw new IllegalArgumentException("Le type de carte ne peut pas être null");
        }
        if (numeroCarte == null || numeroCarte.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro de carte ne peut pas être vide");
        }
    }

    public Long getId() {
        return id;
    }

    public TypeCard getType() {
        return type;
    }

    public String getNumeroCarte() {
        return numeroCarte;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public Long getClientId() {
        return clientId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Card card = (Card) o;
        return Objects.equals(id, card.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public static class Builder {
        private Long id;
        private TypeCard type;
        private String numeroCarte;
        private LocalDate dateExpiration;
        private Long clientId;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder type(TypeCard type) {
            this.type = type;
            return this;
        }

        public Builder numeroCarte(String numeroCarte) {
            this.numeroCarte = numeroCarte;
            return this;
        }

        public Builder dateExpiration(LocalDate dateExpiration) {
            this.dateExpiration = dateExpiration;
            return this;
        }

        public Builder clientId(Long clientId) {
            this.clientId = clientId;
            return this;
        }

        public Card build() {
            return new Card(this);
        }
    }
}
