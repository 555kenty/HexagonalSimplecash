package com.example.simplecash.domain.port.in;

public interface SimulerCreditUseCase {

    SimulationCreditResult simulerCredit(SimulerCreditCommand command);

    record SimulerCreditCommand(
            Double montant,
            Integer dureeMois,
            Double tauxAnnuel,
            Double assuranceAnnuel) {
        public SimulerCreditCommand {
            if (montant == null || montant <= 0) {
                throw new IllegalArgumentException("Le montant doit être positif");
            }
            if (dureeMois == null || dureeMois <= 0) {
                throw new IllegalArgumentException("La durée doit être positive");
            }
            if (tauxAnnuel == null || tauxAnnuel < 0) {
                throw new IllegalArgumentException("Le taux annuel ne peut pas être négatif");
            }
        }
    }

    record SimulationCreditResult(
            Double montant,
            Integer dureeMois,
            Double tauxAnnuel,
            Double assuranceAnnuel,
            Double mensualite,
            Double coutTotal) {
    }
}
