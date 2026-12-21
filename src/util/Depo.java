package util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import model.Urun;

// Sınırlı tür parametreli Generic Depo sınıfı

public class Depo<T extends Urun> {

    // Paket ici (default) erisim duzeyi ornegi
    private final String depoAdi;

    // Ic ice koleksiyon - Kategori Adi -> Urun Listesi
    private final Map<String, List<T>> kategoriMap;

    // Nested (iç) sınıf ornegi - Depo ozet istatistigini tutar
    public static class DepoOzet {

        private final int toplamCesit;
        private final int toplamAdet;
        private final double toplamDeger;

        public DepoOzet(int toplamCesit, int toplamAdet, double toplamDeger) {
            this.toplamCesit = toplamCesit;
            this.toplamAdet = toplamAdet;
            this.toplamDeger = toplamDeger;
        }

        @Override
        public String toString() {
            return String.format("Cesit: %d | Toplam Stok: %d Adet | Toplam Deger: %.2f TL", toplamCesit, toplamAdet, toplamDeger);
        }

    }

    public Depo(String depoAdi) {

        this.depoAdi = depoAdi;
        this.kategoriMap = new HashMap<>();

    }

    String depoAdiGetir() {
        return depoAdi;
    }

    public void urunEkle(T urun) {

        String kategori = urun.kategoriAdiGetir();
        kategoriMap.computeIfAbsent(kategori, k -> new ArrayList<>()).add(urun);

    }

    public boolean urunSil(T urun) {

        String kategori = urun.kategoriAdiGetir();
        List<T> liste = kategoriMap.get(kategori);

        if (liste == null || !liste.remove(urun)) {
            return false;
        }

        if (liste.isEmpty()) {
            kategoriMap.remove(kategori);
        }

        return true;

    }

    public List<T> tumUrunleriGetir() {

        List<T> hepsi = new ArrayList<>();

        for (List<T> liste : kategoriMap.values()) {
            hepsi.addAll(liste);
        }

        return hepsi;

    }

    public Map<String, List<T>> getKategoriMap() {

        return kategoriMap;

    }

    public DepoOzet ozetHesapla() {

        List<T> hepsi = tumUrunleriGetir();

        int adet = 0;
        double deger = 0;

        for (T u : hepsi) {

            adet += u.getStokAdedi();
            deger += u.toplamStokDegeriHesapla();

        }

        return new DepoOzet(hepsi.size(), adet, deger);

    }

    public static <E extends Urun> E kodaGoreBul(List<E> liste, String kod) {

        for (E eleman : liste) {

            if (eleman.getUrunKodu().equalsIgnoreCase(kod.trim())) {
                return eleman;
            }

        }

        return null;

    }

    public static <E extends Urun> List<E> benzersizUrunleriGetir(List<E> liste) {

        return new ArrayList<>(new HashSet<>(liste));

    }

    public static double genelStokDegeriTopla(List<? extends Urun> urunListesi) {

        double toplam = 0;

        for (Urun u : urunListesi) {
            toplam += u.toplamStokDegeriHesapla();
        }

        return toplam;

    }

    public static void listeyiYazdir(List<?> liste) {

        if (liste == null || liste.isEmpty()) {
            System.out.println("\033[33m  (Kayit bulunamadi)\033[0m");
            return;
        }

        for (Object obj : liste) {
            System.out.println("\033[36m  -> " + obj + "\033[0m");
        }

    }
    
}
