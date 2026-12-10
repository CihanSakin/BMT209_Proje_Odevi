package app;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import exception.GecersizVeriException;
import exception.YetersizStokException;
import model.Buzdolabi;
import model.BuyukEvAleti;
import model.CamasirMakinesi;
import model.Musteri;
import model.Satis;
import model.Televizyon;
import model.Urun;
import service.MagazaYonetimi;
import service.MagazaYonetimi.EsZamanliSatisGorevi;
import service.MagazaYonetimi.OtomatikYedeklemeThread;
import util.Depo;
import util.RaporYardimcisi;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MagazaYonetimi yonetim = MagazaYonetimi.getInstance();

    public static void main(String[] args) {

        System.out.println("=================================================================");
        System.out.println("         EV ALETLERI VE BEYAZ ESYA MAGAZA YONETIM SISTEMI        ");
        System.out.println("=================================================================");
        System.out.print("Sistem baslatildi. Kayitli urun cesidi: " + Urun.getToplamUrunCesidiSayaci());

        boolean devamEt = true;

        while (devamEt) {

            menuyuYazdir();

            int secim = intOku("Seciminiz: ");

            try {

                switch (secim) {

                    case 1: urunEkleMenusu(); break;
                    case 2: tumUrunleriListele(); break;
                    case 3: urunAraVeDetayGor(); break;
                    case 4: stokArtirMenusu(); break;
                    case 5: satisYapMenusu(); break;
                    case 6: kritikStokRaporu(); break;
                    case 7: satisGecmisiniGor(); break;
                    case 8: fiyatGuncelleMenusu(); break;
                    case 9: indirimUygulaMenusu(); break;
                    case 10: indirimliUrunleriListele(); break;
                    case 11: indirimiKaldirMenusu(); break;
                    case 12: genelRaporVeMatris(); break;
                    case 13: esZamanliSatisSimulasyonu(); break;
                    case 14: verileriDosyayaKaydet(); break;
                    case 0:
                        System.out.println("Cikis yapiliyor, veriler otomatik yedekleniyor...");

                        OtomatikYedeklemeThread yedekThread = new OtomatikYedeklemeThread();
                        yedekThread.start();
                        yedekThread.join();

                        System.out.println("Tum veriler guvenle kaydedildi. Iyi gunler!");
                        devamEt = false;
                        break;
                    default:
                        System.out.println("Gecersiz secim! Lutfen 0-14 arasi bir rakam giriniz.");
                        break;
                    
                }

            } 
            
            catch (GecersizVeriException | YetersizStokException e) {
                System.out.println("\n[ISLEM HATASI]: " + e.getMessage());
            } 
            
            catch (InterruptedException e) {
                System.out.println("\n[SISTEM HATASI]: Is parcacigi kesintiye ugradi.");
                Thread.currentThread().interrupt();
            }
            
            catch (Exception e) {
                System.out.println("\n[BEKLENMEYEN HATA]: " + e.getMessage());
            }

        }

        scanner.close();
        
    }

    private static void menuyuYazdir() {

        System.out.println();
        RaporYardimcisi.cizgiCiz(65);
        System.out.println("1.  Yeni Urun Ekle (Buzdolabi / Camasir Makinesi / Televizyon)");
        System.out.println("2.  Tum Urunleri Listele (Siralama Secenekli)");
        System.out.println("3.  Urun Ara ve Teknik Detay / Kurulum Bilgisi Gor");
        System.out.println("4.  Stok Artir (Mal Kabul)");
        System.out.println("5.  Satis Yap (Stok Dus ve Musteri Kaydet)");
        System.out.println("6.  Kritik Stoktaki Urunleri Raporla");
        System.out.println("7.  Satis Gecmisini Goruntule");
        System.out.println("8.  Urun Liste Fiyatini Guncelle");
        System.out.println("9.  Urune Indirim Uygula");
        System.out.println("10. Indirimdeki Urunleri Listele");
        System.out.println("11. Uründeki Indirimi Kaldir");
        System.out.println("12. Kategori Matrisi ve Depo Ozet Raporu");
        System.out.println("13. Es Zamanli Kasa Satis Simulasyonu (Multithreading Testi)");
        System.out.println("14. Verileri Manuel Olarak Dosyaya Kaydet");
        System.out.println("0.  Kaydet ve Cikis Yap");
        RaporYardimcisi.cizgiCiz(65);

    }

    // 1. Urun Ekleme
    private static void urunEkleMenusu() {

        System.out.println("\n--- YENI URUN EKLEME ---");
        System.out.println("Kategori Secin: [1] Buzdolabi | [2] Camasir Makinesi | [3] Televizyon");

        int tur = intOku("Tur: ");

        if (tur < 1 || tur > 3) {
            System.out.println("Gecersiz kategori secimi!");
            return;
        }

        String kod = metinOku("Urun Kodu (Orn: BZ-105): ");
        String ad = metinOku("Urun Adi: ");
        String marka = metinOku("Marka: ");
        double fiyat = doubleOku("Liste Fiyati (TL): ");
        int stok = intOku("Baslangic Stok Adedi: ");

        if (tur == 1) {

            char enerji = metinOku("Enerji Sinifi (A-G): ").charAt(0);
            double agirlik = doubleOku("Agirlik (kg): ");
            boolean kurulum = booleanOku("Ucretsiz Kurulum Var Mi? (E/H): ");
            short hacim = (short) intOku("Ic Hacim (Litre, 50-1000): ");
            boolean noFrost = booleanOku("No-Frost Mu? (E/H): ");
            byte kapi = (byte) intOku("Kapi Sayisi (1-4): ");
            String renk = metinOku("Renk: ");

            Buzdolabi bz = new Buzdolabi(kod, ad, marka, fiyat, stok, enerji, agirlik, kurulum, hacim, noFrost, kapi, renk);
            yonetim.urunEkle(bz);

            System.out.println("Buzdolabi basariyla eklendi: " + bz.kisaOzetGetir());

        }
        
        else if (tur == 2) {

            char enerji = metinOku("Enerji Sinifi (A-G): ").charAt(0);
            double agirlik = doubleOku("Agirlik (kg): ");
            boolean kurulum = booleanOku("Ucretsiz Kurulum Var Mi? (E/H): ");
            int kapasite = intOku("Yikama Kapasitesi (3-20 kg): ");
            int devir = intOku("Sikma Devri (Orn: 1200): ");
            boolean kurutmali = booleanOku("Kurutmali Mi? (E/H): ");
            float su = (float) doubleOku("Su Tuketimi (Litre): ");

            CamasirMakinesi cm = new CamasirMakinesi(kod, ad, marka, fiyat, stok, enerji, agirlik, kurulum, kapasite, devir, kurutmali, su);
            yonetim.urunEkle(cm);

            System.out.println("Camasir makinesi basariyla eklendi: " + cm.kisaOzetGetir());

        }
        
        else {

            int inc = intOku("Ekran Boyutu (19-120 Inc): ");
            String cozunurluk = metinOku("Cozunurluk (Orn: 4K UHD): ");
            boolean smart = booleanOku("Smart TV Mi? (E/H): ");
            String panel = metinOku("Panel Tipi (OLED / QLED / LED): ");

            Televizyon tv = new Televizyon(kod, ad, marka, fiyat, stok, inc, cozunurluk, smart, panel);
            yonetim.urunEkle(tv);

            System.out.println("Televizyon basariyla eklendi: " + tv.kisaOzetGetir());
        }
    }

    // 2. Tum Urunleri Listele
    private static void tumUrunleriListele() {

        List<Urun> liste = yonetim.tumUrunler();

        if (liste.isEmpty()) {
            System.out.println("Sistemde kayitli urun bulunmuyor.");
            return;
        }

        System.out.println("\nSiralama Secin: [1] Varsayilan | [2] Fiyata Gore Artan | [3] Stoga Gore Azalan");

        int sira = intOku("Secim: ");

        if (sira == 2) {
            Collections.sort(liste, RaporYardimcisi.fiyataGoreArtanComparator());
        }
        
        else if (sira == 3) {
            Collections.sort(liste, RaporYardimcisi.stogaGoreAzalanComparator());
        }

        System.out.println("\n--- MAGAZA URUN LISTESI ---");
        Depo.listeyiYazdir(liste);

        System.out.printf("Toplam Envanter Degeri: %.2f TL%n", Depo.genelStokDegeriTopla(liste));

    }

    // 3. Urun Arama ve Detaylar
    private static void urunAraVeDetayGor() {

        String aranan = metinOku("\nAranacak Urun Kodu, Adi, Marka veya Kategori: ");

        List<Urun> sonuclar = yonetim.urunAra(aranan);

        if (sonuclar.isEmpty()) {
            System.out.println("Eslesen urun bulunamadi.");
            return;
        }

        System.out.println("\n--- BULUNAN URUNLER ---");

        for (Urun u : sonuclar) {

            System.out.println(u);

            if (u instanceof BuyukEvAleti bea) {

                System.out.printf("   * KDV Dahil Kurulumlu Fiyat: %.2f TL%n", bea.kdvDahilKurulumluFiyat());
                System.out.println("   * Kurulum Talimati: " + bea.kurulumNotuGetir());

            }

        }

    }

    // 4. Stok Artir
    private static void stokArtirMenusu() {

        String kod = metinOku("\nStok eklenecek urun kodu: ");
        int miktar = intOku("Eklenecek adet: ");

        yonetim.stokArtir(kod, miktar);

        Urun u = yonetim.urunBul(kod);
        System.out.println("Stok guncellendi! Yeni durum -> " + u.kisaOzetGetir());

    }

    // 5. Satis Yap
    private static void satisYapMenusu() throws YetersizStokException {

        System.out.println("\n--- SATIS ISLEMI ---");
        System.out.println("Kayitli Musteriler:");

        for (Musteri m : yonetim.getMusteriSeti()) {
            System.out.println("  * " + m);
        }

        String kod = metinOku("Satilacak Urun Kodu: ");
        String musteriAdi = metinOku("Musteri Ad Soyad: ");
        int adet = intOku("Satis Adedi: ");

        Satis gerceklesenSatis = yonetim.satisYap(kod, musteriAdi, adet);

        System.out.println("\n[SATIS BASARILI] Fis Olusturuldu:");
        System.out.println(gerceklesenSatis);

        new OtomatikYedeklemeThread().start();

    }

    // 6. Kritik Stok Raporu
    private static void kritikStokRaporu() {

        System.out.println("\n--- KRITIK STOK RAPORU (Stok <= " + Urun.KRITIK_STOK_SINIRI + ") ---");

        List kritik = yonetim.kritikStokUrunleriGetir();
        Depo.listeyiYazdir(kritik);
    }

    // 7. Satis Gecmisi
    private static void satisGecmisiniGor() {

        System.out.println("\n--- SATIS GECMISI ---");

        if (yonetim.getSatisGecmisi().isEmpty()) {
            System.out.println("Henuz gerceklesmis bir satis bulunmuyor.");
            return;
        }

        System.out.println("Siralama: [1] Tarihe Gore (TreeSet Dogal) | [2] Tutara Gore Azalan (Comparator)");
        
        int secim = intOku("Secim: ");

        if (secim == 2) {

            List siraliListe = new ArrayList<>(yonetim.getSatisGecmisi());

            siraliListe.sort(RaporYardimcisi.satisTutariAzalanComparator());

            Depo.listeyiYazdir(siraliListe);

        }
        
        else {

            for (Satis s : yonetim.getSatisGecmisi()) {
                System.out.println("  -> " + s);
            }

        }

    }

    // 8. Liste Fiyati Guncelle
    private static void fiyatGuncelleMenusu() {

        String kod = metinOku("\nFiyati guncellenecek urun kodu: ");

        Urun u = yonetim.urunBul(kod);

        if (u == null) {
            System.out.println("Urun bulunamadi!");
            return;
        }

        double yeniFiyat = doubleOku("Yeni Liste Fiyati (TL): ");

        u.setListeFiyati(yeniFiyat);

        System.out.println("Fiyat guncellendi -> " + u);

    }

    // 9. Indirim Uygula
    private static void indirimUygulaMenusu() {

        String kod = metinOku("\nIndirim uygulanacak urun kodu: ");
        Urun u = yonetim.urunBul(kod);

        if (u == null) {
            System.out.println("Urun bulunamadi!");
            return;
        }

        double oran = doubleOku("Indirim Orani (%1 - %89): ");
        u.indirimUygula(oran);

        System.out.println("Indirim uygulandi -> " + u);

    }

    // 10. Indirimli Urunleri Listele
    private static void indirimliUrunleriListele() {

        System.out.println("\n--- INDIRIMDEKI URUNLER ---");

        List indirimliler = yonetim.indirimliUrunleriGetir();

        Depo.listeyiYazdir(indirimliler);
    }

    // 11. Indirimi Kaldir
    private static void indirimiKaldirMenusu() {

        String kod = metinOku("\nIndirimi kaldirilacak urun kodu: ");

        Urun u = yonetim.urunBul(kod);

        if (u == null) {
            System.out.println("Urun bulunamadi!");
            return;
        }

        u.indirimiKaldir();

        System.out.println("Indirim kaldirildi, liste fiyatina donuldu -> " + u);

    }

    // 12. Kategori Matrisi ve Depo Ozeti
    private static void genelRaporVeMatris() {

        RaporYardimcisi.kategoriMatrisRaporuYazdir(yonetim.tumUrunler());

        System.out.println("\n--- GENEL DEPO OZETI ---");
        System.out.println(yonetim.getAnaDepo().ozetHesapla());

    }

    // 13. Multithreading Testi (Runnable + join)
    private static void esZamanliSatisSimulasyonu() throws InterruptedException {

        System.out.println("\n--- ES ZAMANLI KASA SATIS SIMULASYONU ---");
        String kod = metinOku("Test edilecek urun kodu (Orn: BZ-102): ");

        Urun u = yonetim.urunBul(kod);

        if (u == null) {
            System.out.println("Urun bulunamadi!");
            return;
        }

        System.out.println("Islem Oncesi Stok: " + u.getStokAdedi() + " Adet");

        int talepAdedi = Math.max(1, u.getStokAdedi());

        // Aynı anda satış testi
        Thread kasa1 = new Thread(new EsZamanliSatisGorevi("KASA-1", kod, "Ahmet Yilmaz", talepAdedi));
        Thread kasa2 = new Thread(new EsZamanliSatisGorevi("KASA-2", kod, "Zeynep Kaya", talepAdedi));

        kasa1.start();
        kasa2.start();

        kasa1.join();
        kasa2.join();

        System.out.println("Islem Sonrasi Kalan Stok: " + u.getStokAdedi() + " Adet");

    }

    // 14. Manuel Dosya Kaydi
    private static void verileriDosyayaKaydet() {

        try {

            yonetim.tumVerileriDosyayaKaydet();

            System.out.println("Tum urunler ve satis gecmisi 'veri/' klasorune basariyla kaydedildi.");

        }
        
        catch (IOException e) {
            System.out.println("Dosya kaydetme hatasi: " + e.getMessage());
        }

    }

    private static String metinOku(String mesaj) {
        System.out.print(mesaj);
        return scanner.nextLine().trim();
    }

    private static int intOku(String mesaj) {

        while (true) {

            System.out.print(mesaj);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            }
            
            catch (NumberFormatException e) {
                System.out.println("Hata: Lutfen gecerli bir tam sayi giriniz!");
            }

        }

    }

    private static double doubleOku(String mesaj) {

        while (true) {

            System.out.print(mesaj);

            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            }
            
            catch (NumberFormatException e) {
                System.out.println("Hata: Lutfen gecerli bir ondalikli sayi giriniz!");
            }

        }

    }

    private static boolean booleanOku(String mesaj) {

        while (true) {

            System.out.print(mesaj);

            String girdi = scanner.nextLine().trim().toUpperCase();

            if (girdi.equals("E") || girdi.equals("EVET") || girdi.equals("TRUE")) {
                return true;
            }

            if (girdi.equals("H") || girdi.equals("HAYIR") || girdi.equals("FALSE")) {
                return false;
            }

            System.out.println("Hata: Lutfen 'E' (Evet) veya 'H' (Hayir) giriniz!");

        }

    }

}
