package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Conseiller;

public interface UpdateConseillerUseCase {

    Conseiller updateConseiller(UpdateConseillerCommand command);

    record UpdateConseillerCommand(
            Long id,
            String nom,
            String prenom,
            String email,
            String telephone) {
        public UpdateConseillerCommand {
            if (id == null) {
                throw new IllegalArgumentException("L'id ne peut pas être null");
            }
        }
    }
}
