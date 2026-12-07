package org.vinicius._1onetoone;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.vinicius._1onetoone.dao.AppDAO;
import org.vinicius._1onetoone.entity.*;

import java.util.List;

@SpringBootApplication
public class Application {



    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO){
        return runner -> {
            Course coursesAndStudents = appDAO.findCourseAndStudentsByCourseId(11);
            Student studentAndCourse = appDAO.findStudentAndCoursesByStudentId(1);

            appDAO.deleteStudentById(1);
        };
    }


    private void createCourseAndStudents(AppDAO appDAO){
        Course tempCourse = new Course("Spring Boot Course");
        tempCourse.addStudent(new Student("Vinicius", "Vasconcelos", "vasconcelos@gmail.com"));
        tempCourse.addStudent(new Student("Arthur", "Santos", "arthursantos@gmail.com"));

        appDAO.save(tempCourse);


    }

    private void addCoursesToStudent(Student student){
        student.addCourse(new Course("ai q sei la oq"));

    }

    private void deleteCoursesAndReview(AppDAO appDAO, int id){
        appDAO.deleteCourses(id);
    }

    private void createCourseAndReviews(AppDAO appDAO){
        Course course = new Course("Curso de final fantasy 7 remake");
        course.addReview(new Review("Muito bom."));
        course.addReview(new Review("Perfeito"));

        // save the course and leverage cascade all
        appDAO.save(course);
    }

    private void findCoursesForInstructor(int id, AppDAO appDAO){
        System.out.println(appDAO.findInstructorWithCourses(id));
        System.out.println("Finding instructor by ID: "+ id);
        Instructor instructor = appDAO.findById(id);
        System.out.println("Instructor: " + instructor);
        System.out.println("Finding courses for instructor id: "+ id);
        List<Course> courses = appDAO.findInstructorWithCourses(id);
        System.out.println(courses);
    }

    private void updateInstructor(int id, AppDAO appDAO){
        System.out.println("ID: " + id);
        Instructor tempInstructor = appDAO.findById(id);

        System.out.println(tempInstructor);

        tempInstructor.setFirstName("Carlos");
        tempInstructor.setLastName("Roberto");
        tempInstructor.setEmail("carlos.roberto@gmail.com");

        System.out.println(tempInstructor);
        appDAO.updateInstructor(tempInstructor);
    }

    private void deleteInstructorDetail(int id, AppDAO appDAO){
        appDAO.deleteInstructorDetailById(id);
    }


    private void createInstructor(AppDAO appDAO){
//        Instructor tempInstructor = new Instructor("Vinicius", "Vasconcelos", "vinicius@gmail.com");
//        InstructorDetail tempInstructorDetail = new InstructorDetail("youtube.com/vinicius", "guitarra");
//        tempInstructor.setInstructorDetail(tempInstructorDetail);
//        // save instructor
//        appDAO.save(tempInstructor);
//        System.out.println("done");
    }
    private InstructorDetail findInstructorDetail(AppDAO appDAO, int id){

        return appDAO.findInstructorDetailById(id);
    }

    private void createInstructorWithCourses(AppDAO appDAO){
        Instructor tempInstructor = new Instructor("vinicius", "vasconcelos", "vinicius@gmail.com");
        InstructorDetail tempInstructorDetail = new InstructorDetail("youtube.com/vinicius", "guitarra");
        Course course1 = new Course("Spring Boot Course");
        Course course2 = new Course("Guitar Course");
        Course course3 = new Course("Sweep Picking Master class Course");


        tempInstructor.setInstructorDetail(tempInstructorDetail);
        tempInstructor.addCourse(course1, course2, course3);


        appDAO.save(tempInstructor);
    }
//    private void findInstructorWithCourses(AppDAO appDAO){
//        int theId=1;
//        Instructor instructor = appDAO.findById(1);
//        System.out.println(instructor);
//        System.out.println(instructor.getCourses());
//    }

    private void updateCourse(int courseId, AppDAO appDAO){
        Course courseToUpdate = appDAO.findCourseById(courseId);
        System.out.println(courseToUpdate);

        courseToUpdate.setTitle("slap bass course");
        appDAO.updateCourse(courseToUpdate);
        System.out.println(courseToUpdate);
    }
}
