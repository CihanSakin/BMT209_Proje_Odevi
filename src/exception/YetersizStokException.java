package exception;

// Stokta yeterli urun bulunmadiginda firlatilan checked exception sinifi

public class YetersizStokException extends Exception {

    public YetersizStokException(String mesaj) {

        super(mesaj);

    }

}
