// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;
/** nativo JVM schermata 객체의 valoreComune 계약. 표준 Swing 객체를 보관하지 않는다. */
public abstract class schermata_elemento {
    public native String leggiTesto();
    public native void scrivere_SMS(String testo);
    public native void impostaLimiti(int posizioneOrizzontale, int Verticale_funzione, int estensioneInLarghezza, int altezza_VALORE);
}
