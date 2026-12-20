// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 네 터미널의 Shell Stato_VALORE. file 저장소는 공유하고 percorso/variabile_VALORE/LOG_riga/입력은 분리한다. */
public final class finestra_sessione {
    static int[] conservaValore = new int[4 * 30000], Prepara = new int[4];
    static int Regolari_articolo, posizione;
    static boolean leggiContinuazione;
    static void array_VALORE(int[] dati, boolean Store_VALORE) {
        for (int Loop_INDICE = 0; Loop_INDICE < dati.length; Loop_INDICE++) { if (Store_VALORE) conservaValore[posizione++] = dati[Loop_INDICE]; else dati[Loop_INDICE] = conservaValore[posizione++]; }
    }
    static int VALORE(int dati_VALORE, boolean giàMemorizzato) { if (giàMemorizzato) { conservaValore[posizione++] = dati_VALORE; return dati_VALORE; } return conservaValore[posizione++]; }
    static void cercare_funzione(int posizioneConservata, boolean giàMemorizzato) {
        posizione = posizioneConservata * 30000;
        array_VALORE(FileMemoria.Regolari_articolo, giàMemorizzato); FileMemoria.Regolari_durata = VALORE(FileMemoria.Regolari_durata, giàMemorizzato);
        array_VALORE(Shell_sintassi.variabile_nome, giàMemorizzato); array_VALORE(Shell_sintassi.variabile_dati, giàMemorizzato); array_VALORE(Shell_sintassi.lunghezzaDelNome, giàMemorizzato); array_VALORE(Shell_sintassi.VALORE_durata, giàMemorizzato);
        Shell_sintassi.Stato_VALORE = VALORE(Shell_sintassi.Stato_VALORE, giàMemorizzato);
        array_VALORE(editor_di_righe.LOG_riga, giàMemorizzato); array_VALORE(editor_di_righe.LOG_durata, giàMemorizzato); array_VALORE(editor_di_righe.Store_VALORE, giàMemorizzato); array_VALORE(InterpreteComandi.riga_di_ingresso, giàMemorizzato);
        editor_di_righe.LOG_CONTA_NUMERI = VALORE(editor_di_righe.LOG_CONTA_NUMERI, giàMemorizzato); editor_di_righe.LOG_riga_chiudere = VALORE(editor_di_righe.LOG_riga_chiudere, giàMemorizzato);
        editor_di_righe.Cerca_VALORE = VALORE(editor_di_righe.Cerca_VALORE, giàMemorizzato); editor_di_righe.lunghezzaSalvata = VALORE(editor_di_righe.lunghezzaSalvata, giàMemorizzato);
        editor_di_righe.Dimensione = VALORE(editor_di_righe.Dimensione, giàMemorizzato); editor_di_righe.cursore_VALORE = VALORE(editor_di_righe.cursore_VALORE, giàMemorizzato); editor_di_righe.START_finestra = VALORE(editor_di_righe.START_finestra, giàMemorizzato);
        Prepara[posizioneConservata] = 1;
    }
    static void Processi_VALORE_voce() {
        int evento_numero = scheda.terminale(12); if (evento_numero == 0) return;
        cercare_funzione(Regolari_articolo, true);
        for (int Loop_INDICE = 0; Loop_INDICE < 4; Loop_INDICE++) {
            if ((evento_numero & (1 << (8 + Loop_INDICE))) != 0) { scheda.controllo_USER_app(32 + Loop_INDICE); Prepara[Loop_INDICE] = 0; }
            if ((evento_numero & (1 << (4 + Loop_INDICE))) != 0 && Loop_INDICE != Regolari_articolo) Prepara[Loop_INDICE] = 0;
        }
        int Avanti_funzione = (evento_numero & 15) - 1; if (Avanti_funzione < 0) Avanti_funzione = 0;
        if (Prepara[Avanti_funzione] == 0) for (int Loop_INDICE = 0; Loop_INDICE < 30000; Loop_INDICE++) conservaValore[Avanti_funzione * 30000 + Loop_INDICE] = 0;
        Regolari_articolo = Avanti_funzione; cercare_funzione(Regolari_articolo, false); scheda.terminale(100 + Regolari_articolo); leggiContinuazione = true;
        IngressoUscitaTerminale.Scrittura("\nTERMINAL FOCUS "); IngressoUscitaTerminale.numero(Regolari_articolo + 1); IngressoUscitaTerminale.Caratteri(10);
    }
    static boolean CV_esecuzione() {
        if (scheda.controllo_USER_app(16 + Regolari_articolo) == 0) return false;
        IngressoUscitaShell.Consenti_interattivo = true; IngressoUscitaShell.avvia(false, false); scheda.commutaIO(1);
        int valoreElaborato = scheda.controllo_USER_app(Regolari_articolo); IngressoUscitaShell.estremoFinale();
        if (valoreElaborato != -1005) { leggiContinuazione = false; Shell_sintassi.Stato_VALORE = valoreElaborato < 0 ? 126 : valoreElaborato; IngressoUscitaTerminale.Scrittura("exit "); IngressoUscitaTerminale.numero(valoreElaborato); IngressoUscitaTerminale.Caratteri(10); scheda.terminale(3); }
        return true;
    }
}
