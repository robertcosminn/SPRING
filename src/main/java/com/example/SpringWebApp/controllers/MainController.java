package com.example.SpringWebApp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    @RequestMapping("/home/{color}")    //pentru asignarea path variable, punem un nume
    public String home(
            @PathVariable String color, //marchez parametrul pentru care vreau sa primeasca valoarea PathVariable. Acelasi nume de variabila ca in path
            Model page){
        page.addAttribute("username", "Khal Drogo");
        page.addAttribute("color", color);
        return "home.html";
    }
}
