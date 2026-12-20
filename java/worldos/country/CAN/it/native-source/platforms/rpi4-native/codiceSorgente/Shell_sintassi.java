// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 제한된 interattivo Shell 문법. 파이프는 순차 Esegui_comando, 환경은 같은 셸에서 공유한다. */
public final class Shell_sintassi {
    static int[] codiceSorgente = new int[4 * 4096], Kind_VALORE = new int[4 * 128], avvia = new int[4 * 128], estremoFinale = new int[4 * 128];
    static int[] variabile_nome = new int[16 * 32], variabile_dati = new int[16 * 256], lunghezzaDelNome = new int[16], VALORE_durata = new int[16];
    static int[] script_VALORE = new int[4 * 16384];
    static int Stato_VALORE, valoreDellaProfondità, giàScritto;
    static boolean connessioneInCorso, script_chiudere, estensione_errore;
    static boolean nome_carattere(int punto_di_codice) { return punto_di_codice >= 'a' && punto_di_codice <= 'z' || punto_di_codice >= 'A' && punto_di_codice <= 'Z' || punto_di_codice == '_' || punto_di_codice >= 128; }
    static boolean suffissoDelNome(int punto_di_codice) { return nome_carattere(punto_di_codice) || punto_di_codice >= '0' && punto_di_codice <= '9'; }
    static void errore(String testo) { scheda.commutaIO(0); IngressoUscitaTerminale.Scrittura("comando analizzare_VALORE: "); IngressoUscitaTerminale.Scrittura(testo); IngressoUscitaTerminale.Caratteri(10); Stato_VALORE = 2; }
    static int Lettura(int voce_CONTA_NUMERI, int profonditàAttuale) {
        int Regolari_INDICE = 0, totale_CONTA_NUMERI = 0, BASE_funzione = profonditàAttuale * 4096, carattere_speciale = profonditàAttuale * 128;
        while (Regolari_INDICE < voce_CONTA_NUMERI) {
            while (Regolari_INDICE < voce_CONTA_NUMERI && (codiceSorgente[BASE_funzione + Regolari_INDICE] == 32 || codiceSorgente[BASE_funzione + Regolari_INDICE] == 9)) Regolari_INDICE++;
            if (Regolari_INDICE == voce_CONTA_NUMERI || codiceSorgente[BASE_funzione + Regolari_INDICE] == '#') break;
            if (totale_CONTA_NUMERI == 128) { errore("낱말이 너무 많습니다"); return -1; }
            int START_funzione = Regolari_INDICE, punto_di_codice = codiceSorgente[BASE_funzione + Regolari_INDICE], dati_Kind = 0;
            if (punto_di_codice == ';') { dati_Kind = 1; Regolari_INDICE++; }
            else if (punto_di_codice == '&') { if (Regolari_INDICE + 1 >= voce_CONTA_NUMERI || codiceSorgente[BASE_funzione + Regolari_INDICE + 1] != '&') { errore("뒤에서 실행하는 작업은 지원하지 않습니다"); return -1; } dati_Kind = 2; Regolari_INDICE += 2; }
            else if (punto_di_codice == '|') { Regolari_INDICE++; dati_Kind = Regolari_INDICE < voce_CONTA_NUMERI && codiceSorgente[BASE_funzione + Regolari_INDICE] == '|' ? 3 : 4; if (dati_Kind == 3) Regolari_INDICE++; }
            else if (punto_di_codice == '>') { Regolari_INDICE++; dati_Kind = Regolari_INDICE < voce_CONTA_NUMERI && codiceSorgente[BASE_funzione + Regolari_INDICE] == '>' ? 6 : 5; if (dati_Kind == 6) Regolari_INDICE++; }
            else if (punto_di_codice == '<') { dati_Kind = 7; Regolari_INDICE++; }
            else {
                int offerta = 0;
                while (Regolari_INDICE < voce_CONTA_NUMERI) {
                    punto_di_codice = codiceSorgente[BASE_funzione + Regolari_INDICE];
                    if (punto_di_codice == '`' && offerta != 39 || punto_di_codice == '$' && offerta != 39 && Regolari_INDICE + 1 < voce_CONTA_NUMERI && codiceSorgente[BASE_funzione + Regolari_INDICE + 1] == '(') { errore("comando risultato 치환은 지원하지 않습니다"); return -1; }
                    if (punto_di_codice == '\\' && offerta != 39) { if (++Regolari_INDICE == voce_CONTA_NUMERI) { errore("riga_di_ingresso 끝의 역빗금 뒤에 문자가 필요합니다"); return -1; } Regolari_INDICE++; continue; }
                    if (punto_di_codice == offerta) { offerta = 0; Regolari_INDICE++; continue; }
                    if (offerta == 0 && (punto_di_codice == 39 || punto_di_codice == 34)) { offerta = punto_di_codice; Regolari_INDICE++; continue; }
                    if (offerta == 0 && (punto_di_codice == 32 || punto_di_codice == 9 || punto_di_codice == ';' || punto_di_codice == '&' || punto_di_codice == '|' || punto_di_codice == '<' || punto_di_codice == '>')) break;
                    Regolari_INDICE++;
                }
                if (offerta != 0) { errore("따옴표가 닫히지 않았습니다"); return -1; }
                if (Regolari_INDICE < voce_CONTA_NUMERI && (codiceSorgente[BASE_funzione + Regolari_INDICE] == '>' || codiceSorgente[BASE_funzione + Regolari_INDICE] == '<')) {
                    boolean valoreNumerico = Regolari_INDICE > START_funzione;
                    for (int Loop_INDICE = START_funzione; Loop_INDICE < Regolari_INDICE; Loop_INDICE++) if (codiceSorgente[BASE_funzione + Loop_INDICE] < '0' || codiceSorgente[BASE_funzione + Loop_INDICE] > '9') valoreNumerico = false;
                    if (valoreNumerico) { errore("번호를 지정한 file descrittore_voce I_O 전환은 지원하지 않습니다"); return -1; }
                }
            }
            Kind_VALORE[carattere_speciale + totale_CONTA_NUMERI] = dati_Kind; avvia[carattere_speciale + totale_CONTA_NUMERI] = START_funzione; estremoFinale[carattere_speciale + totale_CONTA_NUMERI] = Regolari_INDICE; totale_CONTA_NUMERI++;
        }
        boolean elementoLessicale = false;
        for (int Loop_INDICE = 0; Loop_INDICE < totale_CONTA_NUMERI; Loop_INDICE++) {
            int datiTemporanei = Kind_VALORE[carattere_speciale + Loop_INDICE];
            if (datiTemporanei == 0) elementoLessicale = true;
            else if (datiTemporanei >= 5) { if (++Loop_INDICE == totale_CONTA_NUMERI || Kind_VALORE[carattere_speciale + Loop_INDICE] != 0) { errore("I_O 전환에 file 이름이 필요합니다"); return -1; } }
            else { if (!elementoLessicale || Loop_INDICE == totale_CONTA_NUMERI - 1 && datiTemporanei != 1) { errore("명령이 빠졌습니다"); return -1; } elementoLessicale = false; }
        }
        if (totale_CONTA_NUMERI > 0 && !elementoLessicale && Kind_VALORE[carattere_speciale + totale_CONTA_NUMERI - 1] != 1) { errore("명령이 빠졌습니다"); return -1; }
        return totale_CONTA_NUMERI;
    }
    static boolean intervallo_SMS(int[] dati_array, int locale_START, int voce_CONTA_NUMERI, String carattere_funzione) {
        if (voce_CONTA_NUMERI != carattere_funzione.length()) return false; for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) if (dati_array[locale_START + Loop_INDICE] != carattere_funzione.charAt(Loop_INDICE)) return false; return true;
    }
    static void inserisciValore(int byte_dati) {
        if (giàScritto >= InterpreteComandi.token_VALORE.length) { if (!estensione_errore) errore("변수를 펼친 명령이 너무 깁니다"); estensione_errore = true; return; }
        InterpreteComandi.token_VALORE[giàScritto++] = byte_dati;
    }
    static void variabile_VALORE(int[] dati_array, int START_funzione, int voce_CONTA_NUMERI) {
        if (intervallo_SMS(dati_array, START_funzione, voce_CONTA_NUMERI, "PWD")) { inserisciValore('/'); for (int Loop_INDICE = 0; Loop_INDICE < FileMemoria.Regolari_durata; Loop_INDICE++) inserisciValore(FileMemoria.Regolari_articolo[Loop_INDICE]); return; }
        if (intervallo_SMS(dati_array, START_funzione, voce_CONTA_NUMERI, "HOME")) { inserisciValore('/'); return; }
        if (intervallo_SMS(dati_array, START_funzione, voce_CONTA_NUMERI, "?")) {
            int dati_VALORE = Stato_VALORE, cifra = 100; boolean giàAvviato = false;
            while (cifra > 0) { int finale_VALORE = dati_VALORE / cifra; if (finale_VALORE != 0 || giàAvviato || cifra == 1) { inserisciValore('0' + finale_VALORE); giàAvviato = true; } dati_VALORE %= cifra; cifra /= 10; } return;
        }
        for (int Loop_INDICE = 0; Loop_INDICE < 16; Loop_INDICE++) if (lunghezzaDelNome[Loop_INDICE] == voce_CONTA_NUMERI) {
            boolean match = true; for (int inner_funzione = 0; inner_funzione < voce_CONTA_NUMERI; inner_funzione++) if (variabile_nome[Loop_INDICE * 32 + inner_funzione] != dati_array[START_funzione + inner_funzione]) match = false;
            if (match) { for (int inner_funzione = 0; inner_funzione < VALORE_durata[Loop_INDICE]; inner_funzione++) inserisciValore(variabile_dati[Loop_INDICE * 256 + inner_funzione]); return; }
        }
    }
    static boolean Word_VALORE(int indiceDellElementoLessicale, int profonditàAttuale) {
        int posizioneDiLettura = avvia[profonditàAttuale * 128 + indiceDellElementoLessicale], chiudere_funzione = estremoFinale[profonditàAttuale * 128 + indiceDellElementoLessicale], BASE_funzione = profonditàAttuale * 4096, offerta = 0;
        if (posizioneDiLettura < chiudere_funzione && codiceSorgente[BASE_funzione + posizioneDiLettura] == '~' && (posizioneDiLettura + 1 == chiudere_funzione || codiceSorgente[BASE_funzione + posizioneDiLettura + 1] == '/')) { inserisciValore('/'); posizioneDiLettura++; }
        while (posizioneDiLettura < chiudere_funzione) {
            int punto_di_codice = codiceSorgente[BASE_funzione + posizioneDiLettura++];
            if (punto_di_codice == offerta) { offerta = 0; continue; }
            if (offerta == 0 && (punto_di_codice == 39 || punto_di_codice == 34)) { offerta = punto_di_codice; continue; }
            if (punto_di_codice == '\\' && offerta != 39) { int Avanti_funzione = codiceSorgente[BASE_funzione + posizioneDiLettura++]; if (offerta == 34 && Avanti_funzione != '$' && Avanti_funzione != '"' && Avanti_funzione != '\\') inserisciValore('\\'); inserisciValore(Avanti_funzione); continue; }
            if (punto_di_codice == '$' && offerta != 39 && posizioneDiLettura < chiudere_funzione) {
                boolean posizioneDellaGraffa = codiceSorgente[BASE_funzione + posizioneDiLettura] == '{'; if (posizioneDellaGraffa) posizioneDiLettura++;
                int cominciaOperazione = posizioneDiLettura;
                if (posizioneDiLettura < chiudere_funzione && codiceSorgente[BASE_funzione + posizioneDiLettura] == '?') posizioneDiLettura++;
                else while (posizioneDiLettura < chiudere_funzione && suffissoDelNome(codiceSorgente[BASE_funzione + posizioneDiLettura])) posizioneDiLettura++;
                if (posizioneDellaGraffa && (posizioneDiLettura == chiudere_funzione || codiceSorgente[BASE_funzione + posizioneDiLettura] != '}')) { errore("변수의 중괄호가 닫히지 않았습니다"); return false; }
                if (posizioneDiLettura == cominciaOperazione && !posizioneDellaGraffa) { inserisciValore('$'); continue; }
                variabile_VALORE(codiceSorgente, BASE_funzione + cominciaOperazione, posizioneDiLettura - cominciaOperazione); if (posizioneDellaGraffa) posizioneDiLettura++; continue;
            }
            inserisciValore(punto_di_codice);
        }
        return !estensione_errore;
    }
    static int ambiente_Impostazioni(int argomento_INDICE, boolean rimuovere) {
        int locale_START = InterpreteComandi.puntoIniziale[argomento_INDICE], chiudere_funzione = locale_START + InterpreteComandi.durata_VALORE[argomento_INDICE], posizioneDelSegnoDiUguaglianza = locale_START;
        while (posizioneDelSegnoDiUguaglianza < chiudere_funzione && InterpreteComandi.token_VALORE[posizioneDelSegnoDiUguaglianza] != '=') posizioneDelSegnoDiUguaglianza++;
        int voce_CONTA_NUMERI = posizioneDelSegnoDiUguaglianza - locale_START;
        if (voce_CONTA_NUMERI < 1 || voce_CONTA_NUMERI > 31 || !nome_carattere(InterpreteComandi.token_VALORE[locale_START]) || !rimuovere && posizioneDelSegnoDiUguaglianza == chiudere_funzione || chiudere_funzione - posizioneDelSegnoDiUguaglianza - 1 > 255) return 2;
        for (int Loop_INDICE = locale_START; Loop_INDICE < posizioneDelSegnoDiUguaglianza; Loop_INDICE++) if (!suffissoDelNome(InterpreteComandi.token_VALORE[Loop_INDICE])) return 2;
        if (intervallo_SMS(InterpreteComandi.token_VALORE, locale_START, voce_CONTA_NUMERI, "PWD") || intervallo_SMS(InterpreteComandi.token_VALORE, locale_START, voce_CONTA_NUMERI, "HOME")) return 2;
        int ricercaRiuscita = -1, reparto_IT_vuota_Stato = -1;
        for (int Loop_INDICE = 0; Loop_INDICE < 16; Loop_INDICE++) {
            if (lunghezzaDelNome[Loop_INDICE] == 0) reparto_IT_vuota_Stato = Loop_INDICE;
            if (lunghezzaDelNome[Loop_INDICE] != voce_CONTA_NUMERI) continue;
            boolean match = true; for (int inner_funzione = 0; inner_funzione < voce_CONTA_NUMERI; inner_funzione++) if (variabile_nome[Loop_INDICE * 32 + inner_funzione] != InterpreteComandi.token_VALORE[locale_START + inner_funzione]) match = false;
            if (match) ricercaRiuscita = Loop_INDICE;
        }
        if (rimuovere) { if (ricercaRiuscita >= 0) lunghezzaDelNome[ricercaRiuscita] = 0; return 0; }
        if (ricercaRiuscita < 0) ricercaRiuscita = reparto_IT_vuota_Stato; if (ricercaRiuscita < 0) return 1;
        lunghezzaDelNome[ricercaRiuscita] = voce_CONTA_NUMERI; VALORE_durata[ricercaRiuscita] = chiudere_funzione - posizioneDelSegnoDiUguaglianza - 1;
        for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) variabile_nome[ricercaRiuscita * 32 + Loop_INDICE] = InterpreteComandi.token_VALORE[locale_START + Loop_INDICE];
        for (int Loop_INDICE = posizioneDelSegnoDiUguaglianza + 1; Loop_INDICE < chiudere_funzione; Loop_INDICE++) variabile_dati[ricercaRiuscita * 256 + Loop_INDICE - posizioneDelSegnoDiUguaglianza - 1] = InterpreteComandi.token_VALORE[Loop_INDICE];
        return 0;
    }
    static void mostrare_ambiente() {
        IngressoUscitaTerminale.Scrittura("HOME=/\nPWD="); FileMemoria.Regolari_scrivere(); IngressoUscitaTerminale.Caratteri(10);
        for (int Loop_INDICE = 0; Loop_INDICE < 16; Loop_INDICE++) if (lunghezzaDelNome[Loop_INDICE] > 0) {
            for (int inner_funzione = 0; inner_funzione < lunghezzaDelNome[Loop_INDICE]; inner_funzione++) scheda.scrivere_seriale(variabile_nome[Loop_INDICE * 32 + inner_funzione]); IngressoUscitaTerminale.Caratteri('=');
            for (int inner_funzione = 0; inner_funzione < VALORE_durata[Loop_INDICE]; inner_funzione++) scheda.scrivere_seriale(variabile_dati[Loop_INDICE * 256 + inner_funzione]); IngressoUscitaTerminale.Caratteri(10);
        }
    }
    static void Esegui_comando(int[] dati_array, int scostamentoIniziale, int voce_CONTA_NUMERI, int profonditàAttuale) {
        if (profonditàAttuale >= 4 || voce_CONTA_NUMERI > 4096) { errore("comando 파일의 annidamento_VALORE 또는 riga_di_ingresso durata_VALORE 제한을 넘었습니다"); return; }
        for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) codiceSorgente[profonditàAttuale * 4096 + Loop_INDICE] = dati_array[scostamentoIniziale + Loop_INDICE];
        int totale_CONTA_NUMERI = Lettura(voce_CONTA_NUMERI, profonditàAttuale); if (totale_CONTA_NUMERI < 0) return;
        int posizioneDiLettura = 0, condizioneSoddisfatta = 1;
        while (posizioneDiLettura < totale_CONTA_NUMERI) {
            int gruppo_chiudere = posizioneDiLettura;
            while (gruppo_chiudere < totale_CONTA_NUMERI && (Kind_VALORE[profonditàAttuale * 128 + gruppo_chiudere] == 0 || Kind_VALORE[profonditàAttuale * 128 + gruppo_chiudere] >= 4)) gruppo_chiudere++;
            boolean Esegui_cc685ae5 = condizioneSoddisfatta == 1 || condizioneSoddisfatta == 2 && Stato_VALORE == 0 || condizioneSoddisfatta == 3 && Stato_VALORE != 0;
            if (Esegui_cc685ae5) {
                boolean Indietro_articolo_INDICE = false;
                while (posizioneDiLettura < gruppo_chiudere) {
                    int Avanti_funzione = posizioneDiLettura; while (Avanti_funzione < gruppo_chiudere && Kind_VALORE[profonditàAttuale * 128 + Avanti_funzione] != 4) Avanti_funzione++;
                    boolean CONNETTI_Stream = Avanti_funzione < gruppo_chiudere; int input_pagina = -1, output_pagina = -1, modalitàDiUscita = 0;
                    InterpreteComandi.token_CONTA_NUMERI = 0; giàScritto = 0; estensione_errore = false;
                    for (int Loop_INDICE = posizioneDiLettura; Loop_INDICE < Avanti_funzione; Loop_INDICE++) {
                        int dati_Kind = Kind_VALORE[profonditàAttuale * 128 + Loop_INDICE];
                        if (dati_Kind >= 5) { if (dati_Kind == 7) { if (input_pagina >= 0) { errore("input_VALORE 전환이 겹쳤습니다"); return; } input_pagina = ++Loop_INDICE; } else { if (output_pagina >= 0) { errore("uscitaTesto 전환이 겹쳤습니다"); return; } output_pagina = ++Loop_INDICE; modalitàDiUscita = dati_Kind; } continue; }
                        if (InterpreteComandi.token_CONTA_NUMERI == 32) { errore("인수가 너무 많습니다"); return; }
                        int argomento_INDICE = InterpreteComandi.token_CONTA_NUMERI++; InterpreteComandi.puntoIniziale[argomento_INDICE] = giàScritto;
                        if (!Word_VALORE(Loop_INDICE, profonditàAttuale)) return;
                        InterpreteComandi.durata_VALORE[argomento_INDICE] = giàScritto - InterpreteComandi.puntoIniziale[argomento_INDICE];
                    }
                    connessioneInCorso = Indietro_articolo_INDICE || CONNETTI_Stream || input_pagina >= 0 || output_pagina >= 0;
                    if (connessioneInCorso && (InterpreteComandi.testoDiUguaglianza(0, "vi") || InterpreteComandi.testoDiUguaglianza(0, "edit") || InterpreteComandi.testoDiUguaglianza(0, "load") || InterpreteComandi.testoDiUguaglianza(0, "gui") || InterpreteComandi.testoDiUguaglianza(0, "terminal") || InterpreteComandi.testoDiUguaglianza(0, "sh") || InterpreteComandi.testoDiUguaglianza(0, "source"))) { errore("interattivo 명령과 comando 파일은 I_O 전환이나 Stream_VALORE 연결에 쓸 numero 없습니다"); return; }
                    IngressoUscitaShell.avvia(Indietro_articolo_INDICE, CONNETTI_Stream);
                    for (int reindirizzamento = 0; reindirizzamento < 2; reindirizzamento++) {
                        int voce_funzione = reindirizzamento == 0 ? input_pagina : output_pagina; if (voce_funzione < 0) continue;
                        int START_funzione = giàScritto; if (!Word_VALORE(voce_funzione, profonditàAttuale)) { IngressoUscitaShell.estremoFinale(); return; }
                        int valoreElaborato = FileMemoria.percorso_START(giàScritto - START_funzione);
                        for (int inner_funzione = START_funzione; valoreElaborato >= 0 && inner_funzione < giàScritto; inner_funzione++) valoreElaborato = FileMemoria.percorso_byte(inner_funzione - START_funzione, InterpreteComandi.token_VALORE[inner_funzione]);
                        if (valoreElaborato >= 0) valoreElaborato = FileMemoria.Apri(reindirizzamento == 0 ? 0 : modalitàDiUscita == 6 ? 1089 : 577);
                        if (valoreElaborato < 0) { IngressoUscitaShell.estremoFinale(); InterpreteComandi.errore(valoreElaborato); Stato_VALORE = 1; return; }
                        if (reindirizzamento == 0) IngressoUscitaShell.file_di_input = valoreElaborato; else IngressoUscitaShell.file_di_output = valoreElaborato;
                    }
                    IngressoUscitaShell.Consenti_interattivo = profonditàAttuale == 0 && posizioneDiLettura == 0 && Avanti_funzione == totale_CONTA_NUMERI;
                    valoreDellaProfondità = profonditàAttuale; InterpreteComandi.risultato = 0; scheda.commutaIO(1);
                    InterpreteComandi.comando();
                    scheda.terminale(3);
                    int valoreRestituito = InterpreteComandi.risultato, Stream_errore = IngressoUscitaShell.errore_VALORE;
                    IngressoUscitaShell.estremoFinale(); connessioneInCorso = false;
                    Stato_VALORE = Stream_errore < 0 ? 1 : valoreRestituito;
                    if (Stream_errore < 0) { InterpreteComandi.errore(Stream_errore); return; }
                    if (script_chiudere || valoreRestituito == -1005) return;
                    Indietro_articolo_INDICE = true; posizioneDiLettura = Avanti_funzione + 1;
                }
            }
            if (gruppo_chiudere < totale_CONTA_NUMERI) condizioneSoddisfatta = Kind_VALORE[profonditàAttuale * 128 + gruppo_chiudere];
            posizioneDiLettura = gruppo_chiudere + 1;
        }
    }
    static void Esegui_File() {
        if (InterpreteComandi.token_CONTA_NUMERI != 2 || valoreDellaProfondità >= 3) { InterpreteComandi.risultato = 2; IngressoUscitaTerminale.Scrittura("사용법: sh file (annidamento_VALORE valoreDellaProfondità <= 3)\n"); return; }
        int profonditàAttuale = valoreDellaProfondità + 1, valoreElaborato = InterpreteComandi.percorso(1); if (valoreElaborato >= 0) valoreElaborato = FileMemoria.Apri(0);
        if (valoreElaborato < 0) { InterpreteComandi.errore(valoreElaborato); return; }
        int voce_CONTA_NUMERI = 0, byte_dati;
        while ((byte_dati = FileMemoria.Lettura(valoreElaborato)) != 256 && byte_dati >= 0 && voce_CONTA_NUMERI < 16384) script_VALORE[profonditàAttuale * 16384 + voce_CONTA_NUMERI++] = byte_dati;
        FileMemoria.Chiudi(valoreElaborato); scheda.commutaIO(0);
        for (int posizioneDiLettura = 0; posizioneDiLettura < voce_CONTA_NUMERI && !script_chiudere;) {
            int chiudere_funzione = posizioneDiLettura; while (chiudere_funzione < voce_CONTA_NUMERI && script_VALORE[profonditàAttuale * 16384 + chiudere_funzione] != 10) chiudere_funzione++;
            int valido_durata = chiudere_funzione - posizioneDiLettura; if (valido_durata > 0 && script_VALORE[profonditàAttuale * 16384 + chiudere_funzione - 1] == 13) valido_durata--;
            Esegui_comando(script_VALORE, profonditàAttuale * 16384 + posizioneDiLettura, valido_durata, profonditàAttuale); posizioneDiLettura = chiudere_funzione + 1;
        }
        InterpreteComandi.risultato = Stato_VALORE; script_chiudere = false; valoreDellaProfondità = profonditàAttuale - 1;
    }
}
