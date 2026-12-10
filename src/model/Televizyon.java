package model;

import exception.GecersizVeriException;

public class Televizyon extends Urun {

    private int ekranBoyutuInc;
    private String cozunurluk;
    private boolean smartTv;
    private String panelTipi;

    public Televizyon(String urunKodu, String ad, String marka, double listeFiyati, int stokAdedi, int ekranBoyutuInc, String cozunurluk, boolean smartTv, String panelTipi) {

        super(urunKodu, ad, marka, listeFiyati, stokAdedi);

        setEkranBoyutuInc(ekranBoyutuInc);

        this.cozunurluk = cozunurluk;
        this.smartTv = smartTv;
        this.panelTipi = panelTipi;

    }

    @Override
    public String kategoriAdiGetir() {

        return "Televizyon";

    }

    @Override
    public int garantiSuresiAy() {

        return 24; // Dayanıklı tüketim malları için asgari 2 yıl garanti

    }

    public int getEkranBoyutuInc() {
        
        return ekranBoyutuInc;
    
    }

    public void setEkranBoyutuInc(int ekranBoyutuInc) {

        if (ekranBoyutuInc < 19 || ekranBoyutuInc > 120) {
            throw new GecersizVeriException("Ekran boyutu 19-120 inc arasinda olmalidir!");
        }

        this.ekranBoyutuInc = ekranBoyutuInc;

    }

    public String getCozunurluk() {
        
        return cozunurluk;

    }
    public void setCozunurluk(String cozunurluk) {
        
        this.cozunurluk = cozunurluk;

    }

    public boolean isSmartTv() {
        
        return smartTv;

    }

    public void setSmartTv(boolean smartTv) {
        
        this.smartTv = smartTv;

    }

    public String getPanelTipi() {

        return panelTipi;

    }

    public void setPanelTipi(String panelTipi) {

        this.panelTipi = panelTipi;

    }

    @Override
    public String toString() {

        return super.toString() + String.format(" | %d Inc %s %s (Smart: %s)", ekranBoyutuInc, panelTipi, cozunurluk, smartTv ? "Evet" : "Hayir");

    }
    
}
