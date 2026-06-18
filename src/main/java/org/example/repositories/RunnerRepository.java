package org.example.repositories;

import org.example.entities.Runner;

import java.util.List;

public interface RunnerRepository {
    void save(Runner runner);

    Runner findById(Long id);

    List<Runner> findAll();

    void delete(Runner user);
}