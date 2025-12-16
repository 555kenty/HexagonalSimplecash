package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Manager;

public interface UpdateManagerUseCase {

    Manager updateManager(UpdateManagerCommand command);

    record UpdateManagerCommand(
            Long id,
            String nom,
            String prenom,
            String email,
            String telephone) {
        public UpdateManagerCommand {
            if (id == null) {
                throw new IllegalArgumentException("L'id ne peut pas être null");
            }
        }
    }
}
