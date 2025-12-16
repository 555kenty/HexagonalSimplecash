package com.example.simplecash.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Client {
    private final Long id;
    private final String nom;
    private final String prenom;
    private final String adresse;
    private final String codePostal;
    private final String ville;
    private final String telephone;
    private final TypeClient typeClient;
    private final Long conseillerId;
    private final CompteCourant compteCourant;
    private final CompteEpargne compteEpargne;
    private final List<Card> cartes;

    private Client(Builder builder) {
        this.id = builder.id;
        this.nom = builder.nom;
        this.prenom = builder.prenom;
        this.adresse = builder.adresse;
        this.codePostal = builder.codePostal;
        this.ville = builder.ville;
        this.telephone = builder.telephone;
        this.typeClient = builder.typeClient;
        this.conseillerId = builder.conseillerId;
        this.compteCourant = builder.compteCourant;
        this.compteEpargne = builder.compteEpargne;
        this.cartes = builder.cartes != null ? new ArrayList<>(builder.cartes) : new ArrayList<>();
    }

    public static Builder builder() {
        return new Builder();
    }

    public Client withId(Long id) {
        return new Builder()
                .id(id)
                .nom(this.nom)
                .prenom(this.prenom)
                .adresse(this.adresse)
                .codePostal(this.codePostal)
                .ville(this.ville)
                .telephone(this.telephone)
                .typeClient(this.typeClient)
                .conseillerId(this.conseillerId)
                .compteCourant(this.compteCourant)
                .compteEpargne(this.compteEpargne)
                .cartes(this.cartes)
                .build();
    }

    public Client withCompteCourant(CompteCourant compteCourant) {
        return new Builder()
                .id(this.id)
                .nom(this.nom)
                .prenom(this.prenom)
                .adresse(this.adresse)
                .codePostal(this.codePostal)
                .ville(this.ville)
                .telephone(this.telephone)
                .typeClient(this.typeClient)
                .conseillerId(this.conseillerId)
                .compteCourant(compteCourant)
                .compteEpargne(this.compteEpargne)
                .cartes(this.cartes)
                .build();
    }

    public Client withCompteEpargne(CompteEpargne compteEpargne) {
        return new Builder()
                .id(this.id)
                .nom(this.nom)
                .prenom(this.prenom)
                .adresse(this.adresse)
                .codePostal(this.codePostal)
                .ville(this.ville)
                .telephone(this.telephone)
                .typeClient(this.typeClient)
                .conseillerId(this.conseillerId)
                .compteCourant(this.compteCourant)
                .compteEpargne(compteEpargne)
                .cartes(this.cartes)
                .build();
    }

    public Client withConseillerId(Long conseillerId) {
        return new Builder()
                .id(this.id)
                .nom(this.nom)
                .prenom(this.prenom)
                .adresse(this.adresse)
                .codePostal(this.codePostal)
                .ville(this.ville)
                .telephone(this.telephone)
                .typeClient(this.typeClient)
                .conseillerId(conseillerId)
                .compteCourant(this.compteCourant)
                .compteEpargne(this.compteEpargne)
                .cartes(this.cartes)
                .build();
    }

    public Client ajouterCarte(Card carte) {
        if (this.cartes.size() >= 2) {
            throw new IllegalStateException("Un client ne peut pas posséder plus de 2 cartes");
        }
        List<Card> nouvellesCartes = new ArrayList<>(this.cartes);
        nouvellesCartes.add(carte.withClientId(this.id));
        return new Builder()
                .id(this.id)
                .nom(this.nom)
                .prenom(this.prenom)
                .adresse(this.adresse)
                .codePostal(this.codePostal)
                .ville(this.ville)
                .telephone(this.telephone)
                .typeClient(this.typeClient)
                .conseillerId(this.conseillerId)
                .compteCourant(this.compteCourant)
                .compteEpargne(this.compteEpargne)
                .cartes(nouvellesCartes)
                .build();
    }

    public Double getPlafondDecouvert() {
        return this.typeClient == TypeClient.ENTREPRISES ? -50000.0 : -5000.0;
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

    public String getAdresse() {
        return adresse;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public String getVille() {
        return ville;
    }

    public String getTelephone() {
        return telephone;
    }

    public TypeClient getTypeClient() {
        return typeClient;
    }

    public Long getConseillerId() {
        return conseillerId;
    }

    public CompteCourant getCompteCourant() {
        return compteCourant;
    }

    public CompteEpargne getCompteEpargne() {
        return compteEpargne;
    }

    public List<Card> getCartes() {
        return Collections.unmodifiableList(cartes);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Client client = (Client) o;
        return Objects.equals(id, client.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public static class Builder {
        private Long id;
        private String nom;
        private String prenom;
        private String adresse;
        private String codePostal;
        private String ville;
        private String telephone;
        private TypeClient typeClient;
        private Long conseillerId;
        private CompteCourant compteCourant;
        private CompteEpargne compteEpargne;
        private List<Card> cartes = new ArrayList<>();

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

        public Builder adresse(String adresse) {
            this.adresse = adresse;
            return this;
        }

        public Builder codePostal(String codePostal) {
            this.codePostal = codePostal;
            return this;
        }

        public Builder ville(String ville) {
            this.ville = ville;
            return this;
        }

        public Builder telephone(String telephone) {
            this.telephone = telephone;
            return this;
        }

        public Builder typeClient(TypeClient typeClient) {
            this.typeClient = typeClient;
            return this;
        }

        public Builder conseillerId(Long conseillerId) {
            this.conseillerId = conseillerId;
            return this;
        }

        public Builder compteCourant(CompteCourant compteCourant) {
            this.compteCourant = compteCourant;
            return this;
        }

        public Builder compteEpargne(CompteEpargne compteEpargne) {
            this.compteEpargne = compteEpargne;
            return this;
        }

        public Builder cartes(List<Card> cartes) {
            this.cartes = cartes != null ? new ArrayList<>(cartes) : new ArrayList<>();
            return this;
        }

        public Client build() {
            return new Client(this);
        }
    }
}
