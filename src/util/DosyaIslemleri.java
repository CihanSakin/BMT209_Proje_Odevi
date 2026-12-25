package util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.GsonBuilder;

import model.Buzdolabi;
import model.CamasirMakinesi;
import model.Televizyon;
import model.BulasikMakinesi;
import model.Firin;
import model.Urun;
import model.Satis;


public final class DosyaIslemleri {

    private static final String VERI_KLASORU = "data";
    private static final String URUN_DOSYA_YOLU = VERI_KLASORU + File.separator + "urunler.json";
    private static final String SATIS_DOSYA_YOLU = VERI_KLASORU + File.separator + "satislar.json";
    private static final Gson PRETTY_GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final DateTimeFormatter TARIH_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private DosyaIslemleri() {}

    private static void klasorKontrol() {

        File klasor = new File(VERI_KLASORU);

        if (!klasor.exists()) {
            klasor.mkdirs();
        }

    }

    public static synchronized void satislariKaydet(Collection<Satis> satislar) throws IOException {

        klasorKontrol();

        List<SatisKaydi> kayitlar = new ArrayList<>();

        for (Satis satis : satislar) {
            kayitlar.add(new SatisKaydi(satis));
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SATIS_DOSYA_YOLU, java.nio.charset.StandardCharsets.UTF_8))) {
            writer.write(PRETTY_GSON.toJson(kayitlar));
        }

    }

    public static List<Satis> satislariYukle() {

        List<Satis> liste = new ArrayList<>();

        File dosya = new File(SATIS_DOSYA_YOLU);

        if (!dosya.exists() || dosya.length() == 0) {
            return liste;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(dosya))) {
            JsonArray jsonSatislar = JsonParser.parseReader(reader).getAsJsonArray();
            Gson gson = new Gson();

            for (int i = 0; i < jsonSatislar.size(); i++) {
                SatisKaydi kayit = gson.fromJson(jsonSatislar.get(i), SatisKaydi.class);
                liste.add(new Satis(
                    kayit.satisId,
                    kayit.urunKodu,
                    kayit.urunAdi,
                    kayit.musteriAdi,
                    kayit.adet,
                    kayit.toplamTutar,
                    LocalDateTime.parse(kayit.satisTarihi, TARIH_FORMAT)
                ));
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Uyari: Satis gecmisi okunurken hata olustu -> " + e.getMessage());
        }
        return liste;
    }

    public static void urunleriKaydet(Collection<Urun> urunler) throws IOException {

        klasorKontrol();

        Gson gson = new Gson();
        JsonArray jsonUrunler = new JsonArray();

        for (Urun u : urunler) {
            JsonObject jsonUrun = gson.toJsonTree(u).getAsJsonObject();

            if (u instanceof Buzdolabi) {
                jsonUrun.addProperty("tur", "BUZDOLABI");
            }
            else if (u instanceof CamasirMakinesi) {
                jsonUrun.addProperty("tur", "CAMASIR");
            }
            else if (u instanceof Televizyon) {
                jsonUrun.addProperty("tur", "TV");
            }
            else if (u instanceof BulasikMakinesi) {
                jsonUrun.addProperty("tur", "BULASIKMAKINESI");
            }
            else if (u instanceof Firin) {
                jsonUrun.addProperty("tur", "FIRIN");
            }

            jsonUrunler.add(jsonUrun);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(URUN_DOSYA_YOLU, java.nio.charset.StandardCharsets.UTF_8))) {
            writer.write(PRETTY_GSON.toJson(jsonUrunler));
        }
    }

    public static List<Urun> urunleriYukle() {

        List<Urun> urunler = new ArrayList<>();

        File dosya = new File(URUN_DOSYA_YOLU);

        if (!dosya.exists() || dosya.length() == 0) {
            return urunler;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(dosya))) {
            JsonArray jsonUrunler = JsonParser.parseReader(reader).getAsJsonArray();

            for (int i = 0; i < jsonUrunler.size(); i++) {
                JsonObject jsonUrun = jsonUrunler.get(i).getAsJsonObject();
                Urun urun;

                switch (jsonUrun.get("tur").getAsString()) {
                    case "BUZDOLABI":
                        urun = new Buzdolabi(
                            jsonUrun.get("urunKodu").getAsString(),
                            jsonUrun.get("ad").getAsString(),
                            jsonUrun.get("marka").getAsString(),
                            jsonUrun.get("listeFiyati").getAsDouble(),
                            jsonUrun.get("stokAdedi").getAsInt(),
                            jsonUrun.get("enerjiSinifi").getAsString().charAt(0),
                            jsonUrun.get("agirlikKg").getAsDouble(),
                            jsonUrun.get("ucretsizKurulum").getAsBoolean(),
                            jsonUrun.get("icHacimLitre").getAsShort(),
                            jsonUrun.get("noFrost").getAsBoolean(),
                            jsonUrun.get("kapiSayisi").getAsByte(),
                            jsonUrun.get("renk").getAsString()
                        );
                        break;
                    
                    case "CAMASIR":
                        urun = new CamasirMakinesi(
                            jsonUrun.get("urunKodu").getAsString(),
                            jsonUrun.get("ad").getAsString(),
                            jsonUrun.get("marka").getAsString(),
                            jsonUrun.get("listeFiyati").getAsDouble(),
                            jsonUrun.get("stokAdedi").getAsInt(),
                            jsonUrun.get("enerjiSinifi").getAsString().charAt(0),
                            jsonUrun.get("agirlikKg").getAsDouble(),
                            jsonUrun.get("ucretsizKurulum").getAsBoolean(),
                            jsonUrun.get("yikamaKapasitesiKg").getAsInt(),
                            jsonUrun.get("sikmaDevri").getAsInt(),
                            jsonUrun.get("kurutmaliMi").getAsBoolean(),
                            jsonUrun.get("suTuketimiLitre").getAsFloat()
                        );
                        break;
                    
                    case "TV":
                        urun = new Televizyon(
                            jsonUrun.get("urunKodu").getAsString(),
                            jsonUrun.get("ad").getAsString(),
                            jsonUrun.get("marka").getAsString(),
                            jsonUrun.get("listeFiyati").getAsDouble(),
                            jsonUrun.get("stokAdedi").getAsInt(),
                            jsonUrun.get("ekranBoyutuInc").getAsInt(),
                            jsonUrun.get("cozunurluk").getAsString(),
                            jsonUrun.get("smartTv").getAsBoolean(),
                            jsonUrun.get("panelTipi").getAsString()
                        );
                        break;

                    case "BULASIKMAKINESI":
                        urun = new BulasikMakinesi(
                            jsonUrun.get("urunKodu").getAsString(),
                            jsonUrun.get("ad").getAsString(),
                            jsonUrun.get("marka").getAsString(),
                            jsonUrun.get("listeFiyati").getAsDouble(),
                            jsonUrun.get("stokAdedi").getAsInt(),
                            jsonUrun.get("enerjiSinifi").getAsString().charAt(0),
                            jsonUrun.get("agirlikKg").getAsDouble(),
                            jsonUrun.get("ucretsizKurulum").getAsBoolean(),
                            jsonUrun.get("kisilikKapasite").getAsInt(),
                            jsonUrun.get("programSayisi").getAsInt(),
                            jsonUrun.get("suTuketimiLitre").getAsFloat(),
                            jsonUrun.get("otomatikKapiAcma").getAsBoolean()
                        );
                        break;

                    case "FIRIN":
                        urun = new Firin(
                            jsonUrun.get("urunKodu").getAsString(),
                            jsonUrun.get("ad").getAsString(),
                            jsonUrun.get("marka").getAsString(),
                            jsonUrun.get("listeFiyati").getAsDouble(),
                            jsonUrun.get("stokAdedi").getAsInt(),
                            jsonUrun.get("icHacimLitre").getAsDouble(),
                            jsonUrun.get("maxSicaklik").getAsFloat(),
                            jsonUrun.get("programSayisi").getAsInt(),
                            jsonUrun.get("kendiniTemizleme").getAsBoolean()
                        );
                        break;

                    default:
                        continue;
                }

                if (jsonUrun.has("indirimde") && jsonUrun.get("indirimde").getAsBoolean()) {
                    double guncel = jsonUrun.get("guncelFiyat").getAsDouble();
                    double hamOran = (urun.getListeFiyati() - guncel) * 100.0 / urun.getListeFiyati();
                    double guvenliOran = Math.max(1.0, Math.min(95.0, hamOran));
                    urun.indirimUygula(guvenliOran);
                }

                urunler.add(urun);
                
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Uyari: Urunler dosyadan yuklenemedi -> " + e.getMessage());
        }

        return urunler;
    }

    private static class SatisKaydi {
        private long satisId;
        private String urunKodu;
        private String urunAdi;
        private String musteriAdi;
        private int adet;
        private double toplamTutar;
        private String satisTarihi;

        private SatisKaydi() {}

        SatisKaydi(Satis satis) {
            this.satisId = satis.getSatisId();
            this.urunKodu = satis.getUrunKodu();
            this.urunAdi = satis.getUrunAdi();
            this.musteriAdi = satis.getMusteriAdi();
            this.adet = satis.getAdet();
            this.toplamTutar = satis.getToplamTutar();
            this.satisTarihi = satis.getSatisTarihi().format(TARIH_FORMAT);
        }
    }

}
