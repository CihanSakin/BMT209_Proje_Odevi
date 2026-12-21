package service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import exception.GecersizVeriException;
import exception.YetersizStokException;
import model.Buzdolabi;
import model.CamasirMakinesi;
import model.Musteri;
import model.Satis;
import model.Televizyon;
import model.Urun;
import util.Depo;
import util.DosyaIslemleri;
import util.RaporYardimcisi;

// Yönetim Sınıfı (Singleton)
public class MagazaYonetimi {

    private static MagazaYonetimi instance;

    private final Map<String, Urun> urunHaritasi;
    private final Set<Musteri> musteriSeti;
    private final TreeSet<Satis> satisGecmisi;
    private final Depo<Urun> anaDepo;

    private MagazaYonetimi() {

        this.urunHaritasi = new HashMap<>();
        this.musteriSeti = new HashSet<>();
        this.satisGecmisi = new TreeSet<>();
        this.anaDepo = new Depo<>("Merkez Ev Aletleri Deposu");

        baslangicVerileriniYukle();

    }

    public static synchronized MagazaYonetimi getInstance() {

        if (instance == null) {
            instance = new MagazaYonetimi();
        }

        return instance;

    }

    private void baslangicVerileriniYukle() {

        musteriSeti.add(new Musteri("M-0001", "Burak Demir", "0532 489 7214", "burakdemir83@gmail.com", "Ankara", false));
        musteriSeti.add(new Musteri("M-0002", "Zeynep Kaya", "0544 612 8390"));
        musteriSeti.add(new Musteri("M-0003", "Cankaya Insaat Ltd. Şti.", "0312 385 4920", "satinalma@cankayainsaat.com", "Ankara", true));

        List<Urun> kayitliUrunler = DosyaIslemleri.urunleriYukle();

        if (!kayitliUrunler.isEmpty()) {

            for (Urun u : kayitliUrunler) {

                urunHaritasi.put(u.getUrunKodu(), u);
                anaDepo.urunEkle(u);

            }

        }
        
        else {

            urunEkle(new Buzdolabi("BZ-101", "NoFrost XL", "Bosch", 34500.0, 5, 'D', 82.5, true, (short) 560, true, (byte) 2, "Inox"));
            urunEkle(new Buzdolabi("BZ-102", "NoFrost 465L", "Samsung", 48900.0, 2, 'E', 110.0, true, (short) 465, true, (byte) 4, "Siyah"));
            urunEkle(new CamasirMakinesi("CM-201", "EcoBubble 9kg", "Samsung", 18500.0, 8, 'A', 68.0, true, 9, 1400, false, 48.5f));
            urunEkle(new CamasirMakinesi("CM-202", "Kurutmali Pro", "Arcelik", 24000.0, 3, 'B', 74.0, false, 10, 1200, true, 55.0f));
            urunEkle(new Televizyon("TV-301", "Neo QLED 65", "Samsung", 52000.0, 4, 65, "4K UHD", true, "QLED"));
            urunEkle(new Televizyon("TV-302", "OLED Evo 55", "LG", 46000.0, 2, 55, "4K UHD", true, "OLED"));

        }

        List<Satis> kayitliSatislar = DosyaIslemleri.satislariYukle();

        satisGecmisi.addAll(kayitliSatislar);

    }

    public void urunEkle(Urun urun) {

        if (urunHaritasi.containsKey(urun.getUrunKodu())) {
            throw new GecersizVeriException(urun.getUrunKodu() + " kodlu urun zaten sistemde kayitli!");
        }

        urunHaritasi.put(urun.getUrunKodu(), urun);
        anaDepo.urunEkle(urun);
    }

    public Urun urunBul(String urunKodu) {

        if (urunKodu == null) {
            return null;
        }

        return urunHaritasi.get(urunKodu.trim().toUpperCase());

    }

    public List<Urun> urunAra(String anahtarKelime) {

        List<Urun> sonuclar = new ArrayList<>();

        for (Urun u : urunHaritasi.values()) {

            if (RaporYardimcisi.metinIceriyorMu(u.getUrunKodu(), anahtarKelime) || RaporYardimcisi.metinIceriyorMu(u.getAd(), anahtarKelime) || RaporYardimcisi.metinIceriyorMu(u.getMarka(), anahtarKelime) || RaporYardimcisi.metinIceriyorMu(u.kategoriAdiGetir(), anahtarKelime)) {
                sonuclar.add(u);
            }

        }

        return Depo.benzersizUrunleriGetir(sonuclar);

    }

    public List<Urun> tumUrunler() {
        return new ArrayList<>(urunHaritasi.values());
    }

    public void urunGuncelle(Urun urun) {

        if (urunHaritasi.replace(urun.getUrunKodu(), urun) == null) {
            throw new GecersizVeriException("Guncellenecek urun bulunamadi: " + urun.getUrunKodu());
        }

    }

    public boolean urunSil(String urunKodu) {

        Urun urun = urunBul(urunKodu);

        if (urun == null) {
            return false;
        }

        urunHaritasi.remove(urun.getUrunKodu());
        anaDepo.urunSil(urun);
        return true;

    }

    public void stokArtir(String urunKodu, int miktar) {

        Urun u = urunBul(urunKodu);

        if (u == null) {
            throw new GecersizVeriException("Urun bulunamadi: " + urunKodu);
        }

        u.stokArtir(miktar);

    }

    public synchronized Satis satisYap(String urunKodu, String musteriAdi, int adet) throws YetersizStokException {

        Urun u = urunBul(urunKodu);

        if (u == null) {
            throw new GecersizVeriException("Urun bulunamadi: " + urunKodu);
        }

        u.stokAzalt(adet);

        double toplamTutar = u.getGuncelFiyat() * adet;
        Satis yeniSatis = new Satis(u.getUrunKodu(), u.getAd(), musteriAdi, adet, toplamTutar);
        
        satisGecmisi.add(yeniSatis);

        // Eger kayitli bir musteri ise harcama ve sadakat puani ekle
        for (Musteri m : musteriSeti) {

            // Kayıtlı bir müşteri ise harcama bilgisi ve sadakat puanı ekle
            if (m.getAdSoyad().equalsIgnoreCase(musteriAdi.trim())) {

                m.harcamaEkle(toplamTutar);
                break;

            }

        }

        return yeniSatis;

    }

    public List<Urun> kritikStokUrunleriGetir() {

        List<Urun> kritikListe = new ArrayList<>();

        for (Urun u : urunHaritasi.values()) {

            if (u.kritikStoktaMi()) {
                kritikListe.add(u);
            }

        }

        return kritikListe;

    }

    public List<Satis> sonYediGundekiSatislariGetir() {

        LocalDateTime simdi = LocalDateTime.now();
        LocalDateTime baslangic = simdi.minusDays(7);
        List<Satis> sonSatislar = new ArrayList<>();

        for (Satis satis : satisGecmisi) {
            if (!satis.getSatisTarihi().isBefore(baslangic)
                    && !satis.getSatisTarihi().isAfter(simdi)) {
                sonSatislar.add(satis);
            }
        }

        return sonSatislar;

    }

    public List<Urun> indirimliUrunleriGetir() {

        List<Urun> indirimliListe = new ArrayList<>();

        for (Urun u : urunHaritasi.values()) {

            if (u.indirimliMi()) {
                indirimliListe.add(u);
            }

        }

        return indirimliListe;

    }

    public TreeSet<Satis> getSatisGecmisi() {

        return satisGecmisi;

    }

    public Set<Musteri> getMusteriSeti() {

        return musteriSeti;

    }

    public Depo<Urun> getAnaDepo() {

        return anaDepo;

    }

    public void tumVerileriDosyayaKaydet() throws IOException {

        DosyaIslemleri.urunleriKaydet(urunHaritasi.values());
        DosyaIslemleri.satislariKaydet(satisGecmisi);
        
    }

    // THREAD 1: Arka plan yedekleme
    public static class OtomatikYedeklemeThread extends Thread {

        @Override
        public void run() {

            try {
                MagazaYonetimi.getInstance().tumVerileriDosyayaKaydet();
            }
            
            catch (IOException e) {
                System.out.println("\033[31m[Arka Plan Yedekleme Hatasi]: " + e.getMessage() + "\033[0m");
            }

        }

    }

    // THREAD 2: Arayüz ile eş zamanlı kasa satışı
    public static class EsZamanliSatisGorevi implements Runnable {

        private final String kasaAdi;
        private final String urunKodu;
        private final String musteriAdi;
        private final int adet;

        public EsZamanliSatisGorevi(String kasaAdi, String urunKodu, String musteriAdi, int adet) {

            this.kasaAdi = kasaAdi;
            this.urunKodu = urunKodu;
            this.musteriAdi = musteriAdi;
            this.adet = adet;

        }

        @Override
        public void run() {

            try {
                Satis s = MagazaYonetimi.getInstance().satisYap(urunKodu, musteriAdi, adet);
                System.out.println("\033[32m  [" + kasaAdi + " BASARILI] -> " + s + "\033[0m");
            }
            
            catch (YetersizStokException | GecersizVeriException e) {
                System.out.println("\033[31m  [" + kasaAdi + " ENGELLENDI] -> " + e.getMessage() + "\033[0m");
            }

        }

    }
    
}
