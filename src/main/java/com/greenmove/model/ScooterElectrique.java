package com.greenmove.model;

public class ScooterElectrique extends Vehicule {
    private static final double FRAIS_SERVICE = 3.0;

    public ScooterElectrique() { super(); }

    public ScooterElectrique(int id, String marque, String modele, double prixJournalier,
                             int autonomieKm, boolean disponible) {
        super(id, marque, modele, prixJournalier, autonomieKm, disponible);
    }

    @Override
    public double calculerPrixLocation(int jours) {
        return getPrixJournalier() * jours + FRAIS_SERVICE;
    }

    @Override public String getType() { return "Scooter électrique"; }
    @Override public String getIcone() { return "🛵"; }
}
