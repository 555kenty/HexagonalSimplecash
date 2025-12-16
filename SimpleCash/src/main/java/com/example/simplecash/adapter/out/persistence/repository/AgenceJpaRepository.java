package com.example.simplecash.adapter.out.persistence.repository;

import com.example.simplecash.adapter.out.persistence.entity.AgenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgenceJpaRepository extends JpaRepository<AgenceEntity, String> {
}
