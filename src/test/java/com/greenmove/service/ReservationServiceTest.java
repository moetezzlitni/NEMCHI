package com.greenmove.service;

import com.greenmove.model.StatutReservation;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ReservationServiceTest {
    @Test
    void reservationValideRendVehiculeIndisponibleEtCalculeLePrix() {
        VehiculeService vehicules = new VehiculeService();
        ReservationService reservations = new ReservationService(vehicules);
        var velo = vehicules.getTousLesVehicules().get(0); // Trek Verve+ 2: 25 DT/jour
        reservations.creerReservation("Test Client", "test@example.com", "",
                velo.getId(), LocalDate.now(), 2);
        assertFalse(velo.isDisponible());
        var reservation = reservations.getToutesLesReservations().get(0);
        assertEquals(50.0, reservation.getPrixTotal(), 0.001);
        assertEquals(StatutReservation.EN_COURS, reservation.getStatut());
    }

    @Test
    void dureeInvalideEstRefusee() {
        VehiculeService vehicules = new VehiculeService();
        ReservationService reservations = new ReservationService(vehicules);
        var velo = vehicules.getTousLesVehicules().get(0);
        assertThrows(IllegalArgumentException.class, () ->
                reservations.creerReservation("Test", "test@example.com", "",
                        velo.getId(), LocalDate.now(), 0));
    }

    @Test
    void retourRendVehiculeDisponible() {
        VehiculeService vehicules = new VehiculeService();
        ReservationService reservations = new ReservationService(vehicules);
        var velo = vehicules.getTousLesVehicules().get(0);
        reservations.creerReservation("Test", "test@example.com", "",
                velo.getId(), LocalDate.now(), 1);
        int id = reservations.getToutesLesReservations().get(0).getId();
        assertTrue(reservations.retourner(id));
        assertTrue(velo.isDisponible());
        assertEquals(StatutReservation.TERMINEE,
                reservations.trouverParId(id).orElseThrow().getStatut());
    }
}
