package model;

import exception.GecersizVeriException;

public class Firin extends Urun {

        private double icHacimLitre;
        private float maxSicaklik;
        private int programSayisi;
        private boolean kendiniTemizleme;

        public Firin(String urunKodu, String ad, String marka, double listeFiyati, int stokAdedi, double icHacimLitre, float maxSicaklik, int programSayisi, boolean kendiniTemizleme) {

            super(urunKodu, ad, marka, listeFiyati, stokAdedi);

            setIcHacimLitre(icHacimLitre);

            this.icHacimLitre = icHacimLitre;
            this.maxSicaklik = maxSicaklik;
            this.programSayisi = programSayisi;
            this.kendiniTemizleme = kendiniTemizleme;

        }

        @Override
        public String kategoriAdiGetir() {

            return "Firin";

        }

        @Override
        public int garantiSuresiAy() {

            return 24; // Dayanıklı tüketim malları için asgari 2 yıl garanti

        }

        public double getIcHacimLitre() {

            return icHacimLitre;

        }

        public void setIcHacimLitre(double icHacimLitre) {

            if (icHacimLitre < 10 || icHacimLitre > 120) {
                throw new GecersizVeriException("Ic hacim 10 ila 120 arasinda olmalidir!");
            }

            this.icHacimLitre = icHacimLitre;

        }

        public float getMaxSicaklik() {

            return maxSicaklik;

        }
        public void setMaxSicaklik(float maxSicaklik) {

            this.maxSicaklik = maxSicaklik;

        }

        public int getProgramSayisi() {
            return programSayisi;
        }

        public void setProgramSayisi(int programSayisi) {
            this.programSayisi = programSayisi;
        }

        public boolean isKendiniTemizleme() {

            return kendiniTemizleme;

        }

        public void setKendiniTemizleme(boolean kendiniTemizleme) {

            this.kendiniTemizleme = kendiniTemizleme;

        }

        @Override
        public String toString() {

            return super.toString() + String.format(" | %f Litre | %f Max Sicaklik | %d Program Sayisi | (Kendini Temizleme: %s)", icHacimLitre, maxSicaklik, programSayisi, kendiniTemizleme ? "Evet" : "Hayir");

        }


}
