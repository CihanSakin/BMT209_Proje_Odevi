package exception;

// Fiyat, indirim orani veya bos/null veri girislerinde firlatilan unchecked exception sinifi

public class GecersizVeriException extends RuntimeException {

    public GecersizVeriException(String mesaj) {

        super(mesaj);

    }

}
