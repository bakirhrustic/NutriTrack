
package org.example.nutritrack.service;

import org.example.nutritrack.model.Korisnik;
import org.example.nutritrack.model.enums.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KorisnikServiceTest {

    @Test
    void testIzracunKalorijskihPotreba() {

        KorisnikService service = new KorisnikService(null, null);

        Korisnik korisnik = new Korisnik(
                null,
                "Test",
                "Korisnik",
                "test@test.com",
                "lozinka",
                22,
                180.0,
                80.0,
                Spol.MUSKO,
                NivoAktivnosti.UMJERENO_AKTIVAN,
                CiljIshrane.GUBITAK_TEZINE
        );

        assertEquals(1820, service.izracunajBMR(korisnik), 0.01);
        assertEquals(2821, service.izracunajTDEE(korisnik), 0.01);
        assertEquals(2321, service.izracunajDnevniCilj(korisnik), 0.01);
    }
}
