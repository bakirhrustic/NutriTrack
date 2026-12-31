package org.example.nutritrack.model;

import jakarta.persistence.*;

@Entity
public class Namirnica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String naziv;

    private double kalorije;
    private double proteini;
    private double ugljikohidrati;
    private double masti;

    public Namirnica(){}

    public Namirnica(Long id, String naziv, double kalorije, double proteini, double ugljikohidrati, double masti) {
        this.id = id;
        this.naziv = naziv;
        this.kalorije = kalorije;
        this.proteini = proteini;
        this.ugljikohidrati = ugljikohidrati;
        this.masti = masti;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getKalorije() {
        return kalorije;
    }

    public void setKalorije(double kalorije) {
        this.kalorije = kalorije;
    }

    public double getProteini() {
        return proteini;
    }

    public void setProteini(double proteini) {
        this.proteini = proteini;
    }

    public double getUgljikohidrati() {
        return ugljikohidrati;
    }

    public void setUgljikohidrati(double ugljikohidrati) {
        this.ugljikohidrati = ugljikohidrati;
    }

    public double getMasti() {
        return masti;
    }

    public void setMasti(double masti) {
        this.masti = masti;
    }
}
