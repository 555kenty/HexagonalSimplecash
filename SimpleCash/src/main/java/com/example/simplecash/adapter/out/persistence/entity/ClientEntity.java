package com.example.simplecash.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "client")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;

    @Enumerated(EnumType.STRING)
    private TypeClientEntity typeClient;

    @ManyToOne
    @JoinColumn(name = "conseiller_id")
    private ConseillerEntity conseiller;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "compte_courant_id")
    private CompteCourantEntity compteCourant;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "compte_epargne_id")
    private CompteEpargneEntity compteEpargne;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    @Builder.Default
    private List<CardEntity> cartes = new ArrayList<>();
}
