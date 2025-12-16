package com.example.simplecash.adapter.out.persistence;

import com.example.simplecash.adapter.out.persistence.entity.ClientEntity;
import com.example.simplecash.adapter.out.persistence.entity.ConseillerEntity;
import com.example.simplecash.adapter.out.persistence.mapper.ClientPersistenceMapper;
import com.example.simplecash.adapter.out.persistence.repository.ClientJpaRepository;
import com.example.simplecash.adapter.out.persistence.repository.ConseillerJpaRepository;
import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.port.out.ClientPersistencePort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ClientPersistenceAdapter implements ClientPersistencePort {

    private final ClientJpaRepository repository;
    private final ConseillerJpaRepository conseillerRepository;
    private final ClientPersistenceMapper mapper;

    public ClientPersistenceAdapter(ClientJpaRepository repository,
            ConseillerJpaRepository conseillerRepository,
            ClientPersistenceMapper mapper) {
        this.repository = repository;
        this.conseillerRepository = conseillerRepository;
        this.mapper = mapper;
    }

    @Override
    public Client save(Client client) {
        ClientEntity entity = mapper.toEntity(client);

        if (client.getConseillerId() != null) {
            ConseillerEntity conseiller = conseillerRepository.findById(client.getConseillerId()).orElse(null);
            entity.setConseiller(conseiller);
        }

        ClientEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Client> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Client> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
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
