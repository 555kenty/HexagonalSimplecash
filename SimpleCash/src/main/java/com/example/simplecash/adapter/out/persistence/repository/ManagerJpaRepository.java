package com.example.simplecash.adapter.out.persistence.repository;

import com.example.simplecash.adapter.out.persistence.entity.ManagerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ManagerJpaRepository extends JpaRepository<ManagerEntity, Long> {
}
