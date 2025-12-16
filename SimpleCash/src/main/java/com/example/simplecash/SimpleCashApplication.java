package com.example.simplecash;

import com.example.simplecash.adapter.out.persistence.entity.*;
import com.example.simplecash.adapter.out.persistence.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class SimpleCashApplication {

    public static void main(String[] args) {
        SpringApplication.run(SimpleCashApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(ManagerJpaRepository managerRepository,
            AgenceJpaRepository agenceRepository,
            ConseillerJpaRepository conseillerRepository,
            ClientJpaRepository clientRepository) {
        return args -> {
            boolean needSeed = true;
            try {
                needSeed = managerRepository.count() == 0;
            } catch (Exception e) {
                // Table possiblement absente au premier run: on seed quand même.
                needSeed = true;
            }
            if (!needSeed) {
                System.out.println("[INIT] Données déjà présentes — pas de seed.");
                return;
            }
            System.out.println("[INIT] Seeding base SimpleCash (managers/agences/conseillers/clients)…");

            // Managers
            ManagerEntity g1 = new ManagerEntity();
            g1.setNom("Durand");
            g1.setPrenom("Alice");
            g1.setEmail("alice@sc.fr");
            g1.setTelephone("0600000001");
            g1 = managerRepository.save(g1);

            ManagerEntity g2 = new ManagerEntity();
            g2.setNom("Martin");
            g2.setPrenom("Paul");
            g2.setEmail("paul@sc.fr");
            g2.setTelephone("0600000002");
            g2 = managerRepository.save(g2);

            // Agences
            AgenceEntity a1 = new AgenceEntity();
            a1.setId("AG001");
            a1.setDateCreation(LocalDate.now().minusYears(2));
            a1.setManager(g1);
            agenceRepository.save(a1);

            AgenceEntity a2 = new AgenceEntity();
            a2.setId("AG002");
            a2.setDateCreation(LocalDate.now().minusYears(1));
            a2.setManager(g2);
            agenceRepository.save(a2);

            // Conseillers
            ConseillerEntity c11 = new ConseillerEntity();
            c11.setNom("Bernard");
            c11.setPrenom("Luc");
            c11.setEmail("luc@sc.fr");
            c11.setTelephone("0700000001");
            c11.setManager(g1);
            c11 = conseillerRepository.save(c11);

            ConseillerEntity c12 = new ConseillerEntity();
            c12.setNom("Leroy");
            c12.setPrenom("Chloe");
            c12.setEmail("chloe@sc.fr");
            c12.setTelephone("0700000002");
            c12.setManager(g1);
            c12 = conseillerRepository.save(c12);

            ConseillerEntity c21 = new ConseillerEntity();
            c21.setNom("Petit");
            c21.setPrenom("Marc");
            c21.setEmail("marc@sc.fr");
            c21.setTelephone("0700000003");
            c21.setManager(g2);
            c21 = conseillerRepository.save(c21);

            // Clients + comptes + cartes
            createClient(clientRepository, c11, "Dupont", "Jean", TypeClientEntity.PARTICULIER,
                    1500d, 1000d, 500d, 0.03, List.of(TypeCardEntity.VISA_ELECTRON));
            createClient(clientRepository, c11, "Durand", "Emma", TypeClientEntity.ENTREPRISES,
                    10000d, 5000d, 0d, null, List.of(TypeCardEntity.VISA_PREMIER));
            createClient(clientRepository, c12, "Martin", "Sofia", TypeClientEntity.PARTICULIER,
                    800d, 1000d, 300d, 0.03, List.of(TypeCardEntity.VISA_ELECTRON, TypeCardEntity.VISA_PREMIER));
            createClient(clientRepository, c21, "Moreau", "Hugo", TypeClientEntity.PARTICULIER,
                    1200d, 500d, null, null, List.of());
        };
    }

    private static void createClient(ClientJpaRepository clientRepository,
            ConseillerEntity conseiller,
            String nom, String prenom,
            TypeClientEntity type,
            Double soldeCc, Double decouvert,
            Double soldeCe, Double taux,
            List<TypeCardEntity> cartes) {
        ClientEntity client = new ClientEntity();
        client.setNom(nom);
        client.setPrenom(prenom);
        client.setAdresse("1 rue " + nom);
        client.setCodePostal("75000");
        client.setVille("Paris");
        client.setTelephone("0600000000");
        client.setTypeClient(type);
        client.setConseiller(conseiller);

        // Compte courant
        CompteCourantEntity cc = new CompteCourantEntity();
        cc.setNumeroCompte("CC-" + nom.substring(0, 2).toUpperCase() + System.currentTimeMillis() % 10000);
        cc.setDateOuverture(LocalDate.now().minusMonths(3));
        cc.setSolde(soldeCc != null ? soldeCc : 0d);
        if (decouvert != null)
            cc.setDecouvertAutorise(decouvert);
        client.setCompteCourant(cc);

        // Compte épargne (optionnel)
        if (soldeCe != null) {
            CompteEpargneEntity ce = new CompteEpargneEntity();
            ce.setNumeroCompte("CE-" + nom.substring(0, 2).toUpperCase() + System.currentTimeMillis() % 10000);
            ce.setDateOuverture(LocalDate.now().minusMonths(2));
            ce.setSolde(soldeCe);
            if (taux != null)
                ce.setTauxRemuneration(taux);
            client.setCompteEpargne(ce);
        }

        // Cartes
        for (TypeCardEntity typeCard : cartes) {
            CardEntity card = new CardEntity();
            card.setType(typeCard);
            card.setNumeroCarte("4" + (long) (Math.random() * 1_000_000));
            card.setDateExpiration(LocalDate.now().plusYears(4));
            card.setClient(client);
            client.getCartes().add(card);
        }

        clientRepository.save(client);
    }
}
