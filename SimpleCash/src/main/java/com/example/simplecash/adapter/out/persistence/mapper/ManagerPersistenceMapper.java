package com.example.simplecash.adapter.out.persistence.mapper;

import com.example.simplecash.adapter.out.persistence.entity.ManagerEntity;
import com.example.simplecash.domain.model.Manager;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ManagerPersistenceMapper {

    @Mapping(target = "agenceId", source = "agence.id")
    @Mapping(target = "conseillerIds", expression = "java(mapConseillerIds(entity))")
    Manager toDomain(ManagerEntity entity);

    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "conseillers", ignore = true)
    ManagerEntity toEntity(Manager domain);

    default List<Long> mapConseillerIds(ManagerEntity entity) {
        if (entity.getConseillers() == null)
            return List.of();
        return entity.getConseillers().stream()
                .map(c -> c.getId())
                .collect(Collectors.toList());
    }
}
