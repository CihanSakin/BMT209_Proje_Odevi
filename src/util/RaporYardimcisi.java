package util;

import java.util.Comparator;
import java.util.List;

import model.Satis;
import model.Urun;

public final class RaporYardimcisi {

    public static final String[] DESTEKLENEN_KATEGORILER = {"Buzdolabi", "Camasir Makinesi", "Televizyon", "Bulasik Makinesi", "Firin"};

    private RaporYardimcisi() {}

    // Comparator: Fiyata gore sıralama (artan)
    public static Comparator<Urun> fiyataGoreArtanComparator() {

        return new Comparator<Urun>() {

            @Override
            public int compare(Urun u1, Urun u2) {
                return Double.compare(u1.getGuncelFiyat(), u2.getGuncelFiyat());
            }

        };

    }

    // Comparator: Stoga gore siralama (azalan)
    public static Comparator<Urun> stogaGoreAzalanComparator() {

        return new Comparator<Urun>() {

            @Override
            public int compare(Urun u1, Urun u2) {
                return Integer.compare(u2.getStokAdedi(), u1.getStokAdedi());
            }

        };

    }

    // Comparator: Satis tutarina gore (azalan)
    public static Comparator<Satis> satisTutariAzalanComparator() {

        return new Comparator<Satis>() {

            @Override
            public int compare(Satis s1, Satis s2) {
                return Double.compare(s2.getToplamTutar(), s1.getToplamTutar());
            }

        };
        
    }

    public static void kategoriMatrisRaporuYazdir(List<Urun> urunler) {

        // Satırlar: Kategoriler
        // Sütunlar: [0] Çeşit Sayısı, [1] Toplam Stok, [2] Toplam Değer
        double[][] matris = new double[DESTEKLENEN_KATEGORILER.length][3];

        for (Urun u : urunler) {

            for (int i = 0; i < DESTEKLENEN_KATEGORILER.length; i++) {

                if (!u.kategoriAdiGetir().equalsIgnoreCase(DESTEKLENEN_KATEGORILER[i])) {
                    continue;
                }

                matris[i][0] += 1;
                matris[i][1] += u.getStokAdedi();
                matris[i][2] += u.toplamStokDegeriHesapla();

                break;

            }

        }

        System.out.println("\033[35m\nKATEGORI BAZLI STOK VE DEGER MATRISI\033[0m");
        System.out.printf("\033[1;36m%-20s | %-12s | %-12s | %-15s%n\033[0m", "Kategori", "Cesit", "Toplam Stok", "Toplam Deger");
        System.out.println();

        int satir = 0;

        while (satir < DESTEKLENEN_KATEGORILER.length) {

            Integer cesit = Integer.valueOf((int) matris[satir][0]);
            Integer stok = Integer.valueOf((int) matris[satir][1]);
            Double deger = Double.valueOf(matris[satir][2]);
            Boolean stokVarMi = Boolean.valueOf(stok > 0);
            String durum = stokVarMi ? String.format("%.2f TL", deger) : "Stok Yok";

            String satirRengi = stokVarMi ? "\033[32m" : "\033[33m";
            System.out.printf(satirRengi + "%-20s | %-12d | %-12d | %-15s%n\033[0m", DESTEKLENEN_KATEGORILER[satir], cesit, stok, durum);

            satir++;

        }

    }

    public static boolean metinIceriyorMu(String kaynak, String aranan) {

        if (kaynak == null || aranan == null) {
            return false;
        }

        String temizKaynak = kaynak.trim().toLowerCase().replace("ı", "i");
        String temizAranan = aranan.trim().toLowerCase().replace("ı", "i");

        if (temizAranan.length() == 0) return true;
        if (temizKaynak.startsWith(temizAranan)) return true;

        String kisaltilmis = temizKaynak.length() > 50 ? temizKaynak.substring(0, 50) : temizKaynak;

        return kisaltilmis.contains(temizAranan);

    }

    public static void cizgiCiz(int uzunluk) {

        int sayac = 0;

        if (uzunluk <= 0) return;

        System.out.print("\033[36m");
        do {
            System.out.print("=");
            sayac++;
        } while (sayac < uzunluk);

        System.out.print("\033[0m");
        System.out.println();

    }
    
}
