package com.example.simplecash.adapter.in.web.mapper;

import com.example.simplecash.adapter.in.web.dto.*;
import com.example.simplecash.domain.model.Conseiller;
import com.example.simplecash.domain.model.Manager;
import com.example.simplecash.domain.port.in.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ManagerWebMapper {

    ManagerResponse toResponse(Manager manager);

    CreateManagerUseCase.CreateManagerCommand toCreateCommand(CreateManagerRequest request);

    @Mapping(target = "id", source = "id")
    UpdateManagerUseCase.UpdateManagerCommand toUpdateCommand(Long id, UpdateManagerRequest request);

    @Mapping(target = "managerId", source = "managerId")
    AddConseillerToManagerUseCase.AddConseillerToManagerCommand toAddConseillerCommand(Long managerId,
            CreateConseillerRequest request);

    ConseillerResponse toConseillerResponse(Conseiller conseiller);
}
