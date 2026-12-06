package com.greenmove.model;

public class VoitureElectrique extends Vehicule {
    private static final double FRAIS_NETTOYAGE = 10.0;
    private int nbPlaces;

    public VoitureElectrique() { super(); }

    public VoitureElectrique(int id, String marque, String modele, double prixJournalier,
                             int autonomieKm, boolean disponible, int nbPlaces) {
        super(id, marque, modele, prixJournalier, autonomieKm, disponible);
        this.nbPlaces = nbPlaces;
    }

    @Override
    public double calculerPrixLocation(int jours) {
        return getPrixJournalier() * jours + FRAIS_NETTOYAGE;
    }

    @Override public String getType() { return "Voiture électrique"; }
    @Override public String getIcone() { return "🚗"; }

    public int getNbPlaces() { return nbPlaces; }
    public void setNbPlaces(int nbPlaces) { this.nbPlaces = nbPlaces; }
}
