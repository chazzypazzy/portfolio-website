package com.portfolio.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("name", "Chinmoy Kumar Sethy");
        model.addAttribute("role", "Full Stack Java Developer");
        model.addAttribute("location", "Bhubaneswar, Odisha");
        model.addAttribute("skills", new String[]{"Java", "Spring Boot", "HTML", "CSS", "JavaScript", "MySQL"});
        return "index";
    }
}