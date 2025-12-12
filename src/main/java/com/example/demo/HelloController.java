package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {
    @GetMapping("/")// requesting from url
    public String greeting(Model model) {
        String name = "Hassan";
        model.addAttribute("name", name);
        model.addAttribute("className","java");
        model.addAttribute("classCode", 311);
        return "hello";// return hello.html

    }

    @GetMapping("/about")//requesting from url

    public String about() {
return "about";// retuning about from .html

    }
}
