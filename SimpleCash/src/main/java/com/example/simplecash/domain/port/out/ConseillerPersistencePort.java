package com.example.simplecash.domain.port.out;

import com.example.simplecash.domain.model.Conseiller;

import java.util.List;
import java.util.Optional;

public interface ConseillerPersistencePort {

    Conseiller save(Conseiller conseiller);

    Optional<Conseiller> findById(Long id);

    List<Conseiller> findAll();

    void deleteById(Long id);

    boolean existsById(Long id);
}
