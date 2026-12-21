package model;

import exception.GecersizVeriException;

public class BulasikMakinesi extends BuyukEvAleti{

    private int kisilikKapasite;
    private int programSayisi;
    private float suTuketimiLitre;
    private boolean otomatikKapiAcma;

    public BulasikMakinesi(String urunKodu, String ad, String marka, double listeFiyati, int stokAdedi, char enerjiSinifi, double agirlikKg, boolean ucretsizKurulum, int kisilikKapasite, int programSayisi, float suTuketimiLitre, boolean otomatikKapiAcma) {

            super(urunKodu, ad, marka, listeFiyati, stokAdedi, enerjiSinifi, agirlikKg, ucretsizKurulum);

            setKisilikKapasite(kisilikKapasite);

            this.kisilikKapasite = kisilikKapasite;
            this.programSayisi = programSayisi;
            this.suTuketimiLitre = suTuketimiLitre;
            this.otomatikKapiAcma = otomatikKapiAcma;
        }

        @Override
        public String kategoriAdiGetir() {

            return "Bulasik Makinesi";

        }

        @Override
        public String kurulumNotuGetir() {

            return "Nakliye emniyet vidalari sokulup su giris/gider hortumlari baglanmalidir.";

        }

        public int getKisilikKapasite() {

            return kisilikKapasite;

        }

        public void setKisilikKapasite(int kisilikKapasite) {

            if (kisilikKapasite < 3 || kisilikKapasite > 20) {
                throw new GecersizVeriException("Yikama kapasitesi 3-20 kişi arasinda olmalidir!");
            }

            this.kisilikKapasite = kisilikKapasite;

        }

        public int getProgramSayisi() {

            return programSayisi;

        }

        public void setProgramSayisi(int programSayisi) {

            this.programSayisi = programSayisi;

        }

        public boolean isOtomatikKapiAcma() {

            return otomatikKapiAcma;

        }

        public void setOtomatikKapiAcma(boolean otomatikKapiAcma) {

            this.otomatikKapiAcma = otomatikKapiAcma;

        }

        public float getSuTuketimiLitre() {

            return suTuketimiLitre;

        }

        public void setSuTuketimiLitre(float suTuketimiLitre) {

            this.suTuketimiLitre = suTuketimiLitre;

        }

        @Override
        public String toString() {

            return super.toString() + String.format(" | Kişilik Kapasite: %dkişi | Program Sayısı: %d | Otomatik Kapak açma: %s", kisilikKapasite, programSayisi, otomatikKapiAcma ? "Evet" : "Hayir");

        }


}
