package org.example.nutritrack.controller;

import org.example.nutritrack.model.Korisnik;
import org.example.nutritrack.model.enums.VrstaObroka;
import org.example.nutritrack.service.KorisnikService;
import org.example.nutritrack.service.ObrokService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ObrokController {

    private final ObrokService obrokService;
    private final KorisnikService korisnikService;

    public ObrokController(ObrokService obrokService, KorisnikService korisnikService) {
        this.obrokService = obrokService;
        this.korisnikService = korisnikService;
    }

    @PostMapping("/obroci")
    public String dodajObrok(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate datum,
            @RequestParam VrstaObroka vrstaObroka,
            @RequestParam List<Long> namirniceId,
            @RequestParam List<Double> kolicine,
            Authentication authentication){

        Korisnik korisnik = korisnikService.pronadjiPoEmailu(authentication.getName());

        obrokService.dodajObrok(korisnik, datum, vrstaObroka, namirniceId, kolicine);

        return "redirect:/dashboard";
    }
}
