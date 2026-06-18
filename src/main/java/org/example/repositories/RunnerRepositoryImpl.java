package org.example.repositories;


import jakarta.persistence.EntityManager;
import org.example.entities.Runner;

import java.util.List;

public class RunnerRepositoryImpl
        implements RunnerRepository {


    private EntityManager em;


    public RunnerRepositoryImpl(EntityManager em){
        this.em = em;
    }


    @Override
    public void save(Runner runner){

        em.getTransaction().begin();

        em.persist(runner);

        em.getTransaction().commit();
    }


    @Override
    public Runner findById(Long id){

        return em.find(Runner.class,id);
    }


    @Override
    public List<Runner> findAll(){

        return em.createQuery(
                "FROM Runner",
                Runner.class
        ).getResultList();
    }


    @Override
    public void delete(Runner runner){

        em.remove(runner);
    }
}
