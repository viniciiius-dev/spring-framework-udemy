package org.vinicius._1onetoone.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import org.vinicius._1onetoone.entity.Instructor;

import java.util.NoSuchElementException;

@Repository
public class AppDAOImpl implements AppDAO {
    // define field for entityManager
    private EntityManager entityManager;

    // Inject EntityManager
    public AppDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void save(Instructor instructor) {
        entityManager.persist(instructor);
    }

    @Override
    public Instructor findById(int id) {
        Instructor instructor = entityManager.find(Instructor.class, id);
        if (instructor == null){
            throw new NoSuchElementException("Could not find instructor with ID: " + id);
        }
        return instructor;
    }

    @Override
    @Transactional
    public void deleteById(int id) {
        Instructor instructorToRemove = findById(id);
        entityManager.remove(instructorToRemove);
    }

}
