package com.example.simplecash.domain.port.in;

public interface EffectuerVirementUseCase {

    void effectuerVirement(EffectuerVirementCommand command);

    record EffectuerVirementCommand(
            Long clientSourceId,
            Long clientDestId,
            Double montant) {
        public EffectuerVirementCommand {
            if (clientSourceId == null) {
                throw new IllegalArgumentException("L'id du client source ne peut pas être null");
            }
            if (clientDestId == null) {
                throw new IllegalArgumentException("L'id du client destination ne peut pas être null");
            }
            if (montant == null || montant <= 0) {
                throw new IllegalArgumentException("Le montant doit être positif");
            }
        }
    }
}
