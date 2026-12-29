package org.example.nutritrack.dto;

import org.example.nutritrack.model.enums.CiljIshrane;
import org.example.nutritrack.model.enums.NivoAktivnosti;
import org.example.nutritrack.model.enums.Spol;

public class ProfilPodaci {

    private Integer godine;
    private Double visina;
    private Double tezina;
    private Spol spol;
    private NivoAktivnosti nivoAktivnosti;
    private CiljIshrane ciljIshrane;

    public ProfilPodaci() {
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