package com.example.simplecash.adapter.out.persistence.repository;

import com.example.simplecash.adapter.out.persistence.entity.ConseillerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConseillerJpaRepository extends JpaRepository<ConseillerEntity, Long> {
}
