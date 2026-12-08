package com.greenmove.service;

import com.greenmove.model.StatutReservation;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReservationCancellationTest {

    @Test
    void cancellingActiveRentalRestoresVehicleAndExcludesRevenue() {
        VehiculeService vehicules = new VehiculeService();
        ReservationService reservations = new ReservationService(vehicules);
        var velo = vehicules.getTousLesVehicules().get(0);

        reservations.creerReservation("Test Client", "test@example.com", "",
                velo.getId(), LocalDate.now(), 2);
        var reservation = reservations.getToutesLesReservations().get(0);

        assertFalse(velo.isDisponible());
        assertEquals(50.0, reservations.chiffreAffaires(), 0.001);

        assertTrue(reservations.annuler(reservation.getId()));

        assertTrue(velo.isDisponible());
        assertEquals(0, reservations.compterEnCours());
        assertEquals(0.0, reservations.chiffreAffaires(), 0.001);
        assertEquals(StatutReservation.ANNULEE,
                reservations.trouverParId(reservation.getId()).orElseThrow().getStatut());
    }
}
