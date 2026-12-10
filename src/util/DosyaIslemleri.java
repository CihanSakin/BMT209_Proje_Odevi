package util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

import model.Buzdolabi;
import model.CamasirMakinesi;
import model.Satis;
import model.Televizyon;
import model.Urun;

public final class DosyaIslemleri {

    private static final String VERI_KLASORU = "veri";
    private static final String URUN_DOSYA_YOLU = VERI_KLASORU + File.separator + "urunler.txt";
    private static final String SATIS_DOSYA_YOLU = VERI_KLASORU + File.separator + "satislar.txt";
    private static final DateTimeFormatter TARIH_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private DosyaIslemleri() {}

    private static void klasorKontrol() {

        File klasor = new File(VERI_KLASORU);

        if (!klasor.exists()) {
            klasor.mkdirs();
        }

    }

    public static void satislariKaydet(Collection<Satis> satislar) throws IOException {

        klasorKontrol();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SATIS_DOSYA_YOLU))) {

            for (Satis s : satislar) {

                String satir = String.join(";", String.valueOf(s.getSatisId()), s.getUrunKodu(), s.getUrunAdi(), s.getMusteriAdi(), String.valueOf(s.getAdet()), String.valueOf(s.getToplamTutar()), s.getSatisTarihi().format(TARIH_FORMAT));

                writer.write(satir);
                writer.newLine();

            }

        }

    }

    public static List<Satis> satislariYukle() {

        List<Satis> liste = new ArrayList<>();

        File dosya = new File(SATIS_DOSYA_YOLU);

        if (!dosya.exists()) {
            return liste;
        }

        Scanner dosyaScanner = null;

        try {

            dosyaScanner = new Scanner(dosya);

            while (dosyaScanner.hasNextLine()) {

                String satir = dosyaScanner.nextLine().trim();

                if (satir.isEmpty()) {
                    continue;
                }

                String[] parcalar = satir.split(";");

                if (parcalar.length == 7) {

                    long id = Long.parseLong(parcalar[0]);
                    String kod = parcalar[1];
                    String ad = parcalar[2];
                    String musteri = parcalar[3];
                    int adet = Integer.parseInt(parcalar[4]);
                    double tutar = Double.parseDouble(parcalar[5]);
                    LocalDateTime tarih = LocalDateTime.parse(parcalar[6], TARIH_FORMAT);

                    liste.add(new Satis(id, kod, ad, musteri, adet, tutar, tarih));

                }

            }
        }
        
        catch (FileNotFoundException | RuntimeException e) {

            System.out.println("Uyari: Satis gecmisi okunurken hata olustu -> " + e.getMessage());

        }
        
        finally {

            if (dosyaScanner != null) {
                dosyaScanner.close();
            }

        }

        return liste;

    }

    public static void urunleriKaydet(Collection<Urun> urunler) throws IOException {

        klasorKontrol();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(URUN_DOSYA_YOLU))) {

            for (Urun u : urunler) {

                if (u instanceof Buzdolabi b) {
                    writer.write(String.join(";", "BUZDOLABI", b.getUrunKodu(), b.getAd(), b.getMarka(), String.valueOf(b.getListeFiyati()), String.valueOf(b.getStokAdedi()), String.valueOf(b.getEnerjiSinifi()), String.valueOf(b.getAgirlikKg()), String.valueOf(b.isUcretsizKurulum()), String.valueOf(b.getIcHacimLitre()), String.valueOf(b.isNoFrost()), String.valueOf(b.getKapiSayisi()), b.getRenk()));
                }
                
                else if (u instanceof CamasirMakinesi cm) {
                    writer.write(String.join(";", "CAMASIR", cm.getUrunKodu(), cm.getAd(), cm.getMarka(), String.valueOf(cm.getListeFiyati()), String.valueOf(cm.getStokAdedi()), String.valueOf(cm.getEnerjiSinifi()), String.valueOf(cm.getAgirlikKg()), String.valueOf(cm.isUcretsizKurulum()), String.valueOf(cm.getYikamaKapasitesiKg()), String.valueOf(cm.getSikmaDevri()), String.valueOf(cm.isKurutmaliMi()), String.valueOf(cm.getSuTuketimiLitre())));
                }
                
                else if (u instanceof Televizyon tv) {
                    writer.write(String.join(";", "TV", tv.getUrunKodu(), tv.getAd(), tv.getMarka(), String.valueOf(tv.getListeFiyati()), String.valueOf(tv.getStokAdedi()), String.valueOf(tv.getEkranBoyutuInc()), tv.getCozunurluk(), String.valueOf(tv.isSmartTv()), tv.getPanelTipi()));
                }

                writer.newLine();

            }

        }

    }

    public static List<Urun> urunleriYukle() {

        List<Urun> urunler = new ArrayList<>();

        File dosya = new File(URUN_DOSYA_YOLU);

        if (!dosya.exists()) {
            return urunler;
        }

        try (Scanner sc = new Scanner(dosya)) {

            while (sc.hasNextLine()) {

                String satir = sc.nextLine().trim();

                if (satir.isEmpty()) {
                    continue;
                }

                String[] p = satir.split(";");

                switch (p[0]) {

                    case "BUZDOLABI":

                        urunler.add(new Buzdolabi(p[1], p[2], p[3], Double.parseDouble(p[4]), Integer.parseInt(p[5]), p[6].charAt(0), Double.parseDouble(p[7]), Boolean.parseBoolean(p[8]), Short.parseShort(p[9]), Boolean.parseBoolean(p[10]), Byte.parseByte(p[11]), p[12]));
                        break;

                    case "CAMASIR":
                    
                        urunler.add(new CamasirMakinesi(p[1], p[2], p[3], Double.parseDouble(p[4]), Integer.parseInt(p[5]), p[6].charAt(0), Double.parseDouble(p[7]), Boolean.parseBoolean(p[8]), Integer.parseInt(p[9]), Integer.parseInt(p[10]), Boolean.parseBoolean(p[11]), Float.parseFloat(p[12])));
                        break;

                    case "TV":
                        
                        urunler.add(new Televizyon(p[1], p[2], p[3], Double.parseDouble(p[4]), Integer.parseInt(p[5]), Integer.parseInt(p[6]), p[7], Boolean.parseBoolean(p[8]), p[9]));
                        break;

                }

            }

        }
        
        catch (Exception e) {
            System.out.println("Uyari: Urunler dosyadan yuklenemedi -> " + e.getMessage());
        }

        return urunler;

    }
    
}
