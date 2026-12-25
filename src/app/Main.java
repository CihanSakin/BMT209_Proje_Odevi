package app;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import exception.GecersizVeriException;
import exception.YetersizStokException;
import model.BuyukEvAleti;
import model.Buzdolabi;
import model.CamasirMakinesi;
import model.Televizyon;
import model.BulasikMakinesi;
import model.Firin;
import model.Musteri;
import model.Urun;
import model.Satis;
import service.MagazaYonetimi;
import service.MagazaYonetimi.EsZamanliSatisGorevi;
import service.MagazaYonetimi.OtomatikYedeklemeThread;
import service.Raporlanabilir;
import util.Depo;
import util.RaporYardimcisi;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MagazaYonetimi yonetim = MagazaYonetimi.getInstance();

    public static void main(String[] args) {

        System.out.println("\033[36m=================================================================\033[0m");
        System.out.println("\033[1;36m         EV ALETLERI VE BEYAZ ESYA MAGAZA YONETIM SISTEMI        \033[0m");
        System.out.println("\033[36m=================================================================\033[0m");
        System.out.print("\033[32mSistem baslatildi. Kayitli urun cesidi: " + Urun.getToplamUrunCesidiSayaci() + "\033[0m");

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
                    case 15: urunSilMenusu(); break;
                    case 0:
                        System.out.println("\033[33mCikis yapiliyor, veriler otomatik yedekleniyor...\033[0m");

                        OtomatikYedeklemeThread yedekThread = new OtomatikYedeklemeThread();
                        yedekThread.start();
                        yedekThread.join();

                        System.out.println("\033[32mTum veriler guvenle kaydedildi. Iyi gunler!\033[0m");
                        devamEt = false;
                        break;
                    default:
                        System.out.println("\033[31mGecersiz secim! Lutfen 0-15 arasi bir rakam giriniz.\033[0m");
                        break;
                    
                }

            } 
            
            catch (GecersizVeriException | YetersizStokException e) {
                System.out.println("\033[31m\n[ISLEM HATASI]: " + e.getMessage() + "\033[0m");
            } 
            
            catch (InterruptedException e) {
                System.out.println("\033[31m\n[SISTEM HATASI]: Is parcacigi kesintiye ugradi.\033[0m");
                Thread.currentThread().interrupt();
            }
            
            catch (Exception e) {
                System.out.println("\033[31m\n[BEKLENMEYEN HATA]: " + e.getMessage() + "\033[0m");
            }

        }

        scanner.close();
        
    }

    private static void menuyuYazdir() {

        System.out.println();
        RaporYardimcisi.cizgiCiz(65);
        System.out.println("\033[36m1.  Yeni Urun Ekle (Buzdolabi / Camasir M. / Televizyon / Bulasik M. / Firin)\033[0m");
        System.out.println("\033[36m2.  Tum Urunleri Listele (Siralama Secenekli)\033[0m");
        System.out.println("\033[36m3.  Urun Ara ve Teknik Detay / Kurulum Bilgisi Gor\033[0m");
        System.out.println("\033[36m4.  Stok Artir (Mal Kabul)\033[0m");
        System.out.println("\033[36m5.  Satis Yap (Stok Dus ve Musteri Kaydet)\033[0m");
        System.out.println("\033[36m6.  Kritik Stoktaki Urunleri Raporla\033[0m");
        System.out.println("\033[36m7.  Satis Gecmisini Goruntule\033[0m");
        System.out.println("\033[36m8.  Urun Liste Fiyatini Guncelle\033[0m");
        System.out.println("\033[36m9.  Urune Indirim Uygula\033[0m");
        System.out.println("\033[36m10. Indirimdeki Urunleri Listele\033[0m");
        System.out.println("\033[36m11. Uründeki Indirimi Kaldir\033[0m");
        System.out.println("\033[36m12. Kategori Matrisi ve Depo Ozet Raporu\033[0m");
        System.out.println("\033[36m13. Es Zamanli Kasa Satis Simulasyonu (Multithreading Testi)\033[0m");
        System.out.println("\033[36m14. Verileri Manuel Olarak Dosyaya Kaydet\033[0m");
        System.out.println("\033[36m15. Urun Sil\033[0m");
        System.out.println("\033[33m0.  Kaydet ve Cikis Yap\033[0m");
        RaporYardimcisi.cizgiCiz(65);

    }

    // 1. Urun Ekleme
    private static void urunEkleMenusu() {

        System.out.println("\033[35m\n--- YENI URUN EKLEME ---\033[0m");
        System.out.println("\033[34mKategori Secin: [1] Buzdolabi | [2] Camasir M. | [3] Televizyon | [4] Bulasik M. | [5] Firin\033[0m");

        int tur = intOku("Tur: ");

        if (tur < 1 || tur > 5) {
            System.out.println("\033[31mGecersiz kategori secimi!\033[0m");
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

            System.out.println("\033[32mBuzdolabi basariyla eklendi: " + bz.kisaOzetGetir() + "\033[0m");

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

            System.out.println("\033[32mCamasir makinesi basariyla eklendi: " + cm.kisaOzetGetir() + "\033[0m");

        }
        
        else if (tur == 3) {
            int inc = intOku("Ekran Boyutu (19-120 Inc): ");
            String cozunurluk = metinOku("Cozunurluk (Orn: 4K UHD): ");
            boolean smart = booleanOku("Smart TV Mi? (E/H): ");
            String panel = metinOku("Panel Tipi (OLED / QLED / LED): ");

            Televizyon tv = new Televizyon(kod, ad, marka, fiyat, stok, inc, cozunurluk, smart, panel);
            yonetim.urunEkle(tv);

            System.out.println("\033[32mTelevizyon basariyla eklendi: " + tv.kisaOzetGetir() + "\033[0m");
        }

        else if (tur == 4) {
            char enerji = metinOku("Enerji Sinifi (A-G): ").charAt(0);
            double agirlik = doubleOku("Agirlik (kg): ");
            boolean kurulum = booleanOku("Ucretsiz Kurulum Var Mi? (E/H): ");
            int kisilik = intOku("Kisilik Kapasite (3-20): ");
            int program = intOku("Program Sayisi: ");
            float su = (float) doubleOku("Su Tuketimi (Litre): ");
            boolean otoKapak = booleanOku("Otomatik Kapi Acma Var Mi? (E/H): ");

            BulasikMakinesi bm = new BulasikMakinesi(kod, ad, marka, fiyat, stok, enerji, agirlik, kurulum, kisilik, program, su, otoKapak);
            yonetim.urunEkle(bm);

            System.out.println("\033[32mBulasik makinesi basariyla eklendi: " + bm.kisaOzetGetir() + "\033[0m");
        }

        else {
            double hacim = doubleOku("Ic Hacim (Litre, 10-120): ");
            float sicaklik = (float) doubleOku("Max Sicaklik (Derece): ");
            int program = intOku("Program Sayisi: ");
            boolean temizleme = booleanOku("Kendini Temizleme Var Mi? (E/H): ");

            Firin fr = new Firin(kod, ad, marka, fiyat, stok, hacim, sicaklik, program, temizleme);
            yonetim.urunEkle(fr);

            System.out.println("\033[32mFirin basariyla eklendi: " + fr.kisaOzetGetir() + "\033[0m");
        }

    }

    // 2. Tum Urunleri Listele
    private static void tumUrunleriListele() {

        List<Urun> liste = yonetim.tumUrunler();

        if (liste.isEmpty()) {
            System.out.println("\033[33mSistemde kayitli urun bulunmuyor.\033[0m");
            return;
        }

        System.out.println("\033[34m\nSiralama Secin: [1] Varsayilan | [2] Fiyata Gore Artan | [3] Stoga Gore Azalan\033[0m");

        int sira = intOku("Secim: ");

        if (sira == 2) {
            Collections.sort(liste, RaporYardimcisi.fiyataGoreArtanComparator());
        }
        
        else if (sira == 3) {
            Collections.sort(liste, RaporYardimcisi.stogaGoreAzalanComparator());
        }

        System.out.println("\033[35m\n--- MAGAZA URUN LISTESI ---\033[0m");
        Depo.listeyiYazdir(liste);

        System.out.printf("\033[32mToplam Envanter Degeri: %.2f TL%n\033[0m", Depo.genelStokDegeriTopla(liste));

    }

    // 3. Urun Arama ve Detaylar
    private static void urunAraVeDetayGor() {

        String aranan = metinOku("\nAranacak Urun Kodu, Adi, Marka veya Kategori: ");

        List<Urun> sonuclar = yonetim.urunAra(aranan);

        if (sonuclar.isEmpty()) {
            System.out.println("\033[33mEslesen urun bulunamadi.\033[0m");
            return;
        }

        System.out.println("\033[35m\n--- BULUNAN URUNLER ---\033[0m");

        for (Urun u : sonuclar) {

            System.out.println("\033[36m" + u + "\033[0m");

            if (u instanceof BuyukEvAleti bea) {

                System.out.printf("\033[32m   * KDV Dahil Kurulumlu Fiyat: %.2f TL%n\033[0m", bea.kdvDahilKurulumluFiyat());
                System.out.println("\033[34m   * Kurulum Talimati: " + bea.kurulumNotuGetir() + "\033[0m");

            }

        }

    }

    // 4. Stok Artir
    private static void stokArtirMenusu() {

        String kod = metinOku("\nStok eklenecek urun kodu: ");
        int miktar = intOku("Eklenecek adet: ");

        yonetim.stokArtir(kod, miktar);

        Urun u = yonetim.urunBul(kod);
        System.out.println("\033[32mStok guncellendi! Yeni durum -> " + u.kisaOzetGetir() + "\033[0m");

    }

    // 5. Satis Yap
    private static void satisYapMenusu() throws YetersizStokException {

        System.out.println("\033[35m\n--- SATIS ISLEMI ---\033[0m");
        System.out.println("\033[34mKayitli Musteriler:\033[0m");

        for (Musteri m : yonetim.getMusteriSeti()) {
            System.out.println("\033[36m  * " + m + "\033[0m");
        }

        String kod = metinOku("Satilacak Urun Kodu: ");
        String musteriAdi = metinOku("Musteri Ad Soyad: ");
        int adet = intOku("Satis Adedi: ");

        Satis gerceklesenSatis = yonetim.satisYap(kod, musteriAdi, adet);

        System.out.println("\033[32m\n[SATIS BASARILI] Fis Olusturuldu:\033[0m");
        System.out.println("\033[32m" + gerceklesenSatis + "\033[0m");

        new OtomatikYedeklemeThread().start();

    }

    // 6. Kritik Stok Raporu
    private static void kritikStokRaporu() {

        System.out.println("\033[33m\n--- KRITIK STOK RAPORU (Stok <= " + Urun.KRITIK_STOK_SINIRI + ") ---\033[0m");

        List<Urun> kritik = yonetim.kritikStokUrunleriGetir();

        if (kritik.isEmpty()) {
            Depo.listeyiYazdir(kritik);
            return;
        }

        for (Urun urun : kritik) {
            Raporlanabilir rapor = urun;
            System.out.println("\033[36m  -> " + rapor.kisaOzetGetir() + "\033[0m");
        }
    }

    // 7. Satis Gecmisi
    private static void satisGecmisiniGor() {

        System.out.println("\033[35m\n--- SATIS GECMISI ---\033[0m");

        if (yonetim.getSatisGecmisi().isEmpty()) {
            System.out.println("\033[33mHenuz gerceklesmis bir satis bulunmuyor.\033[0m");
            return;
        }

        System.out.println("\033[34mSiralama: [1] Tarihe Gore | [2] Tutara Gore Azalan | [3] Son 7 Gun\033[0m");
        
        int secim = intOku("Secim: ");

        if (secim == 2) {

            List<Satis> siraliListe = new ArrayList<>(yonetim.getSatisGecmisi());

            siraliListe.sort(RaporYardimcisi.satisTutariAzalanComparator());

            Depo.listeyiYazdir(siraliListe);

        }
        
        else if (secim == 3) {

            Depo.listeyiYazdir(yonetim.sonYediGundekiSatislariGetir());

        }

        else {

            for (Satis s : yonetim.getSatisGecmisi()) {
                System.out.println("\033[36m  -> " + s + "\033[0m");
            }

        }

    }

    // 8. Liste Fiyati Guncelle
    private static void fiyatGuncelleMenusu() {

        String kod = metinOku("\nFiyati guncellenecek urun kodu: ");

        Urun u = yonetim.urunBul(kod);

        if (u == null) {
            System.out.println("\033[31mUrun bulunamadi!\033[0m");
            return;
        }

        double yeniFiyat = doubleOku("Yeni Liste Fiyati (TL): ");

        u.setListeFiyati(yeniFiyat);
        yonetim.urunGuncelle(u);

        System.out.println("\033[32mFiyat guncellendi -> " + u + "\033[0m");

    }

    private static void urunSilMenusu() {

        String kod = metinOku("\nSilinecek urun kodu: ");

        if (yonetim.urunSil(kod)) {
            System.out.println("\033[32mUrun silindi: " + kod + "\033[0m");
        } else {
            System.out.println("\033[31mUrun bulunamadi: " + kod + "\033[0m");
        }

    }

    // 9. Indirim Uygula
    private static void indirimUygulaMenusu() {

        String kod = metinOku("\nIndirim uygulanacak urun kodu: ");
        Urun u = yonetim.urunBul(kod);

        if (u == null) {
            System.out.println("\033[31mUrun bulunamadi!\033[0m");
            return;
        }

        double oran = doubleOku("Indirim Orani (%1 - %95): ");
        u.indirimUygula(oran);

        System.out.println("\033[32mIndirim uygulandi -> " + u + "\033[0m");

    }

    // 10. Indirimli Urunleri Listele
    private static void indirimliUrunleriListele() {

        System.out.println("\033[35m\n--- INDIRIMDEKI URUNLER ---\033[0m");

        List<Urun> indirimliler = yonetim.indirimliUrunleriGetir();

        Depo.listeyiYazdir(indirimliler);
    }

    // 11. Indirimi Kaldir
    private static void indirimiKaldirMenusu() {

        String kod = metinOku("\nIndirimi kaldirilacak urun kodu: ");

        Urun u = yonetim.urunBul(kod);

        if (u == null) {
            System.out.println("\033[31mUrun bulunamadi!\033[0m");
            return;
        }

        u.indirimiKaldir();

        System.out.println("\033[32mIndirim kaldirildi, liste fiyatina donuldu -> " + u + "\033[0m");

    }

    // 12. Kategori Matrisi ve Depo Ozeti
    private static void genelRaporVeMatris() {

        RaporYardimcisi.kategoriMatrisRaporuYazdir(yonetim.tumUrunler());

        System.out.println("\033[35m\n--- GENEL DEPO OZETI ---\033[0m");
        System.out.println(yonetim.getAnaDepo().ozetHesapla());

    }

    // 13. Multithreading Testi (Runnable + join)
    private static void esZamanliSatisSimulasyonu() throws InterruptedException, YetersizStokException {

        System.out.println("\033[35m\n- Es Zamanli Kasa Satis Simulasyonu (Multithreading Testi) -\033[0m");
        String kod = metinOku("Test edilecek urun kodu (Orn: BZ-102): ");

        Urun u = yonetim.urunBul(kod);

        if (u == null) {
            System.out.println("\033[31mUrun bulunamadi!\033[0m");
            return;
        }

        int baslangicStok = u.getStokAdedi();

        if (baslangicStok <= 0) {
            System.out.println("\033[31mSimulasyon icin urunde en az 1 adet stok olmalidir!\033[0m");
            return;
        }

        System.out.println("\033[34mIslem Oncesi Stok: " + u.getStokAdedi() + " Adet\033[0m");

        int fark = baslangicStok - 1;

        if (fark > 0) {
            u.stokAzalt(fark);
        }

        // Aynı anda satış testi
        Thread kasa1 = new Thread(new EsZamanliSatisGorevi("KASA-1", kod, "SimulasyonTestMusteri-1", 1));
        Thread kasa2 = new Thread(new EsZamanliSatisGorevi("KASA-2", kod, "SimulasyonTestMusteri-2", 1));

        kasa1.start();
        kasa2.start();

        kasa1.join();
        kasa2.join();

        System.out.println("\033[34mIslem Sonrasi Kalan Stok: " + u.getStokAdedi() + "Adet (1 kasa aldi, digeri engellendi)\033[0m");

        // Stoğu ve satış geçmişini testten önceki hale getir
        u.stokArtir(baslangicStok - u.getStokAdedi());
        yonetim.getSatisGecmisi().removeIf(s -> s.getMusteriAdi().contains("(SimulasyonTestMusteri)"));

    }

    // 14. Manuel Dosya Kaydi
    private static void verileriDosyayaKaydet() {

        try {

            yonetim.tumVerileriDosyayaKaydet();

            System.out.println("\033[32mTum urunler ve satis gecmisi 'data/' klasorune basariyla kaydedildi.\033[0m");

        }
        
        catch (IOException e) {
            System.out.println("\033[31mDosya kaydetme hatasi: " + e.getMessage() + "\033[0m");
        }
        finally {
            System.out.println("\033[34mKaydetme denemesi tamamlandi.\033[0m");
        }

    }

    private static String metinOku(String mesaj) {
        System.out.print("\033[33m" + mesaj + "\033[0m");
        return scanner.nextLine().trim();
    }

    private static int intOku(String mesaj) {

        while (true) {

            System.out.print("\033[33m" + mesaj + "\033[0m");

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            }
            
            catch (NumberFormatException e) {
                System.out.println("\033[31mHata: Lutfen gecerli bir tam sayi giriniz!\033[0m");
            }

        }

    }

    private static double doubleOku(String mesaj) {

        while (true) {

            System.out.print("\033[33m" + mesaj + "\033[0m");

            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            }
            
            catch (NumberFormatException e) {
                System.out.println("\033[31mHata: Lutfen gecerli bir ondalikli sayi giriniz!\033[0m");
            }

        }

    }

    private static boolean booleanOku(String mesaj) {

        while (true) {

            System.out.print("\033[33m" + mesaj + "\033[0m");

            String girdi = scanner.nextLine().trim().toUpperCase();

            if (girdi.equals("E") || girdi.equals("EVET") || girdi.equals("TRUE")) {
                return true;
            }

            if (girdi.equals("H") || girdi.equals("HAYIR") || girdi.equals("FALSE")) {
                return false;
            }

            System.out.println("\033[31mHata: Lutfen 'E' (Evet) veya 'H' (Hayir) giriniz!\033[0m");

        }

    }

}
