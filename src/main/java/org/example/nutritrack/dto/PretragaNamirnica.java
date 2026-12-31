package org.example.nutritrack.dto;

public class PretragaNamirnica {

    private Long id;
    private String naziv;

    public PretragaNamirnica(Long id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }

    public Long getId() {
        return id;
    }

    public String getNaziv() {
        return naziv;
    }
}