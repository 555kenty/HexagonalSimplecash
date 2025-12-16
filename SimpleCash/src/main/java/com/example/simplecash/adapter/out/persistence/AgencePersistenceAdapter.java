package com.example.simplecash.adapter.out.persistence;

import com.example.simplecash.adapter.out.persistence.entity.AgenceEntity;
import com.example.simplecash.adapter.out.persistence.entity.ManagerEntity;
import com.example.simplecash.adapter.out.persistence.mapper.AgencePersistenceMapper;
import com.example.simplecash.adapter.out.persistence.repository.AgenceJpaRepository;
import com.example.simplecash.adapter.out.persistence.repository.ManagerJpaRepository;
import com.example.simplecash.domain.model.Agence;
import com.example.simplecash.domain.port.out.AgencePersistencePort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class AgencePersistenceAdapter implements AgencePersistencePort {

    private final AgenceJpaRepository repository;
    private final ManagerJpaRepository managerRepository;
    private final AgencePersistenceMapper mapper;

    public AgencePersistenceAdapter(AgenceJpaRepository repository,
            ManagerJpaRepository managerRepository,
            AgencePersistenceMapper mapper) {
        this.repository = repository;
        this.managerRepository = managerRepository;
        this.mapper = mapper;
    }

    @Override
    public Agence save(Agence agence) {
        AgenceEntity entity = mapper.toEntity(agence);

        if (agence.getManagerId() != null) {
            ManagerEntity manager = managerRepository.findById(agence.getManagerId()).orElse(null);
            entity.setManager(manager);
        }

        AgenceEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Agence> findById(String id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Agence> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsById(String id) {
        return repository.existsById(id);
    }
}
