package com.greenmove.service;

import com.greenmove.model.VeloElectrique;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VehiculeServiceTest {
    @Test
    void initialiseAvecVehiculesDeDemo() {
        VehiculeService service = new VehiculeService();
        assertEquals(5, service.compterTotal());
        assertEquals(5, service.compterDisponibles());
    }

    @Test
    void ajouterAttribueUnIdEtRendLeVehiculeDisponible() {
        VehiculeService service = new VehiculeService();
        VeloElectrique velo = new VeloElectrique(0, "Test", "Velo", 20, 40, false);
        service.ajouter(velo);
        assertTrue(velo.getId() > 0);
        assertTrue(velo.isDisponible());
        assertEquals(6, service.compterTotal());
    }
}
