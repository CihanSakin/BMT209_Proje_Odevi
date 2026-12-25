package model;

import java.util.Objects;

import exception.GecersizVeriException;
import exception.YetersizStokException;
import service.IndirimUygulanabilir;
import service.Raporlanabilir;

// Tum ev aletleri icin temel soyut (abstract) sınıf

public abstract class Urun implements IndirimUygulanabilir, Raporlanabilir {

    // Sabitler - static final
    public static final int KRITIK_STOK_SINIRI = 3;
    public static final double KDV_ORANI = 0.20;

    // Static alan
    private static int toplamUrunCesidiSayaci = 0;

    // Final alan
    private final String urunKodu;

    // Private alanlar
    private String ad;
    private String marka;
    private double listeFiyati;
    private double guncelFiyat;
    private int stokAdedi;
    private boolean indirimde;

    // Static blok - sadece sınıf ilk kez kullanıldığında çalışır
    static {

        toplamUrunCesidiSayaci = 0;

    }

    // Yapıcı 1 - constructor overloading
    public Urun(String urunKodu, String ad, String marka, double listeFiyati, int stokAdedi) {

        if (urunKodu == null || urunKodu.trim().isEmpty()) {
            throw new GecersizVeriException("Urun kodu bos olamaz!");
        }

        this.urunKodu = urunKodu.trim().toUpperCase();

        setAd(ad);
        setMarka(marka);
        setListeFiyati(listeFiyati);
        setStokAdedi(stokAdedi);

        this.guncelFiyat = this.listeFiyati;
        this.indirimde = false;

        toplamUrunCesidiSayaci++;

    }

    // Yapıcı 2 - this ile diğer yapıcıyı çagırır (varsayılan stok 1)
    public Urun(String urunKodu, String ad, String marka, double listeFiyati) {

        this(urunKodu, ad, marka, listeFiyati, 1);

    }

    // Abstract metotlar
    public abstract String kategoriAdiGetir();
    public abstract int garantiSuresiAy();

    // Somut metotlar
    public synchronized void stokArtir(int miktar) {

        if (miktar <= 0) {
            throw new GecersizVeriException("Eklenecek stok miktari 0'dan buyuk olmalidir.");
        }

        this.stokAdedi += miktar;

    }

    public synchronized void stokAzalt(int miktar) throws YetersizStokException {

        if (miktar <= 0) {
            throw new GecersizVeriException("Dusulecek stok miktari 0'dan buyuk olmalidir.");
        }

        if (this.stokAdedi < miktar) {
            throw new YetersizStokException(this.ad + " icin yetersiz stok! Mevcut: " + this.stokAdedi);
        }

        this.stokAdedi -= miktar;

    }

    // Protected metot - sadece alt siniflarin erisebilecegi KDV dahil fiyat yardimcisi
    protected double kdvDahilHesapla(double tabanFiyat) {

        return tabanFiyat + (tabanFiyat * KDV_ORANI);

    }

    // Final metot - Tum alt siniflarda degistirilemez stok degeri hesabi
    @Override
    public final double toplamStokDegeriHesapla() {

        return this.guncelFiyat * this.stokAdedi;

    }

    // Interface metotlari
    @Override
    public void indirimUygula(double indirimOrani) {

        if (indirimOrani < 1 || indirimOrani > 95) {
            throw new GecersizVeriException("Indirim orani %1 ile %95 arasinda olmalidir!");
        }

        this.guncelFiyat = this.listeFiyati - (this.listeFiyati * indirimOrani / 100.0);
        this.indirimde = true;

    }

    @Override
    public void indirimiKaldir() {

        this.guncelFiyat = this.listeFiyati;
        this.indirimde = false;

    }

    @Override
    public boolean indirimliMi() {

        return this.indirimde;

    }

    @Override
    public boolean kritikStoktaMi() {

        return this.stokAdedi <= KRITIK_STOK_SINIRI;

    }

    @Override
    public String kisaOzetGetir() {

        return String.format("[%s] %s %s - Fiyat: %.2f TL | Stok: %d", urunKodu, marka, ad, guncelFiyat, stokAdedi);

    }

    // Static metot
    public static int getToplamUrunCesidiSayaci() {

        return toplamUrunCesidiSayaci;

    }

    // Getter ve Dogrulamali Setter Metotlari
    public String getUrunKodu() {

        return urunKodu;

    }

    public String getAd() {

        return ad;

    }

    public void setAd(String ad) {

        if (ad == null || ad.trim().length() < 2) {
            throw new GecersizVeriException("Urun adi en az 2 karakter olmalidir!");
        }

        this.ad = ad.trim();

    }

    public String getMarka() {

        return marka;

    }

    public void setMarka(String marka) {

        if (marka == null || marka.trim().isEmpty()) {
            throw new GecersizVeriException("Marka bilgisi bos olamaz!");
        }

        this.marka = marka.trim();

    }

    public double getListeFiyati() {

        return listeFiyati;

    }

    public void setListeFiyati(double listeFiyati) {

        if (listeFiyati <= 0 || listeFiyati > 1_000_000) {
            throw new GecersizVeriException("Fiyat 0 ile 1.000.000 TL arasinda olmalidir!");
        }

        if (this.indirimde && this.listeFiyati > 0) {
            double mevcutOran = (this.listeFiyati - this.guncelFiyat) * 100.0 / this.listeFiyati;
            this.listeFiyati = listeFiyati;
            this.guncelFiyat = listeFiyati - (listeFiyati * mevcutOran / 100.0);
        }
        else {
            this.listeFiyati = listeFiyati;
            this.guncelFiyat = listeFiyati;
        }

    }

    public double getGuncelFiyat() {

        return guncelFiyat;

    }

    public int getStokAdedi() {

        return stokAdedi;

    }

    public void setStokAdedi(int stokAdedi) {

        if (stokAdedi < 0 || stokAdedi > 10_000) {
            throw new GecersizVeriException("Stok adedi 0 ile 10.000 arasinda olmalidir!");
        }

        this.stokAdedi = stokAdedi;

    }

    @Override
    public String toString() {

        String indirimEtiketi = indirimde ? " (INDIRIMLI! Liste: " + String.format("%.2f", listeFiyati) + " TL)" : "";

        return String.format("%s | Kategori: %s | Fiyat: %.2f TL%s | Stok: %d | Garanti: %d Ay", urunKodu + " - " + marka + " " + ad, kategoriAdiGetir(), guncelFiyat, indirimEtiketi, stokAdedi, garantiSuresiAy());

    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof Urun urun)) return false;

        return Objects.equals(urunKodu, urun.urunKodu);

    }

    @Override
    public int hashCode() {

        return Objects.hash(urunKodu);

    }
    
}
