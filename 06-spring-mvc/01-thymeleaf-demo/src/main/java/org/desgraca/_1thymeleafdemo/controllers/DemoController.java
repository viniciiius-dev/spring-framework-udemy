package org.desgraca._1thymeleafdemo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class DemoController {
    //create mapping for /hello
    @GetMapping("/hello")
    public String sayHello(Model model){
        model.addAttribute("theDate", java.time.LocalDateTime.now());
        return "helloworld";
    }
}
