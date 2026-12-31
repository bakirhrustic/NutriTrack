package org.example.nutritrack.dto;

public class NutritivneVrijednosti {

    private double kalorije;
    private double proteini;
    private double ugljikohidrati;
    private double masti;

    public NutritivneVrijednosti(double kalorije, double proteini, double ugljikohidrati, double masti) {
        this.kalorije = kalorije;
        this.proteini = proteini;
        this.ugljikohidrati = ugljikohidrati;
        this.masti = masti;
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
