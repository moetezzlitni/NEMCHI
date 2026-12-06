package com.greenmove.model;

public abstract class Vehicule {
    private int id;
    private String marque;
    private String modele;
    private double prixJournalier;
    private int autonomieKm;
    private boolean disponible;

    public Vehicule() {
        this.disponible = true;
    }

    public Vehicule(int id, String marque, String modele, double prixJournalier,
                    int autonomieKm, boolean disponible) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.prixJournalier = prixJournalier;
        this.autonomieKm = autonomieKm;
        this.disponible = disponible;
    }

    public abstract double calculerPrixLocation(int jours);
    public abstract String getType();
    public abstract String getIcone();

    public String getDescription() {
        return marque + " " + modele + " • " + autonomieKm + " km d'autonomie";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }
    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }
    public double getPrixJournalier() { return prixJournalier; }
    public void setPrixJournalier(double prixJournalier) { this.prixJournalier = prixJournalier; }
    public int getAutonomieKm() { return autonomieKm; }
    public void setAutonomieKm(int autonomieKm) { this.autonomieKm = autonomieKm; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return getType() + " #" + id + " - " + marque + " " + modele;
    }
}
