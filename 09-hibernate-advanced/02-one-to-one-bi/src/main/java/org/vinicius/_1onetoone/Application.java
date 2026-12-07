package org.vinicius._1onetoone;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.vinicius._1onetoone.dao.AppDAO;
import org.vinicius._1onetoone.entity.Instructor;
import org.vinicius._1onetoone.entity.InstructorDetail;

@SpringBootApplication
public class Application {



    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO){
        return runner -> {
//            createInstructor(appDAO);
//            System.out.println(appDAO.findById(1).toString());
//            appDAO.deleteById(1);
//            System.out.println(appDAO.findById(1).toString());
            InstructorDetail instructorDetail = findInstructorDetail(appDAO, 3);
            System.out.println(instructorDetail.getInstructor().getFirstName());

            deleteInstructorDetail(3, appDAO);

            instructorDetail = findInstructorDetail(appDAO, 3);
            System.out.println(instructorDetail.getInstructor().getFirstName());
        };
    }

    private void deleteInstructorDetail(int id, AppDAO appDAO){
        appDAO.deleteInstructorDetailById(id);
    }


    private void createInstructor(AppDAO appDAO){
        Instructor tempInstructor = new Instructor("vinicius", "vasconcelos", "vinicius@gmail.com");
        InstructorDetail tempInstructorDetail = new InstructorDetail("youtube.com/vinicius", "guitarra");
        tempInstructor.setInstructorDetail(tempInstructorDetail);
        // save instructor
        appDAO.save(tempInstructor);
        System.out.println("done");
    }
    private InstructorDetail findInstructorDetail(AppDAO appDAO, int id){

        return appDAO.findInstructorDetailById(id);
    }

}
