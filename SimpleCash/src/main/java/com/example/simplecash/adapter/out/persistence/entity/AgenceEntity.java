package com.example.simplecash.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "agence")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgenceEntity {

    @Id
    private String id;

    private LocalDate dateCreation;

    @OneToOne
    @JoinColumn(name = "manager_id")
    private ManagerEntity manager;
}
