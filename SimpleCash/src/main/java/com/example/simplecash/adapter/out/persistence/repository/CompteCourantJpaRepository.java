package com.example.simplecash.adapter.out.persistence.repository;

import com.example.simplecash.adapter.out.persistence.entity.CompteCourantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteCourantJpaRepository extends JpaRepository<CompteCourantEntity, Long> {
}
