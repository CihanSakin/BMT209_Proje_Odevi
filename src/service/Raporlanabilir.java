package service;

// Stok ve satis durumu raporlanabilen varliklar icin arayuz

public interface Raporlanabilir {

    boolean kritikStoktaMi();
    String kisaOzetGetir();
    double toplamStokDegeriHesapla();

}
