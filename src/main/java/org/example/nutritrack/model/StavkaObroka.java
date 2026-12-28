package org.example.nutritrack.model;

import jakarta.persistence.*;

@Entity
public class StavkaObroka {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "obrok_id")
    private Obrok obrok;

    @ManyToOne
    @JoinColumn(name = "namirnica_id")
    private Namirnica namirnica;

    private double kolicina;

    public StavkaObroka(){}

    public StavkaObroka(Long id, Obrok obrok, Namirnica namirnica, double kolicina) {
        this.id = id;
        this.obrok = obrok;
        this.namirnica = namirnica;
        this.kolicina = kolicina;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Obrok getObrok() {
        return obrok;
    }

    public void setObrok(Obrok obrok) {
        this.obrok = obrok;
    }

    public Namirnica getNamirnica() {
        return namirnica;
    }

    public void setNamirnica(Namirnica namirnica) {
        this.namirnica = namirnica;
    }

    public double getKolicina() {
        return kolicina;
    }

    public void setKolicina(double kolicina) {
        this.kolicina = kolicina;
    }
}
