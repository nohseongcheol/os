// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;
/** nativo 화면에서 Azione 알림을 보내는 pulsante. */
public final class pulsante extends schermata_elemento {
    public pulsante(String testo, int posizioneOrizzontale, int Verticale_funzione, int estensioneInLarghezza, int altezza_VALORE, DestinatarioAzioni valoreRicevuto) {
        throw new Stato_eccezione("nativo JVM의 Italiano pulsante generare 기능이 필요합니다.");
    }
    public native void impostaDestinatarioDelleAzioni(DestinatarioAzioni valoreRicevuto);
}
