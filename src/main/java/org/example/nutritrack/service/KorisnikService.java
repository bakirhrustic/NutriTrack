
package org.example.nutritrack.service;

import org.example.nutritrack.dto.ProfilPodaci;
import org.example.nutritrack.dto.Registracija;
import org.example.nutritrack.model.Korisnik;
import org.example.nutritrack.repository.KorisnikRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class KorisnikService {

    private final KorisnikRepository repo;
    private final PasswordEncoder passwordEncoder;

    public KorisnikService(KorisnikRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public void registrujKorisnika(Registracija registracija) {
        if (repo.existsByEmail(registracija.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Korisnik s ovim e-mailom već postoji."
            );
        }

        String hashLozinka = passwordEncoder.encode(registracija.getLozinka());

        Korisnik korisnik = new Korisnik(
                null,
                registracija.getIme(),
                registracija.getPrezime(),
                registracija.getEmail(),
                hashLozinka,
                null, null, null, null, null, null
        );

        repo.save(korisnik);
    }

    public void unesiPodatkeProfila(String email, ProfilPodaci podaci){

        Korisnik korisnik = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen."));

        korisnik.setGodine(podaci.getGodine());
        korisnik.setVisina(podaci.getVisina());
        korisnik.setTezina(podaci.getTezina());
        korisnik.setSpol(podaci.getSpol());
        korisnik.setNivoAktivnosti(podaci.getNivoAktivnosti());
        korisnik.setCiljIshrane(podaci.getCiljIshrane());

        repo.save(korisnik);
    }
}
