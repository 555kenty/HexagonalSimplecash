package com.example.simplecash.domain.port.out;

import com.example.simplecash.domain.model.CompteEpargne;

import java.util.Optional;

public interface CompteEpargnePersistencePort {

    CompteEpargne save(CompteEpargne compteEpargne);

    Optional<CompteEpargne> findById(Long id);

    void deleteById(Long id);

    boolean existsById(Long id);
}
