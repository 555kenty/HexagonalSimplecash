package com.example.simplecash.adapter.out.persistence;

import com.example.simplecash.adapter.out.persistence.entity.CompteCourantEntity;
import com.example.simplecash.adapter.out.persistence.mapper.ComptePersistenceMapper;
import com.example.simplecash.adapter.out.persistence.repository.CompteCourantJpaRepository;
import com.example.simplecash.domain.model.CompteCourant;
import com.example.simplecash.domain.port.out.CompteCourantPersistencePort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CompteCourantPersistenceAdapter implements CompteCourantPersistencePort {

    private final CompteCourantJpaRepository repository;
    private final ComptePersistenceMapper mapper;

    public CompteCourantPersistenceAdapter(CompteCourantJpaRepository repository,
            ComptePersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public CompteCourant save(CompteCourant compteCourant) {
        CompteCourantEntity entity = mapper.toCompteCourantEntity(compteCourant);
        CompteCourantEntity savedEntity = repository.save(entity);
        return mapper.toCompteCourantDomain(savedEntity);
    }

    @Override
    public Optional<CompteCourant> findById(Long id) {
        return repository.findById(id).map(mapper::toCompteCourantDomain);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }
}
