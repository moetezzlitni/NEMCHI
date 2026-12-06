package com.greenmove.controller;

import com.greenmove.model.*;
import com.greenmove.service.ReservationService;
import com.greenmove.service.VehiculeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/vehicles")
public class VehiculeController {
    private final VehiculeService vehiculeService;
    private final ReservationService reservationService;

    public VehiculeController(VehiculeService vehiculeService, ReservationService reservationService) {
        this.vehiculeService = vehiculeService;
        this.reservationService = reservationService;
    }

    @GetMapping
    public String liste(@RequestParam(required = false) String type, Model model) {
        var vehicules = vehiculeService.getTousLesVehicules();
        if (type != null && !type.isBlank()) {
            vehicules = vehicules.stream().filter(v -> v.getClass().getSimpleName().equals(type)).toList();
        }
        model.addAttribute("vehicules", vehicules);
        model.addAttribute("typeSelectionne", type == null ? "" : type);
        return "vehicles";
    }

    @GetMapping("/add")
    public String formulaireAjout() { return "vehicle-form"; }

    @PostMapping("/add")
    public String ajouter(@RequestParam String type, @RequestParam String marque,
                          @RequestParam String modele, @RequestParam double prixJournalier,
                          @RequestParam int autonomieKm, @RequestParam(defaultValue = "2") int nbPlaces,
                          RedirectAttributes redirect) {
        try {
            if (marque.isBlank() || modele.isBlank() || prixJournalier <= 0 || autonomieKm <= 0) {
                throw new IllegalArgumentException("Vérifiez les champs : les prix et l'autonomie doivent être positifs.");
            }
            vehiculeService.ajouter(creerVehicule(type, marque, modele, prixJournalier, autonomieKm, nbPlaces));
            redirect.addFlashAttribute("success", "Le véhicule a été ajouté avec succès.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/vehicles";
    }

    @GetMapping("/edit/{id}")
    public String formulaireModification(@PathVariable int id, Model model, RedirectAttributes redirect) {
        var vehicule = vehiculeService.trouverParId(id);
        if (vehicule.isEmpty()) {
            redirect.addFlashAttribute("error", "Véhicule introuvable.");
            return "redirect:/vehicles";
        }
        model.addAttribute("vehicule", vehicule.get());
        return "vehicle-edit";
    }

    @PostMapping("/edit/{id}")
    public String modifier(@PathVariable int id, @RequestParam String marque,
                           @RequestParam String modele, @RequestParam double prixJournalier,
                           @RequestParam int autonomieKm, @RequestParam(defaultValue = "2") int nbPlaces,
                           RedirectAttributes redirect) {
        try {
            if (marque.isBlank() || modele.isBlank() || prixJournalier <= 0 || autonomieKm <= 0) {
                throw new IllegalArgumentException("Veuillez vérifier les informations saisies.");
            }
            Vehicule ancien = vehiculeService.trouverParId(id).orElseThrow();
            Vehicule nouveau = creerVehicule(ancien instanceof VeloElectrique ? "VELO" :
                    ancien instanceof ScooterElectrique ? "SCOOTER" : "VOITURE",
                    marque, modele, prixJournalier, autonomieKm, nbPlaces);
            vehiculeService.modifier(id, nouveau);
            redirect.addFlashAttribute("success", "Le véhicule a été modifié.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", e.getMessage() == null ? "Modification impossible." : e.getMessage());
        }
        return "redirect:/vehicles";
    }

    @PostMapping("/delete/{id}")
    public String supprimer(@PathVariable int id, RedirectAttributes redirect) {
        if (reservationService.possedeLocationActive(id)) {
            redirect.addFlashAttribute("error", "Impossible de supprimer un véhicule actuellement loué.");
        } else if (vehiculeService.supprimer(id)) {
            redirect.addFlashAttribute("success", "Véhicule supprimé.");
        } else {
            redirect.addFlashAttribute("error", "Véhicule introuvable.");
        }
        return "redirect:/vehicles";
    }

    private Vehicule creerVehicule(String type, String marque, String modele,
                                   double prix, int autonomie, int nbPlaces) {
        return switch (type) {
            case "VELO" -> new VeloElectrique(0, marque.trim(), modele.trim(), prix, autonomie, true);
            case "SCOOTER" -> new ScooterElectrique(0, marque.trim(), modele.trim(), prix, autonomie, true);
            case "VOITURE" -> new VoitureElectrique(0, marque.trim(), modele.trim(), prix, autonomie, true, nbPlaces);
            default -> throw new IllegalArgumentException("Type de véhicule inconnu.");
        };
    }
}
