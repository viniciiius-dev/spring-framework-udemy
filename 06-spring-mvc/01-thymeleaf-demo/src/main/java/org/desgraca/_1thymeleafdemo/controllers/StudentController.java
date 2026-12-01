package org.desgraca._1thymeleafdemo.controllers;

import org.desgraca._1thymeleafdemo.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController {

    @Value("${countries}")
    private List<String> countries;

    @Value("${operatingSystems}")
    private List<String> operatingSystems;

    @Value("${programmingLanguages}")
    private List<String> programmingLanguages;

    @GetMapping("/showStudentForm")
    public String showForm(Model model){
        Student student = new Student();
        model.addAttribute("student", student);
        model.addAttribute("countries", countries);
        model.addAttribute("programmingLanguages", programmingLanguages);
        model.addAttribute("operatingSystems", operatingSystems);
        return "student-form";

    }

    @PostMapping("/processStudentForm")
    public String processForm(@ModelAttribute("student") Student student){
        // log the input data
        System.out.println("The student: " + student.getFirstName() + " " + student.getLastName());
        return "student-confirmation";
    }


}
