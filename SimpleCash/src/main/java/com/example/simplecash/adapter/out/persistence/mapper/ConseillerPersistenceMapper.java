package com.example.simplecash.adapter.out.persistence.mapper;

import com.example.simplecash.adapter.out.persistence.entity.ConseillerEntity;
import com.example.simplecash.domain.model.Conseiller;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ConseillerPersistenceMapper {

    @Mapping(target = "managerId", source = "manager.id")
    @Mapping(target = "clientIds", expression = "java(mapClientIds(entity))")
    Conseiller toDomain(ConseillerEntity entity);

    @Mapping(target = "manager", ignore = true)
    @Mapping(target = "clients", ignore = true)
    ConseillerEntity toEntity(Conseiller domain);

    default List<Long> mapClientIds(ConseillerEntity entity) {
        if (entity.getClients() == null)
            return List.of();
        return entity.getClients().stream()
                .map(c -> c.getId())
                .collect(Collectors.toList());
    }
}
