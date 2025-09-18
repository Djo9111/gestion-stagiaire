package com.ex.suiviactivitesservice;


import com.ex.suiviactivitesservice.entite.Projet;
import com.ex.suiviactivitesservice.entite.ProjetStagiaire;
import com.ex.suiviactivitesservice.entite.Tache;
import com.ex.suiviactivitesservice.service.PojetServiceImpl;
import com.ex.suiviactivitesservice.service.ProjetStagiaireService;
import com.ex.suiviactivitesservice.service.TacheService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(
            TacheService tacheService,
            PojetServiceImpl projetService,
            ProjetStagiaireService projetStagiaireService) {
        return args -> {
            // ⚠️ Remplace ceci par l’appel à ton microservice utilisateur si nécessaire
            for (int encadantid = 1; encadantid <= 5; encadantid++) {
                for (int stagiaireId = 6; stagiaireId <= 10; stagiaireId++) {
                    // Crée 2 projets pour chaque stagiaire
                    for (int i = 1; i <= 2; i++) {
                        Projet projet = new Projet();
                        projet.setTitre("Projet " + i + " - Stagiaire " + stagiaireId);
                        projet.setDescription("Description du projet " + i);
                        projet.setDateDebut(LocalDate.now());
                        projet.setDateFin(LocalDate.now().plusMonths(1));
                        projet.setIdencadrant(stagiaireId);

                        projet.setIdencadrant(encadantid);// à ajuster selon ta logique
                        Projet savedProjet = projetService.save(projet);

                        ProjetStagiaire ps = new ProjetStagiaire();
                        ps.setIdprojet(savedProjet.getIdprojet());
                        ps.setIdstagiaire(stagiaireId);
                        projetStagiaireService.assigner(savedProjet.getIdprojet(), stagiaireId);
                    }

                    // Crée 5 tâches pour chaque stagiaire
                    for (int j = 1; j <= 5; j++) {
                        Tache tache = new Tache();
                        tache.setTitre("Tâche " + j + " - Stagiaire " + stagiaireId);
                        tache.setDescription("Détail tâche " + j);
                        tache.setDateDebut(LocalDate.now());
                        tache.setDateFin(LocalDate.now().plusWeeks(2));
                        tache.setStatut("en attente");
                        tache.setIdstagiaire(stagiaireId);
                        tache.setIdencadrant(encadantid); // à ajuster
                        tache.setIdprojet((j % 2) + 1); // projet 1 ou 2
                        tacheService.save(tache);
                    }
                }
            }
        };
    }
}
