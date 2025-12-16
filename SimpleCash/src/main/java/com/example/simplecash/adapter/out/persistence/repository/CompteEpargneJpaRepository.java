package com.example.simplecash.adapter.out.persistence.repository;

import com.example.simplecash.adapter.out.persistence.entity.CompteEpargneEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteEpargneJpaRepository extends JpaRepository<CompteEpargneEntity, Long> {
}
