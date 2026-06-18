package org.example;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateUtil;
import org.example.entities.Runner;
import org.example.repositories.RunnerRepository;
import org.example.repositories.RunnerRepositoryImpl;

public class Main {

    public static void main(String[] args) {

        EntityManager em = HibernateUtil
                .getEntityManagerFactory()
                .createEntityManager();


        RunnerRepository runnerRepository =
                new RunnerRepositoryImpl(em);


        // Création d'un utilisateur
        Runner runner = new Runner();

        runner.setFirstName("Lucas");
        runner.setEmail("lucas@test.com");

        // Sauvegarde
        runnerRepository.save(runner);


        // Lecture
        Runner result = runnerRepository.findById(runner.getId());

        System.out.println(
                "Utilisateur trouvé : "
                        + result.getFirstName()
        );


        // Fermeture propre
        em.close();

        HibernateUtil
                .getEntityManagerFactory()
                .close();
    }
}