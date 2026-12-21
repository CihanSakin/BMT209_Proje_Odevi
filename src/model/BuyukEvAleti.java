package model;

import exception.GecersizVeriException;

// Beyaz esya gibi buyuk ev aletlerini temsil eden ara soyut sinif

public abstract class BuyukEvAleti extends Urun {

    private char enerjiSinifi;
    private double agirlikKg;
    private boolean ucretsizKurulum;
    private double ucretsizOlmayanKurulumUcreti = 500.0;

    public BuyukEvAleti(String urunKodu, String ad, String marka, double listeFiyati, int stokAdedi, char enerjiSinifi, double agirlikKg, boolean ucretsizKurulum) {

        super(urunKodu, ad, marka, listeFiyati, stokAdedi);

        setEnerjiSinifi(enerjiSinifi);
        setAgirlikKg(agirlikKg);

        this.ucretsizKurulum = ucretsizKurulum;

    }

    // Abstract metot
    public abstract String kurulumNotuGetir();

    // Somut metot
    public double kdvDahilKurulumluFiyat() {

        double fiyat = kdvDahilHesapla(getGuncelFiyat());

        return ucretsizKurulum ? fiyat : fiyat + ucretsizOlmayanKurulumUcreti;

    }

    @Override
    public int garantiSuresiAy() {

        return 36; // Dayanıklı tüketim malları için asgari 2 yıl garanti

    }

    public char getEnerjiSinifi() {

        return enerjiSinifi;

    }

    public void setEnerjiSinifi(char enerjiSinifi) {

        char buyukHarf = Character.toUpperCase(enerjiSinifi);

        if (buyukHarf < 'A' || buyukHarf > 'G') {
            throw new GecersizVeriException("Enerji sinifi A ile G arasinda olmalidir!");
        }

        this.enerjiSinifi = buyukHarf;

    }

    public double getAgirlikKg() {

        return agirlikKg;

    }

    public void setAgirlikKg(double agirlikKg) {

        if (agirlikKg <= 0 || agirlikKg > 500) {
            throw new GecersizVeriException("Agirlik 0 ile 500 kg arasinda olmalidir!");
        }

        this.agirlikKg = agirlikKg;

    }

    public boolean isUcretsizKurulum() {

        return ucretsizKurulum;

    }

    public void setUcretsizKurulum(boolean ucretsizKurulum) {

        this.ucretsizKurulum = ucretsizKurulum;

    }

    public double getUcretsizOlmayanKurulumUcreti() {

        return ucretsizOlmayanKurulumUcreti;

    }

    public void setUcretsizOlmayanKurulumUcreti(double ucret) {

        if (ucret < 0 || ucret > 10000) {
            throw new GecersizVeriException("Kurulum ucreti 0 ile 10.000 TL arasinda olmalidir!");
        }

        this.ucretsizOlmayanKurulumUcreti = ucret;

    }

    @Override
    public String toString() {

        return super.toString() + String.format(" | Enerji: %c | Agirlik: %.1f kg", enerjiSinifi, agirlikKg);

    }
    
}
