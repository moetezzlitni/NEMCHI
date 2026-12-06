package com.greenmove.model;

import java.time.LocalDate;

public class Reservation {
    private int id;
    private Client client;
    private Vehicule vehicule;
    private LocalDate dateDebut;
    private int dureeJours;
    private double prixTotal;
    private StatutReservation statut;

    public Reservation() { }

    public Reservation(int id, Client client, Vehicule vehicule, LocalDate dateDebut,
                       int dureeJours, double prixTotal, StatutReservation statut) {
        this.id = id;
        this.client = client;
        this.vehicule = vehicule;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.prixTotal = prixTotal;
        this.statut = statut;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public int getDureeJours() { return dureeJours; }
    public void setDureeJours(int dureeJours) { this.dureeJours = dureeJours; }
    public double getPrixTotal() { return prixTotal; }
    public void setPrixTotal(double prixTotal) { this.prixTotal = prixTotal; }
    public StatutReservation getStatut() { return statut; }
    public void setStatut(StatutReservation statut) { this.statut = statut; }
}
