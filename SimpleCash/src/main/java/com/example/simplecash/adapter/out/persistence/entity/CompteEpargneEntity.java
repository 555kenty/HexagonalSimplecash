package com.example.simplecash.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "compte_epargne")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompteEpargneEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroCompte;
    private Double solde;
    private LocalDate dateOuverture;

    @Builder.Default
    private Double tauxRemuneration = 0.03;
}
