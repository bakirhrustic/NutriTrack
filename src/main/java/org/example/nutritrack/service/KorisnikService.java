
package org.example.nutritrack.service;

import org.example.nutritrack.dto.ProfilPodaci;
import org.example.nutritrack.dto.Registracija;
import org.example.nutritrack.model.Korisnik;
import org.example.nutritrack.model.enums.CiljIshrane;
import org.example.nutritrack.model.enums.NivoAktivnosti;
import org.example.nutritrack.model.enums.Spol;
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

    public double izracunajBMR(Korisnik korisnik){

        double bmr = 10 * korisnik.getTezina() + 6.25 * korisnik.getVisina() - 5 * korisnik.getGodine();

        if(korisnik.getSpol().equals(Spol.MUSKO)){
            bmr += 5;
        } else{
            bmr -= 161;
        }

        return bmr;
    }

    public double izracunajTDEE(Korisnik korisnik){

        double bmr = izracunajBMR(korisnik);
        double tdee;

        if(korisnik.getNivoAktivnosti().equals(NivoAktivnosti.SJEDILACKI)){
            tdee = bmr * 1.2;
        }else if(korisnik.getNivoAktivnosti().equals(NivoAktivnosti.LAGANO_AKTIVAN)){
            tdee = bmr * 1.375;
        }else if(korisnik.getNivoAktivnosti().equals(NivoAktivnosti.UMJERENO_AKTIVAN)){
            tdee = bmr * 1.55;
        }else if(korisnik.getNivoAktivnosti().equals(NivoAktivnosti.VRLO_AKTIVAN)){
            tdee = bmr * 1.725;
        }else{
            tdee = bmr * 1.9;
        }

        return tdee;
    }

    public double izracunajDnevniCilj(Korisnik korisnik){

        double tdee = izracunajTDEE(korisnik);
        double dnevniCilj;

        if(korisnik.getCiljIshrane().equals(CiljIshrane.GUBITAK_TEZINE)){
            dnevniCilj = tdee - 500;
        }else if(korisnik.getCiljIshrane().equals(CiljIshrane.ODRZAVANJE_TEZINE)){
            dnevniCilj = tdee;
        }else{
            dnevniCilj = tdee + 500;
        }

        return dnevniCilj;
    }

    public Korisnik pronadjiPoEmailu(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen."));
    }

}
