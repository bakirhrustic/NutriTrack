package org.example.nutritrack.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.example.nutritrack.dto.ProfilPodaci;
import org.example.nutritrack.dto.Registracija;
import org.example.nutritrack.model.Korisnik;
import org.example.nutritrack.service.KorisnikService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController {

    private final KorisnikService service;
    private final AuthenticationManager authenticationManager;

    public WebController(
            KorisnikService service,
            AuthenticationManager authenticationManager) {
        this.service = service;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/registracija")
    public String registracija(
            @ModelAttribute Registracija registracija,
            HttpServletRequest request) {

        service.registrujKorisnika(registracija);

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        registracija.getEmail(),
                        registracija.getLozinka()
                )
        );

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);

        request.getSession(true).setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                context
        );

        return "redirect:/profil";
    }

    @PostMapping("/profil")
    public String spremiProfil(
            @ModelAttribute ProfilPodaci podaci,
            Authentication authentication) {

        String email = authentication.getName();

        service.unesiPodatkeProfila(email, podaci);

        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String prikaziDashboard(Authentication authentication, Model model){

        String email = authentication.getName();

        Korisnik korisnik = service.pronadjiPoEmailu(email);

        double bmr = service.izracunajBMR(korisnik);
        double tdee = service.izracunajTDEE(korisnik);
        double dnevniCilj = service.izracunajDnevniCilj(korisnik);

        model.addAttribute("bmr", bmr);
        model.addAttribute("tdee", tdee);
        model.addAttribute("dnevniCilj", dnevniCilj);

        return "/dashboard";
    }
}