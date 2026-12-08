package com.greenmove.service;

import com.greenmove.model.Reservation;
import com.greenmove.model.StatutReservation;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReservationServiceStatusFilterTest {

    @Test
    void returnsOnlyReservationsWithTheRequestedStatus() {
        VehiculeService vehicules = new VehiculeService();
        ReservationService reservations = new ReservationService(vehicules);
        var disponibles = vehicules.getTousLesVehicules();

        reservations.creerReservation("Client 1", "client1@example.com", "",
                disponibles.get(0).getId(), LocalDate.now(), 1);
        reservations.creerReservation("Client 2", "client2@example.com", "",
                disponibles.get(1).getId(), LocalDate.now(), 1);
        reservations.creerReservation("Client 3", "client3@example.com", "",
                disponibles.get(2).getId(), LocalDate.now(), 1);

        assertTrue(reservations.retourner(2));
        assertTrue(reservations.annuler(3));

        assertEquals(List.of(1), reservationIds(reservations.getReservationsParStatut(StatutReservation.EN_COURS)));
        assertEquals(List.of(2), reservationIds(reservations.getReservationsParStatut(StatutReservation.TERMINEE)));
        assertEquals(List.of(3), reservationIds(reservations.getReservationsParStatut(StatutReservation.ANNULEE)));
    }

    private List<Integer> reservationIds(List<Reservation> reservations) {
        return reservations.stream().map(Reservation::getId).toList();
    }
}
