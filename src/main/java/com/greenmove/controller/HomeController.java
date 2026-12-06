package com.greenmove.controller;

import com.greenmove.service.VehiculeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final VehiculeService vehiculeService;

    public HomeController(VehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @GetMapping("/")
    public String accueil(Model model) {
        model.addAttribute("vehicules", vehiculeService.getVehiculesDisponibles());
        return "index";
    }
}
