package org.example.nutritrack.model;

import jakarta.persistence.*;
import org.example.nutritrack.model.enums.CiljIshrane;
import org.example.nutritrack.model.enums.NivoAktivnosti;
import org.example.nutritrack.model.enums.Spol;

@Entity
public class Korisnik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ime;
    private String prezime;
    private String email;
    private String lozinka;
    private Integer godine;
    private Double visina;
    private Double tezina;

    @Enumerated(EnumType.STRING)
    private Spol spol;

    @Enumerated(EnumType.STRING)
    private NivoAktivnosti nivoAktivnosti;

    @Enumerated(EnumType.STRING)
    private CiljIshrane ciljIshrane;

    public Korisnik(){}

    public Korisnik(Long id, String ime, String prezime, String email, String lozinka,
                    Integer godine, Double visina, Double tezina, Spol spol, NivoAktivnosti nivoAktivnosti, CiljIshrane ciljIshrane) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.lozinka = lozinka;
        this.godine = godine;
        this.visina = visina;
        this.tezina = tezina;
        this.spol = spol;
        this.nivoAktivnosti = nivoAktivnosti;
        this.ciljIshrane = ciljIshrane;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLozinka() {
        return lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    public Integer getGodine() {
        return godine;
    }

    public void setGodine(Integer godine) {
        this.godine = godine;
    }

    public Double getVisina() {
        return visina;
    }

    public void setVisina(Double visina) {
        this.visina = visina;
    }

    public Double getTezina() {
        return tezina;
    }

    public void setTezina(Double tezina) {
        this.tezina = tezina;
    }

    public Spol getSpol() {
        return spol;
    }

    public void setSpol(Spol spol) {
        this.spol = spol;
    }

    public NivoAktivnosti getNivoAktivnosti() {
        return nivoAktivnosti;
    }

    public void setNivoAktivnosti(NivoAktivnosti nivoAktivnosti) {
        this.nivoAktivnosti = nivoAktivnosti;
    }

    public CiljIshrane getCiljIshrane() {
        return ciljIshrane;
    }

    public void setCiljIshrane(CiljIshrane ciljIshrane) {
        this.ciljIshrane = ciljIshrane;
    }
}
