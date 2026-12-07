package org.vinicius._1onetoone.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import org.vinicius._1onetoone.entity.Course;
import org.vinicius._1onetoone.entity.Instructor;
import org.vinicius._1onetoone.entity.InstructorDetail;
import org.vinicius._1onetoone.entity.Student;

import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class AppDAOImpl implements AppDAO {
    // define field for entityManager
    private final EntityManager entityManager;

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
        // break bidirectional link
        instructorDetail.getInstructor().setInstructorDetail(null);
        entityManager.remove(instructorDetail);
    }

    @Override
    public List<Course> findInstructorWithCourses(int id) {
        TypedQuery<Course> query = entityManager.createQuery
                ("FROM Course c WHERE c.instructor.id = :id", Course.class);
        query.setParameter("id", id);

        return query.getResultList();
    }

    @Override
    public Instructor findInstructorByIdJoinFetch(int id) {
        TypedQuery<Instructor> query = entityManager.createQuery(
                "select i from Instructor i "
                        + "JOIN FETCH i.courses "
                        + "JOIN FETCH i.instructorDetail "
                        + "WHERE i.id = :id"
        ,Instructor.class);
        query.setParameter("id", id);
        return query.getSingleResult();
    }

    @Transactional
    @Override
    public void updateInstructor(Instructor instructor) {
        entityManager.merge(instructor);
    }

    @Transactional
    @Override
    public void updateCourse(Course course) {
        entityManager.merge(course);
    }

    @Override
    public Course findCourseById(int id) {
        return entityManager.find(Course.class, id);
    }

    @Transactional
    @Override
    public void deleteInstructor(int id) {
        Instructor tempInstructor = findById(id);
        List<Course> instructorCourses = tempInstructor.getCourses();

        for (Course course : instructorCourses){
            if (course != null){
                course.setInstructor(null);
            }
        }
        entityManager.remove(tempInstructor);

    }
    @Transactional
    @Override
    public void deleteCourse(int courseId){
        Course course = entityManager.find(Course.class, courseId);
        if (course != null){
            entityManager.remove(course);
        }
    }
    @Transactional
    @Override
    public void save(Course course){
        entityManager.persist(course);
    }

    @Override
    public Course findCoursesAndReviewsById(int id) {
        TypedQuery<Course> query = entityManager.createQuery("SELECT c FROM Course c " +
                "JOIN FETCH c.reviews "+
                "WHERE c.id=:id", Course.class);
        query.setParameter("id", id);
        return query.getSingleResult();
    }
    @Transactional
    @Override
    public void deleteCourses(int id) {
        Course courseById = findCourseById(id);
        entityManager.remove(courseById);
    }

    @Override
    public Course findCourseAndStudentsByCourseId(int id) {
        TypedQuery<Course> query = entityManager.createQuery(
                "SELECT c FROM Course c " +
                 "JOIN FETCH c.students " +
                 "WHERE c.id=:id"
                , Course.class);
                query.setParameter("id", id);

        return query.getSingleResult();
    }

    @Override
    public Student findStudentAndCoursesByStudentId(int id) {
        TypedQuery<Student> query = entityManager.createQuery(
                "SELECT s FROM Student s " +
                "JOIN FETCH s.courses " +
                "WHERE s.id=:id", Student.class);
        query.setParameter("id", id);
        return query.getSingleResult();
    }
    @Transactional
    @Override
    public void updateStudent(Student student) {
        entityManager.merge(student);
    }
    @Transactional
    @Override
    public void deleteStudentById(int id) {
        Student student = entityManager.find(Student.class, id);
        if (student != null){
            for (Course course : student.getCourses()){
                course.removeStudent(student);
            }
        }
        entityManager.remove(student);


    }
}
