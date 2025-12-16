package com.example.simplecash.domain.port.out;

import com.example.simplecash.domain.model.CompteCourant;

import java.util.Optional;

public interface CompteCourantPersistencePort {

    CompteCourant save(CompteCourant compteCourant);

    Optional<CompteCourant> findById(Long id);

    void deleteById(Long id);

    boolean existsById(Long id);
}
