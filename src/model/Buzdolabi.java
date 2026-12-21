package model;

import exception.GecersizVeriException;
import service.IndirimUygulanabilir;

public class Buzdolabi extends BuyukEvAleti implements IndirimUygulanabilir {

    private short icHacimLitre;
    private boolean noFrost;
    private byte kapiSayisi;
    private String renk;

    public Buzdolabi(String urunKodu, String ad, String marka, double listeFiyati, int stokAdedi, char enerjiSinifi, double agirlikKg, boolean ucretsizKurulum, short icHacimLitre, boolean noFrost, byte kapiSayisi, String renk) {

        super(urunKodu, ad, marka, listeFiyati, stokAdedi, enerjiSinifi, agirlikKg, ucretsizKurulum);

        setIcHacimLitre(icHacimLitre);

        this.noFrost = noFrost;

        setKapiSayisi(kapiSayisi);

        this.renk = renk;
    }

    @Override
    public String kategoriAdiGetir() {

        return "Buzdolabi";

    }

    @Override
    public String kurulumNotuGetir() {

        return "Teslimattan sonra en az 4 saat dik konumda bekletilip fise takilmalidir.";

    }

    public short getIcHacimLitre() { 
        
        return icHacimLitre; 
    
    }

    public void setIcHacimLitre(short icHacimLitre) {

        if (icHacimLitre < 50 || icHacimLitre > 1000) {
            throw new GecersizVeriException("Ic hacim 50-1000 litre arasinda olmalidir!");
        }

        this.icHacimLitre = icHacimLitre;

    }

    public boolean isNoFrost() { 

        return noFrost;

    }

    public void setNoFrost(boolean noFrost) {

        this.noFrost = noFrost;

    }

    public byte getKapiSayisi() {
        
        return kapiSayisi;

    }

    public void setKapiSayisi(byte kapiSayisi) {

        if (kapiSayisi < 1 || kapiSayisi > 4) {
            throw new GecersizVeriException("Kapi sayisi 1 ile 4 arasinda olmalidir!");
        }

        this.kapiSayisi = kapiSayisi;

    }

    public String getRenk() {
        
        return renk;
    
    }

    public void setRenk(String renk) {
        
        this.renk = renk;
    
    }

    @Override
    public String toString() {

        return super.toString() + String.format(" | Hacim: %dL | NoFrost: %s | %d Kapili (%s)", icHacimLitre, noFrost ? "Evet" : "Hayir", kapiSayisi, renk);

    }
    
}
