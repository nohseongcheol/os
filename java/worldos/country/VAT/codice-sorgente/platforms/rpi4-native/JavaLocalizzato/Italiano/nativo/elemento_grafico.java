// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;
/** Italiano schermata 구성요소를 만드는 편의 FUNZIONE_VALORE. */
public final class elemento_grafico {
    private elemento_grafico() {}
    public static void invocaPiùTardi(AttivitàEseguibile task_Action) { evento_coda.invocaPiùTardi(task_Action); }
    public static Etichetta tag_VALORE(String testo, int posizioneOrizzontale, int Verticale_funzione, int estensioneInLarghezza, int altezza_VALORE) {
        return new Etichetta(testo, posizioneOrizzontale, Verticale_funzione, estensioneInLarghezza, altezza_VALORE);
    }
    public static pulsante pulsante(String testo, int posizioneOrizzontale, int Verticale_funzione, int estensioneInLarghezza, int altezza_VALORE, DestinatarioAzioni valoreRicevuto) {
        return new pulsante(testo, posizioneOrizzontale, Verticale_funzione, estensioneInLarghezza, altezza_VALORE, valoreRicevuto);
    }
    public static campo_di_testo campo_di_testo(String testo, int posizioneOrizzontale, int Verticale_funzione, int estensioneInLarghezza, int altezza_VALORE) {
        return new campo_di_testo(testo, posizioneOrizzontale, Verticale_funzione, estensioneInLarghezza, altezza_VALORE);
    }
}
