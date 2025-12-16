package com.example.simplecash.domain.port.out;

import com.example.simplecash.domain.model.Agence;

import java.util.List;
import java.util.Optional;

public interface AgencePersistencePort {

    Agence save(Agence agence);

    Optional<Agence> findById(String id);

    List<Agence> findAll();

    void deleteById(String id);

    boolean existsById(String id);
}
