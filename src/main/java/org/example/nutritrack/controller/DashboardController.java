
package org.example.nutritrack.controller;

import org.example.nutritrack.model.Korisnik;
import org.example.nutritrack.service.KorisnikService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final KorisnikService service;

    public DashboardController(KorisnikService service) {
        this.service = service;
    }

    @GetMapping("/dashboard")
    public String prikaziDashboard(Authentication authentication, Model model) {

        Korisnik korisnik = service.pronadjiPoEmailu(authentication.getName());

        double bmr = service.izracunajBMR(korisnik);
        double tdee = service.izracunajTDEE(korisnik);
        double dnevniCilj = service.izracunajDnevniCilj(korisnik);

        model.addAttribute("ime", korisnik.getIme());
        model.addAttribute("bmr", bmr);
        model.addAttribute("tdee", tdee);
        model.addAttribute("dnevniCilj", dnevniCilj);

        return "dashboard";
    }
}
