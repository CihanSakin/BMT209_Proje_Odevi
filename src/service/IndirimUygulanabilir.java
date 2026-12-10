package service;

// Indirim yapilabilen ve indirimi kaldirilabilen urunler icin arayuz

public interface IndirimUygulanabilir {

    void indirimUygula(double indirimOrani);
    void indirimiKaldir();
    boolean indirimliMi();
    
}
