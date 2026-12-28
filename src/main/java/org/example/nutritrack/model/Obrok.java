package org.example.nutritrack.model;

import jakarta.persistence.*;
import org.example.nutritrack.model.enums.VrstaObroka;

import java.time.LocalDate;

@Entity
public class Obrok {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate datum;

    @Enumerated(EnumType.STRING)
    private VrstaObroka vrstaObroka;

    @ManyToOne
    @JoinColumn(name = "korisnik_id")
    private Korisnik korisnik;

    public Obrok(){}

    public Obrok(Long id, LocalDate datum, VrstaObroka vrstaObroka, Korisnik korisnik) {
        this.id = id;
        this.datum = datum;
        this.vrstaObroka = vrstaObroka;
        this.korisnik = korisnik;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public VrstaObroka getVrstaObroka() {
        return vrstaObroka;
    }

    public void setVrstaObroka(VrstaObroka vrstaObroka) {
        this.vrstaObroka = vrstaObroka;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }
}
