package com.example.simplecash.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "conseiller")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConseillerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String telephone;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private ManagerEntity manager;

    @OneToMany(mappedBy = "conseiller", cascade = CascadeType.ALL)
    @Builder.Default
    private List<ClientEntity> clients = new ArrayList<>();

    public boolean peutAjouterClient() {
        return this.clients.size() < 10;
    }
}
