package com.greenmove.model;

public class VeloElectrique extends Vehicule {
    public VeloElectrique() { super(); }

    public VeloElectrique(int id, String marque, String modele, double prixJournalier,
                          int autonomieKm, boolean disponible) {
        super(id, marque, modele, prixJournalier, autonomieKm, disponible);
    }

    @Override
    public double calculerPrixLocation(int jours) {
        return getPrixJournalier() * jours;
    }

    @Override public String getType() { return "Vélo électrique"; }
    @Override public String getIcone() { return "🚲"; }
}
