package com.thymeleaf.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class MahasiswaController {

    @Autowired
    private MahasiswaRepository repository;

    @GetMapping("/hadir")
    public String tampilkanTabel(Model model) {
        model.addAttribute("listHadir", repository.findByHadirTrue());
        model.addAttribute("listTidakHadir", repository.findByHadirFalse());
        
        return "all";

        
    }
}