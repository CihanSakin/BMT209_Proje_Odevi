package model;

import exception.GecersizVeriException;

public class CamasirMakinesi extends BuyukEvAleti {

    private int yikamaKapasitesiKg;
    private int sikmaDevri;
    private boolean kurutmaliMi;
    private float suTuketimiLitre;

    public CamasirMakinesi(String urunKodu, String ad, String marka, double listeFiyati, int stokAdedi, char enerjiSinifi, double agirlikKg, boolean ucretsizKurulum, int yikamaKapasitesiKg, int sikmaDevri, boolean kurutmaliMi, float suTuketimiLitre) {

        super(urunKodu, ad, marka, listeFiyati, stokAdedi, enerjiSinifi, agirlikKg, ucretsizKurulum);

        setYikamaKapasitesiKg(yikamaKapasitesiKg);

        this.sikmaDevri = sikmaDevri;
        this.kurutmaliMi = kurutmaliMi;
        this.suTuketimiLitre = suTuketimiLitre;

    }

    @Override
    public String kategoriAdiGetir() {

        return "Camasir Makinesi";

    }

    @Override
    public String kurulumNotuGetir() {

        return "Nakliye emniyet vidalari sokulup su giris/gider hortumlari baglanmalidir.";

    }

    public int getYikamaKapasitesiKg() {
        
        return yikamaKapasitesiKg;
    
    }

    public void setYikamaKapasitesiKg(int yikamaKapasitesiKg) {

        if (yikamaKapasitesiKg < 3 || yikamaKapasitesiKg > 20) {
            throw new GecersizVeriException("Yikama kapasitesi 3-20 kg arasinda olmalidir!");
        }

        this.yikamaKapasitesiKg = yikamaKapasitesiKg;

    }

    public int getSikmaDevri() {

        return sikmaDevri;

    }

    public void setSikmaDevri(int sikmaDevri) {

        this.sikmaDevri = sikmaDevri;
    
    }

    public boolean isKurutmaliMi() {

        return kurutmaliMi;
    
    }

    public void setKurutmaliMi(boolean kurutmaliMi) {

        this.kurutmaliMi = kurutmaliMi;

    }

    public float getSuTuketimiLitre() {

        return suTuketimiLitre;

    }

    public void setSuTuketimiLitre(float suTuketimiLitre) {

        this.suTuketimiLitre = suTuketimiLitre;

    }

    @Override
    public String toString() {

        return super.toString() + String.format(" | Kapasite: %dkg | Devir: %d | Kurutmali: %s", yikamaKapasitesiKg, sikmaDevri, kurutmaliMi ? "Evet" : "Hayir");

    }
    
}
