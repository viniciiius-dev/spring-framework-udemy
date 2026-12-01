package org.desgraca._1thymeleafdemo.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloWorldController {
    // need a controller to show initial HTML form
    @GetMapping("/showform")
    public String showForm(){
        return "helloworld-form";
    }


    // need a controller to process the HTML form

    @GetMapping("/processForm")
    public String processForm(){
        return "helloworld";
    }

    // need a controller method to read form and
    @PostMapping("/processFormVersionTwo")
    public String letsShoutDude(HttpServletRequest request, Model model, @RequestParam String studentName){
        //read the request parameter from the HTML form
        String name = request.getParameter("studentName");
        //convert data to all uppercase
        name = name.toUpperCase();
        //create message
        String message = "Yo! " + name;
        //add message to the model
        model.addAttribute("message", message);
        return "helloworld";
    }
    // add data to the model

}
