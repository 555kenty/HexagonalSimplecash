package com.example.simplecash.adapter.out.persistence.repository;

import com.example.simplecash.adapter.out.persistence.entity.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CardJpaRepository extends JpaRepository<CardEntity, Long> {
    List<CardEntity> findByClientId(Long clientId);
}
