package model;

public class Musteri extends Kisi {

    private final String musteriNo;
    private int sadakatPuani;
    private boolean kurumsalMi;
    private double toplamHarcama;

    public Musteri(String musteriNo, String adSoyad, String telefon, String eposta, String sehir, boolean kurumsalMi) {

        super(adSoyad, telefon, eposta, sehir);
        this.musteriNo = musteriNo;
        this.kurumsalMi = kurumsalMi;
        this.sadakatPuani = 0;
        this.toplamHarcama = 0.0;

    }

    public Musteri(String musteriNo, String adSoyad, String telefon) {

        this(musteriNo, adSoyad, telefon, "belirtilmedi@mail.com", "Ankara", false);

    }

    public void harcamaEkle(double tutar) {

        double oncekiHarcamaBakiyesi = this.toplamHarcama % 100;
        this.toplamHarcama += tutar;
        this.sadakatPuani += (int) ((oncekiHarcamaBakiyesi + tutar) / 100);

    }

    public String getMusteriNo() {
        
        return musteriNo;
    
    }

    public int getSadakatPuani() {

        return sadakatPuani;
    
    }

    public void setSadakatPuani(int sadakatPuani) {
        
        this.sadakatPuani = sadakatPuani;
    
    }

    public boolean isKurumsalMi() {
        
        return kurumsalMi;
    
    }

    public void setKurumsalMi(boolean kurumsalMi) {
        
        this.kurumsalMi = kurumsalMi;
    
    }

    public double getToplamHarcama() {
        
        return toplamHarcama;
    
    }

    public void setToplamHarcama(double toplamHarcama) {
        
        this.toplamHarcama = toplamHarcama;
    
    }

    @Override
    public String toString() {

        return String.format("[%s] %s | Puan: %d | Toplam Harcama: %.2f TL", musteriNo, super.toString(), sadakatPuani, toplamHarcama);

    }
    
}
