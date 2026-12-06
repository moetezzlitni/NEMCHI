package com.greenmove.controller;

import com.greenmove.service.ReservationService;
import com.greenmove.service.VehiculeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    private final VehiculeService vehiculeService;
    private final ReservationService reservationService;

    public DashboardController(VehiculeService vehiculeService, ReservationService reservationService) {
        this.vehiculeService = vehiculeService;
        this.reservationService = reservationService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalVehicules", vehiculeService.compterTotal());
        model.addAttribute("disponibles", vehiculeService.compterDisponibles());
        model.addAttribute("locationsActives", reservationService.compterEnCours());
        model.addAttribute("chiffreAffaires", reservationService.chiffreAffaires());
        model.addAttribute("dernieresReservations", reservationService.getToutesLesReservations().stream().limit(5).toList());
        return "dashboard";
    }
}
