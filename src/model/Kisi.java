package model;

import exception.GecersizVeriException;

public class Kisi {

    private String adSoyad;
    private String telefon;
    private String eposta;
    private String sehir;

    public Kisi(String adSoyad, String telefon, String eposta, String sehir) {

        setAdSoyad(adSoyad);

        this.telefon = telefon;
        this.eposta = eposta;
        this.sehir = sehir;

    }

    public String getAdSoyad() {
        
        return adSoyad;
    
    }

    public void setAdSoyad(String adSoyad) {

        if (adSoyad == null || adSoyad.trim().isEmpty()) {
            throw new GecersizVeriException("Ad soyad bos olamaz!");
        }

        this.adSoyad = adSoyad.trim();

    }

    public String getTelefon() {

        return telefon;

    }

    public void setTelefon(String telefon) {

        this.telefon = telefon;

    }

    public String getEposta() {
        
        return eposta;
    
    }

    public void setEposta(String eposta) {

        this.eposta = eposta;

    }

    public String getSehir() {
        
        return sehir;

    }

    public void setSehir(String sehir) {
        
        this.sehir = sehir;
    
    }

    @Override
    public String toString() {

        return adSoyad + " (" + telefon + ")";

    }
    
}
