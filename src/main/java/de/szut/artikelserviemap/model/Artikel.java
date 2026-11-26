package de.szut.artikelserviemap.model;

public class Artikel {
    private long id;
    private String bezeichnung;
    private String beeschreibung;
    private double preisEK;
    private double preisVK;



    public Artikel(long id, String bezeichnung, String beeschreibung, double preisEK, double preisVK) {
        this.id = id;
        this.bezeichnung = bezeichnung;
        this.beeschreibung = beeschreibung;
        this.preisEK = preisEK;
        this.preisVK = preisVK;


    }

    public long getId() {
        return id;
    }

    public String getBezeichnung() {
        return bezeichnung;
    }

    public String getBeeschreibung() {
        return beeschreibung;
    }

    public double getPreisEK() {
        return preisEK;
    }

    public double getPreisVK() {
        return preisVK;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setBezeichnung(String bezeichnung) {
        this.bezeichnung = bezeichnung;
    }

    public void setBeeschreibung(String beeschreibung) {
        this.beeschreibung = beeschreibung;
    }

    public void setPreisVK(double preisVK) {
        this.preisVK = preisVK;
    }

    public void setPreisEK(double preisEK) {
        this.preisEK = preisEK;
    }
}

