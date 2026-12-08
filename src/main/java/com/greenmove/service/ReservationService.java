package com.greenmove.service;

import com.greenmove.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {
    private final ArrayList<Reservation> reservations = new ArrayList<>();
    private final VehiculeService vehiculeService;
    private int prochainId = 1;

    public ReservationService(VehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    public List<Reservation> getToutesLesReservations() {
        return reservations.stream()
                .sorted(Comparator.comparingInt(Reservation::getId).reversed())
                .toList();
    }

    public List<Reservation> getReservationsParStatut(StatutReservation statut) {
        return reservations.stream()
                .filter(reservation -> reservation.getStatut() == statut)
                .sorted(Comparator.comparingInt(Reservation::getId).reversed())
                .toList();
    }

    public Optional<Reservation> trouverParId(int id) {
        return reservations.stream().filter(r -> r.getId() == id).findFirst();
    }

    public void creerReservation(String nom, String email, String telephone,
                                 int vehiculeId, LocalDate dateDebut, int dureeJours) {
        if (nom == null || nom.isBlank()) throw new IllegalArgumentException("Le nom du client est obligatoire.");
        if (email == null || email.isBlank() || !email.contains("@")) throw new IllegalArgumentException("Adresse e-mail invalide.");
        if (dureeJours < 1 || dureeJours > 90) throw new IllegalArgumentException("La durée doit être comprise entre 1 et 90 jours.");
        if (dateDebut == null || dateDebut.isBefore(LocalDate.now())) throw new IllegalArgumentException("La date doit être aujourd'hui ou dans le futur.");

        Vehicule vehicule = vehiculeService.trouverParId(vehiculeId)
                .orElseThrow(() -> new IllegalArgumentException("Véhicule introuvable."));
        if (!vehicule.isDisponible()) throw new IllegalArgumentException("Ce véhicule n'est pas disponible.");

        Client client = new Client(prochainId, nom.trim(), email.trim(), telephone == null ? "" : telephone.trim());
        double prix = vehicule.calculerPrixLocation(dureeJours);
        Reservation reservation = new Reservation(prochainId++, client, vehicule, dateDebut,
                dureeJours, prix, StatutReservation.EN_COURS);
        reservations.add(reservation);
        vehicule.setDisponible(false);
    }

    public boolean retourner(int id) {
        Optional<Reservation> resultat = trouverParId(id);
        if (resultat.isEmpty() || resultat.get().getStatut() != StatutReservation.EN_COURS) return false;
        Reservation reservation = resultat.get();
        reservation.setStatut(StatutReservation.TERMINEE);
        reservation.getVehicule().setDisponible(true);
        return true;
    }

    public boolean annuler(int id) {
        Optional<Reservation> resultat = trouverParId(id);
        if (resultat.isEmpty() || resultat.get().getStatut() != StatutReservation.EN_COURS) return false;
        Reservation reservation = resultat.get();
        reservation.setStatut(StatutReservation.ANNULEE);
        reservation.getVehicule().setDisponible(true);
        return true;
    }

    public boolean possedeLocationActive(int vehiculeId) {
        return reservations.stream().anyMatch(r -> r.getVehicule().getId() == vehiculeId
                && r.getStatut() == StatutReservation.EN_COURS);
    }

    public long compterEnCours() {
        return reservations.stream().filter(r -> r.getStatut() == StatutReservation.EN_COURS).count();
    }

    public double chiffreAffaires() {
        return reservations.stream()
                .filter(r -> r.getStatut() != StatutReservation.ANNULEE)
                .mapToDouble(Reservation::getPrixTotal).sum();
    }
}
