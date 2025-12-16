package com.example.simplecash.adapter.out.persistence;

import com.example.simplecash.adapter.out.persistence.entity.CompteEpargneEntity;
import com.example.simplecash.adapter.out.persistence.mapper.ComptePersistenceMapper;
import com.example.simplecash.adapter.out.persistence.repository.CompteEpargneJpaRepository;
import com.example.simplecash.domain.model.CompteEpargne;
import com.example.simplecash.domain.port.out.CompteEpargnePersistencePort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CompteEpargnePersistenceAdapter implements CompteEpargnePersistencePort {

    private final CompteEpargneJpaRepository repository;
    private final ComptePersistenceMapper mapper;

    public CompteEpargnePersistenceAdapter(CompteEpargneJpaRepository repository,
            ComptePersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public CompteEpargne save(CompteEpargne compteEpargne) {
        CompteEpargneEntity entity = mapper.toCompteEpargneEntity(compteEpargne);
        CompteEpargneEntity savedEntity = repository.save(entity);
        return mapper.toCompteEpargneDomain(savedEntity);
    }

    @Override
    public Optional<CompteEpargne> findById(Long id) {
        return repository.findById(id).map(mapper::toCompteEpargneDomain);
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
