package org.vinicius._1onetoone.dao;


import org.vinicius._1onetoone.entity.Course;
import org.vinicius._1onetoone.entity.Instructor;
import org.vinicius._1onetoone.entity.InstructorDetail;
import org.vinicius._1onetoone.entity.Student;

import java.util.List;

public interface AppDAO {
    void save(Instructor instructor);
    Instructor findById(int id);
    void deleteById(int id);
    InstructorDetail findInstructorDetailById(int id);
    void deleteInstructorDetailById(int id);
    List<Course> findInstructorWithCourses(int id);
    Instructor findInstructorByIdJoinFetch(int id);
    void updateInstructor(Instructor instructor);
    void updateCourse(Course course);
    Course findCourseById(int id);

    void deleteInstructor(int id);
    void deleteCourse(int id);

    void save(Course course);
    Course findCoursesAndReviewsById(int id);
    void deleteCourses(int id);

    Course findCourseAndStudentsByCourseId(int id);
    Student findStudentAndCoursesByStudentId(int id);
    void updateStudent(Student student);
    void deleteStudentById(int id);
}
