package com.greenmove.controller;

import com.greenmove.model.StatutReservation;
import com.greenmove.service.ReservationService;
import com.greenmove.service.VehiculeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/rentals")
public class ReservationController {
    private final ReservationService reservationService;
    private final VehiculeService vehiculeService;

    public ReservationController(ReservationService reservationService, VehiculeService vehiculeService) {
        this.reservationService = reservationService;
        this.vehiculeService = vehiculeService;
    }

    @GetMapping
    public String liste(@RequestParam(required = false) StatutReservation statut, Model model) {
        var reservations = statut == null
                ? reservationService.getToutesLesReservations()
                : reservationService.getReservationsParStatut(statut);
        model.addAttribute("reservations", reservations);
        model.addAttribute("statutSelectionne", statut == null ? "" : statut.name());
        return "rentals";
    }

    @GetMapping("/add")
    public String formulaire(Model model) {
        model.addAttribute("vehicules", vehiculeService.getVehiculesDisponibles());
        model.addAttribute("dateMinimum", LocalDate.now());
        return "rental-form";
    }

    @PostMapping("/add")
    public String ajouter(@RequestParam String nom, @RequestParam String email,
                          @RequestParam(required = false) String telephone,
                          @RequestParam int vehiculeId, @RequestParam LocalDate dateDebut,
                          @RequestParam int dureeJours, RedirectAttributes redirect) {
        try {
            reservationService.creerReservation(nom, email, telephone, vehiculeId, dateDebut, dureeJours);
            redirect.addFlashAttribute("success", "La location a été créée. Le véhicule est maintenant indisponible.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/rentals";
    }

    @PostMapping("/{id}/return")
    public String retourner(@PathVariable int id, RedirectAttributes redirect) {
        if (reservationService.retourner(id)) redirect.addFlashAttribute("success", "Véhicule retourné. Il est de nouveau disponible.");
        else redirect.addFlashAttribute("error", "Cette location ne peut pas être clôturée.");
        return "redirect:/rentals";
    }

    @PostMapping("/{id}/cancel")
    public String annuler(@PathVariable int id, RedirectAttributes redirect) {
        if (reservationService.annuler(id)) redirect.addFlashAttribute("success", "Location annulée.");
        else redirect.addFlashAttribute("error", "Cette location ne peut pas être annulée.");
        return "redirect:/rentals";
    }
}
