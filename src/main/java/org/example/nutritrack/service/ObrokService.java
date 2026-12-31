package org.example.nutritrack.service;

import org.example.nutritrack.dto.NutritivneVrijednosti;
import org.example.nutritrack.model.*;
import org.example.nutritrack.model.enums.VrstaObroka;
import org.example.nutritrack.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ObrokService {

    private final ObrokRepository obrokRepository;
    private final NamirnicaRepository namirnicaRepository;
    private final StavkaObrokaRepository stavkaObrokaRepository;

    public ObrokService(
            ObrokRepository obrokRepository,
            NamirnicaRepository namirnicaRepository,
            StavkaObrokaRepository stavkaObrokaRepository) {
        this.obrokRepository = obrokRepository;
        this.namirnicaRepository = namirnicaRepository;
        this.stavkaObrokaRepository = stavkaObrokaRepository;
    }

    @Transactional
    public void dodajObrok(Korisnik korisnik, LocalDate datum,
                           VrstaObroka vrstaObroka,
                           List<Long> namirniceId, List<Double> kolicine) {

        if (datum == null || datum.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Neispravan datum obroka.");
        }

        if (vrstaObroka == null) {
            throw new IllegalArgumentException("Odaberite vrstu obroka.");
        }

        if (namirniceId == null || kolicine == null ||
                namirniceId.isEmpty() || namirniceId.size() != kolicine.size()) {
            throw new IllegalArgumentException("Odaberite namirnice i unesite njihove količine.");
        }

        for (Double kolicina : kolicine) {
            if (kolicina == null || kolicina <= 0) {
                throw new IllegalArgumentException("Količina namirnice mora biti veća od nule.");
            }
        }

        Obrok obrok = new Obrok(
                null,
                datum,
                vrstaObroka,
                korisnik
        );

        obrokRepository.save(obrok);

        for (int i = 0; i < namirniceId.size(); i++) {

            Namirnica namirnica = namirnicaRepository.findById(namirniceId.get(i))
                    .orElseThrow(() -> new IllegalArgumentException("Namirnica ne postoji."));

            StavkaObroka stavka = new StavkaObroka(
                    null,
                    obrok,
                    namirnica,
                    kolicine.get(i)
            );

            stavkaObrokaRepository.save(stavka);
        }

        izracunajNutritivneVrijednosti(obrok.getId());
    }

    public NutritivneVrijednosti izracunajNutritivneVrijednosti(Long obrokId){

        Obrok obrok = obrokRepository.findById(obrokId)
                .orElseThrow(() -> new IllegalArgumentException("Obrok ne postoji."));

        List<StavkaObroka> stavke = stavkaObrokaRepository.findByObrok(obrok);

        double kalorije = 0;
        double proteini = 0;
        double ugljikohidrati = 0;
        double masti = 0;

        for (StavkaObroka stavka : stavke){

            Namirnica namirnica = stavka.getNamirnica();
            double kolicina = stavka.getKolicina() / 100.0;

            kalorije += namirnica.getKalorije() * kolicina;
            proteini += namirnica.getProteini() * kolicina;
            ugljikohidrati += namirnica.getUgljikohidrati() * kolicina;
            masti += namirnica.getMasti() * kolicina;
        }

        return new NutritivneVrijednosti(
                kalorije,
                proteini,
                ugljikohidrati,
                masti
        );
    }
}