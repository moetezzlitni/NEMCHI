package com.greenmove.service;

import com.greenmove.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class VehiculeService {
    private final ArrayList<Vehicule> vehicules = new ArrayList<>();
    private int prochainId = 1;

    public VehiculeService() {
        ajouter(new VeloElectrique(0, "Trek", "Verve+ 2", 25.0, 70, true));
        ajouter(new ScooterElectrique(0, "NIU", "NQi Sport", 45.0, 50, true));
        ajouter(new VoitureElectrique(0, "Renault", "Zoe", 120.0, 350, true, 5));
        ajouter(new VeloElectrique(0, "Cube", "Reaction Hybrid", 35.0, 90, true));
        ajouter(new ScooterElectrique(0, "Segway", "E300SE", 55.0, 80, true));
    }

    public List<Vehicule> getTousLesVehicules() {
        return vehicules.stream()
                .sorted(Comparator.comparingInt(Vehicule::getId))
                .toList();
    }

    public List<Vehicule> getVehiculesDisponibles() {
        return vehicules.stream().filter(Vehicule::isDisponible).toList();
    }

    public Optional<Vehicule> trouverParId(int id) {
        return vehicules.stream().filter(v -> v.getId() == id).findFirst();
    }

    public void ajouter(Vehicule vehicule) {
        vehicule.setId(prochainId++);
        vehicule.setDisponible(true);
        vehicules.add(vehicule);
    }

    public boolean modifier(int id, Vehicule donnees) {
        Optional<Vehicule> resultat = trouverParId(id);
        if (resultat.isEmpty()) return false;

        Vehicule existant = resultat.get();
        existant.setMarque(donnees.getMarque());
        existant.setModele(donnees.getModele());
        existant.setPrixJournalier(donnees.getPrixJournalier());
        existant.setAutonomieKm(donnees.getAutonomieKm());

        if (existant instanceof VoitureElectrique voiture && donnees instanceof VoitureElectrique nouvelleVoiture) {
            voiture.setNbPlaces(nouvelleVoiture.getNbPlaces());
        }
        return true;
    }

    public boolean supprimer(int id) {
        return vehicules.removeIf(v -> v.getId() == id);
    }

    public long compterDisponibles() {
        return vehicules.stream().filter(Vehicule::isDisponible).count();
    }

    public long compterTotal() { return vehicules.size(); }
}
