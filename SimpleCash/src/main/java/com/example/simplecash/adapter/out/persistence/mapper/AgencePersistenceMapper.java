package com.example.simplecash.adapter.out.persistence.mapper;

import com.example.simplecash.adapter.out.persistence.entity.AgenceEntity;
import com.example.simplecash.domain.model.Agence;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AgencePersistenceMapper {

    @Mapping(target = "managerId", source = "manager.id")
    Agence toDomain(AgenceEntity entity);

    @Mapping(target = "manager", ignore = true)
    AgenceEntity toEntity(Agence domain);
}
