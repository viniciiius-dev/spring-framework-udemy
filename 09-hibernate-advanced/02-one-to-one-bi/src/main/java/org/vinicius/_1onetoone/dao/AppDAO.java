package org.vinicius._1onetoone.dao;


import org.vinicius._1onetoone.entity.Instructor;
import org.vinicius._1onetoone.entity.InstructorDetail;

public interface AppDAO {
    void save(Instructor instructor);
    Instructor findById(int id);
    void deleteById(int id);
    InstructorDetail findInstructorDetailById(int id);
    void deleteInstructorDetailById(int id);
}
