package org.vinicius._1onetoone.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import org.vinicius._1onetoone.entity.Instructor;
import org.vinicius._1onetoone.entity.InstructorDetail;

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

    @Override
    public InstructorDetail findInstructorDetailById(int id) {
        return entityManager.find(InstructorDetail.class, id);
    }

    @Override
    @Transactional
    public void deleteInstructorDetailById(int id) {
        InstructorDetail instructorDetail = findInstructorDetailById(id);

        // remove the associated object reference
        // break bi-directional link
        instructorDetail.getInstructor().setInstructorDetail(null);
        entityManager.remove(instructorDetail);
    }
}
