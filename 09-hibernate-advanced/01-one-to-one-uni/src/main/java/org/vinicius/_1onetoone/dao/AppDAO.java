package org.vinicius._1onetoone.dao;


import org.vinicius._1onetoone.entity.Instructor;

public interface AppDAO {
    void save(Instructor instructor);
    Instructor findById(int id);
    void deleteById(int id);
}
