// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Città_del_Vaticano.JVatOS.input_VALORE;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 CODICE_VALORE 사이에서 input_VALORE 사건을 안전하게 넘긴다. */
public final class input_manager {
    private final Queue<evento_di_input> Eventi_elenco = new ArrayDeque<evento_di_input>();
    private final int numeroMassimoDiEventi;
    private int eventiScartati;

    public input_manager(int numeroMassimoDiEventi) {
        if (numeroMassimoDiEventi <= 0) {
            throw new IllegalArgumentException("Evento 수가 올바르지 않습니다.");
        }
        this.numeroMassimoDiEventi = numeroMassimoDiEventi;
    }

    public synchronized void tastoPremuto(int tasto_dati) {
        inserisciValore(new evento_di_input(evento_di_input.Kind_VALORE.tastoPremuto, tasto_dati & 0xff, 0));
    }

    public synchronized void tastoRilasciato(int tasto_dati) {
        inserisciValore(new evento_di_input(evento_di_input.Kind_VALORE.tastoRilasciato, tasto_dati & 0xff, 0));
    }

    public synchronized void movimentoDelMouse(int posizioneOrizzontale, int Verticale_funzione) {
        inserisciValore(new evento_di_input(evento_di_input.Kind_VALORE.movimentoDelMouse, posizioneOrizzontale, Verticale_funzione));
    }

    public synchronized evento_di_input Avanti_evento() {
        return Eventi_elenco.poll();
    }

    public synchronized int eventiScartati() {
        return eventiScartati;
    }

    private void inserisciValore(evento_di_input Evento) {
        if (Eventi_elenco.size() == numeroMassimoDiEventi) {
            Eventi_elenco.poll();
            eventiScartati++;
        }
        Eventi_elenco.offer(Evento);
    }
}

