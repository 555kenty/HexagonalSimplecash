package com.example.simplecash.adapter.in.web.mapper;

import com.example.simplecash.adapter.in.web.dto.*;
import com.example.simplecash.domain.model.Agence;
import com.example.simplecash.domain.port.in.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AgenceWebMapper {

    AgenceResponse toResponse(Agence agence);

    CreateAgenceUseCase.CreateAgenceCommand toCreateCommand(CreateAgenceRequest request);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "dateCreation", source = "request.dateCreation")
    @Mapping(target = "managerId", source = "request.managerId")
    UpdateAgenceUseCase.UpdateAgenceCommand toUpdateCommand(String id, UpdateAgenceRequest request);
}
