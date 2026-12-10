package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Yapilan satis islemlerini tutan ve tarihe gore dogal siralama (Comparable) sunan model sinifi

public class Satis implements Comparable<Satis> {

    private static long satisSayaci = 1000L;

    private final long satisId;
    private final String urunKodu;
    private final String urunAdi;
    private final String musteriAdi;
    private final int adet;
    private final double toplamTutar;
    private final LocalDateTime satisTarihi;

    public Satis(String urunKodu, String urunAdi, String musteriAdi, int adet, double toplamTutar) {

        this.satisId = ++satisSayaci;
        this.urunKodu = urunKodu;
        this.urunAdi = urunAdi;
        this.musteriAdi = musteriAdi;
        this.adet = adet;
        this.toplamTutar = toplamTutar;
        this.satisTarihi = LocalDateTime.now();

    }

    // Dosyadan okurken gecmis tarihli satis olusturmak icin overloaded constructor

    public Satis(long satisId, String urunKodu, String urunAdi, String musteriAdi, int adet, double toplamTutar, LocalDateTime satisTarihi) {

        this.satisId = satisId;

        if (satisId >= satisSayaci) {

            satisSayaci = satisId;

        }

        this.urunKodu = urunKodu;
        this.urunAdi = urunAdi;
        this.musteriAdi = musteriAdi;
        this.adet = adet;
        this.toplamTutar = toplamTutar;
        this.satisTarihi = satisTarihi;

    }

    @Override
    public int compareTo(Satis diger) {

        return this.satisTarihi.compareTo(diger.satisTarihi);

    }

    public long getSatisId() {
        
        return satisId;
    
    }

    public String getUrunKodu() {
        
        return urunKodu;
    
    }

    public String getUrunAdi() {
        
        return urunAdi;
    
    }

    public String getMusteriAdi() {
        
        return musteriAdi;
    
    }

    public int getAdet() {
        
        return adet;
    
    }

    public double getToplamTutar() {
        
        return toplamTutar;
    
    }

    public LocalDateTime getSatisTarihi() {
        
        return satisTarihi;
    
    }

    @Override
    public String toString() {

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

        return String.format("Satis #%d | %s | Musteri: %s | Urun: [%s] %s (%d Adet) | Tutar: %.2f TL", satisId, satisTarihi.format(fmt), musteriAdi, urunKodu, urunAdi, adet, toplamTutar);

    }
    
}
