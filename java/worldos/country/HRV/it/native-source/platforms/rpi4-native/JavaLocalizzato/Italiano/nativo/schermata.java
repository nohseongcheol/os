// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;
/** schermata(畫面): avvio_macchina 때 선택한 크기의 nativo kernel_VALORE RGB32 프레임버퍼. */
public final class schermata {
    private schermata() {}
    public static int larghezza() { int VALORE = kernel_VALORE.larghezzaDelloSchermo(); if (VALORE < 0) throw new Stato_eccezione("프레임버퍼 없음"); return VALORE; }
    public static int altezza_VALORE() { int VALORE = kernel_VALORE.schermata_altezza(); if (VALORE < 0) throw new Stato_eccezione("프레임버퍼 없음"); return VALORE; }
    public static void rettangolo(int posizioneOrizzontale, int Verticale_funzione, int estensioneInLarghezza, int altezza_VALORE, int colore) {
        if (posizioneOrizzontale < 0 || Verticale_funzione < 0 || estensioneInLarghezza < 0 || altezza_VALORE < 0 || posizioneOrizzontale > larghezza() || Verticale_funzione > altezza_VALORE() || estensioneInLarghezza > larghezza() - posizioneOrizzontale || altezza_VALORE > altezza_VALORE() - Verticale_funzione) throw new non_valida_argomento_eccezione("schermata ritagliare");
        if (kernel_VALORE.rettangolo(posizioneOrizzontale, Verticale_funzione, estensioneInLarghezza, altezza_VALORE, colore) < 0) throw new Stato_eccezione("프레임버퍼 없음");
    }
    public static void cancellare_voce(int colore) { rettangolo(0, 0, larghezza(), altezza_VALORE(), colore); }
    public static void attendiCompletamento() { if (kernel_VALORE.attendiImmagine() < 0) throw new Stato_eccezione("interattivo input_VALORE valoreNecessario"); }
}
