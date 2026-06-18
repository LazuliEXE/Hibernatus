package org.example.config;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.cfg.Configuration;

import java.util.Properties;

public class HibernateUtil {


    private static final EntityManagerFactory emf = buildFactory();


    private static EntityManagerFactory buildFactory() {

        try {

            Properties properties = new Properties();

            properties.load(
                    HibernateUtil.class
                            .getClassLoader()
                            .getResourceAsStream("hibernate.properties")
            );


            Configuration configuration = new Configuration();


            configuration.setProperties(properties);


            // Ajoute tes entités ici
            configuration.addAnnotatedClass(
                    org.example.entities.Runner.class
            );


            return configuration
                    .buildSessionFactory()
                    .unwrap(EntityManagerFactory.class);


        } catch(Exception e) {

            throw new RuntimeException(
                    "Erreur création Hibernate",
                    e
            );
        }
    }


    public static EntityManagerFactory getEntityManagerFactory() {
        return emf;
    }
}