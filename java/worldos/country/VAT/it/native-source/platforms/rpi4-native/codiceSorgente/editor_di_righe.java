// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** UTF-8 byte_VALORE 경계를 지키는 삽입/삭제, 방향키, comando LOG_riga, Tab Completate_VALORE. */
public final class editor_di_righe {
    static boolean riga_di_comando;
    static int[] LOG_riga = new int[16 * 1024], LOG_durata = new int[16], Store_VALORE = new int[4096], candidato = new int[64];
    static int LOG_CONTA_NUMERI, LOG_riga_chiudere, Cerca_VALORE, lunghezzaSalvata, Dimensione, cursore_VALORE, candidato_CONTA_NUMERI, candidato_durata, START_finestra;
    static boolean mostraPosizioneOrizzontale;
    static String elencoDeiComandi = "help info pwd cd ls mkdir rmdir touch cp mv rm cat edit load hex echo clear wc grep head tail tee env export unset history sh source true false exit terminal gui vi javac java python pip jaot cc tcc ftpd sshd vncd SSH remoto_display run samples example tasks selftest ipconfig ip ifconfig ping route netstat ss ps top free df uptime poweroff";
    static int[] comando_candidato = new int[128];
    static void Aggiungi_comando_candidato(String voce_elenco, int START_funzione, int chiudere_funzione, int input_durata) {
        int byte_CONTA_NUMERI=0;
        for(int funzione_INDICE=START_funzione;funzione_INDICE<chiudere_funzione;funzione_INDICE++) {
            int punto_di_codice=voce_elenco.charAt(funzione_INDICE);
            if(punto_di_codice>=0xd800 && punto_di_codice<=0xdbff && funzione_INDICE+1<chiudere_funzione)punto_di_codice=0x10000+((punto_di_codice-0xd800)<<10)+voce_elenco.charAt(++funzione_INDICE)-0xdc00;
            int numero=punto_di_codice<128?1:punto_di_codice<2048?2:punto_di_codice<65536?3:4;
            if(byte_CONTA_NUMERI+numero>62)return;
            for(int SEQUENZA_VALORE=numero-1;SEQUENZA_VALORE>=0;SEQUENZA_VALORE--)comando_candidato[byte_CONTA_NUMERI++]=numero==1?punto_di_codice:SEQUENZA_VALORE==numero-1?(numero==2?0xc0:numero==3?0xe0:0xf0)|(punto_di_codice>>(6*SEQUENZA_VALORE)):0x80|((punto_di_codice>>(6*SEQUENZA_VALORE))&63);
        }
        if(byte_CONTA_NUMERI<input_durata)return;
        for(int funzione_INDICE=0;funzione_INDICE<input_durata;funzione_INDICE++)if(comando_candidato[funzione_INDICE]!=InterpreteComandi.riga_di_ingresso[funzione_INDICE])return;
        candidato_CONTA_NUMERI++;candidato_durata=byte_CONTA_NUMERI+1;
        for(int funzione_INDICE=0;funzione_INDICE<byte_CONTA_NUMERI;funzione_INDICE++)candidato[funzione_INDICE]=comando_candidato[funzione_INDICE];candidato[byte_CONTA_NUMERI]=' ';
    }
    static int frontale_VALORE(int posizioneDiLettura) { if (posizioneDiLettura > 0) { posizioneDiLettura--; while (posizioneDiLettura > 0 && (InterpreteComandi.riga_di_ingresso[posizioneDiLettura] & 192) == 128) posizioneDiLettura--; } return posizioneDiLettura; }
    static int BACK_VALORE(int posizioneDiLettura) { if (posizioneDiLettura < Dimensione) { posizioneDiLettura++; while (posizioneDiLettura < Dimensione && (InterpreteComandi.riga_di_ingresso[posizioneDiLettura] & 192) == 128) posizioneDiLettura++; } return posizioneDiLettura; }
    static int estensioneInLarghezza(int START_funzione, int meta_VALORE_INDICE) {
        int numeroDiCelle = 0;
        for (int Loop_INDICE = START_funzione; Loop_INDICE < meta_VALORE_INDICE; Loop_INDICE++) { int byte_dati = InterpreteComandi.riga_di_ingresso[Loop_INDICE]; if ((byte_dati & 192) == 128) continue; numeroDiCelle += byte_dati >= 196 ? 2 : 1; }
        return numeroDiCelle;
    }
    static void retry_VALORE() {
        IngressoUscitaTerminale.Scrittura("\r\u001b[2K");
        IngressoUscitaTerminale.Scrittura(riga_di_comando ? "jkoros-native> " : "edit> ");
        righeVisibili();
    }
    // 한 물리 riga_di_ingresso 안에서 좌우로 이동한다. 긴 명령의 재표시가 latoSuperiore 출력을 지우지 않는다.
    static int larghezzaVisibile() { int COLONNE = scheda.terminale(13) & 65535; return COLONNE - (riga_di_comando ? 18 : 9); }
    static void righeVisibili() {
        if (cursore_VALORE < START_finestra) START_finestra = cursore_VALORE;
        while (estensioneInLarghezza(START_finestra, cursore_VALORE) > larghezzaVisibile()) START_finestra = BACK_VALORE(START_finestra);
        int chiudere_funzione = START_finestra;
        while (chiudere_funzione < Dimensione && estensioneInLarghezza(START_finestra, BACK_VALORE(chiudere_funzione)) <= larghezzaVisibile()) chiudere_funzione = BACK_VALORE(chiudere_funzione);
        IngressoUscitaTerminale.Scrittura("\r\u001b["); IngressoUscitaTerminale.numero(riga_di_comando ? 16 : 7); IngressoUscitaTerminale.Scrittura("G\u001b[K");
        if (START_finestra > 0) IngressoUscitaTerminale.Caratteri('<');
        for (int Loop_INDICE = START_finestra; Loop_INDICE < chiudere_funzione; Loop_INDICE++) scheda.scrivere_seriale(InterpreteComandi.riga_di_ingresso[Loop_INDICE]);
        IngressoUscitaTerminale.Caratteri(chiudere_funzione < Dimensione ? '>' : ' ');
        IngressoUscitaTerminale.Scrittura("\u001b["); IngressoUscitaTerminale.numero(estensioneInLarghezza(cursore_VALORE, chiudere_funzione) + 1); IngressoUscitaTerminale.Caratteri('D');
        mostraPosizioneOrizzontale = START_finestra > 0 || chiudere_funzione < Dimensione || estensioneInLarghezza(0, Dimensione) > larghezzaVisibile();
    }
    static void Aggiunta_LOG() {
        if (!riga_di_comando || Dimensione == 0 || Dimensione > 1024) return;
        if (LOG_CONTA_NUMERI > 0) {
            int ultimaPosizione = (LOG_riga_chiudere + 15) % 16; boolean èLoStesso = LOG_durata[ultimaPosizione] == Dimensione;
            for (int Loop_INDICE = 0; èLoStesso && Loop_INDICE < Dimensione; Loop_INDICE++) if (LOG_riga[ultimaPosizione * 1024 + Loop_INDICE] != InterpreteComandi.riga_di_ingresso[Loop_INDICE]) èLoStesso = false;
            if (èLoStesso) return;
        }
        LOG_durata[LOG_riga_chiudere] = Dimensione; for (int Loop_INDICE = 0; Loop_INDICE < Dimensione; Loop_INDICE++) LOG_riga[LOG_riga_chiudere * 1024 + Loop_INDICE] = InterpreteComandi.riga_di_ingresso[Loop_INDICE];
        LOG_riga_chiudere = (LOG_riga_chiudere + 1) % 16; if (LOG_CONTA_NUMERI < 16) LOG_CONTA_NUMERI++;
    }
    static void registraSpostamento(int DELTA_VALORE) {
        if (!riga_di_comando) return;
        if (Cerca_VALORE == 0 && DELTA_VALORE > 0) { lunghezzaSalvata = Dimensione; for (int Loop_INDICE = 0; Loop_INDICE < Dimensione; Loop_INDICE++) Store_VALORE[Loop_INDICE] = InterpreteComandi.riga_di_ingresso[Loop_INDICE]; }
        int Avanti_funzione = Cerca_VALORE + DELTA_VALORE; if (Avanti_funzione < 0 || Avanti_funzione > LOG_CONTA_NUMERI) return; Cerca_VALORE = Avanti_funzione;
        if (Cerca_VALORE == 0) { Dimensione = lunghezzaSalvata; for (int Loop_INDICE = 0; Loop_INDICE < Dimensione; Loop_INDICE++) InterpreteComandi.riga_di_ingresso[Loop_INDICE] = Store_VALORE[Loop_INDICE]; }
        else { int posizioneConservata = (LOG_riga_chiudere + 16 - Cerca_VALORE) % 16; Dimensione = LOG_durata[posizioneConservata]; for (int Loop_INDICE = 0; Loop_INDICE < Dimensione; Loop_INDICE++) InterpreteComandi.riga_di_ingresso[Loop_INDICE] = LOG_riga[posizioneConservata * 1024 + Loop_INDICE]; }
        cursore_VALORE = Dimensione; retry_VALORE();
    }
    static void mostrare_LOG() {
        for (int voce_CONTA_NUMERI = 0; voce_CONTA_NUMERI < LOG_CONTA_NUMERI; voce_CONTA_NUMERI++) {
            int posizioneConservata = (LOG_riga_chiudere + 16 - LOG_CONTA_NUMERI + voce_CONTA_NUMERI) % 16; IngressoUscitaTerminale.numero(voce_CONTA_NUMERI + 1); IngressoUscitaTerminale.Scrittura("  ");
            for (int Loop_INDICE = 0; Loop_INDICE < LOG_durata[posizioneConservata]; Loop_INDICE++) scheda.scrivere_seriale(LOG_riga[posizioneConservata * 1024 + Loop_INDICE]); IngressoUscitaTerminale.Caratteri(10);
        }
    }
    static void Aggiungi_candidato(int[] dati_array, int START_funzione, int voce_CONTA_NUMERI, int prefisso, int totale_CONTA_NUMERI, boolean elenco_numero) {
        if (voce_CONTA_NUMERI < totale_CONTA_NUMERI || voce_CONTA_NUMERI > 62) return;
        for (int Loop_INDICE = 0; Loop_INDICE < totale_CONTA_NUMERI; Loop_INDICE++) if (dati_array[START_funzione + Loop_INDICE] != InterpreteComandi.riga_di_ingresso[prefisso + Loop_INDICE]) return;
        candidato_CONTA_NUMERI++; candidato_durata = voce_CONTA_NUMERI + 1;
        for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) candidato[Loop_INDICE] = dati_array[START_funzione + Loop_INDICE]; candidato[voce_CONTA_NUMERI] = elenco_numero ? '/' : ' ';
    }
    static void Completate_VALORE() {
        if (!riga_di_comando || cursore_VALORE != Dimensione) return;
        int puntoIniziale = Dimensione; while (puntoIniziale > 0 && InterpreteComandi.riga_di_ingresso[puntoIniziale - 1] != ' ') puntoIniziale--;
        for (int Loop_INDICE = puntoIniziale; Loop_INDICE < Dimensione; Loop_INDICE++) if (InterpreteComandi.riga_di_ingresso[Loop_INDICE] == '/' || InterpreteComandi.riga_di_ingresso[Loop_INDICE] == '"' || InterpreteComandi.riga_di_ingresso[Loop_INDICE] == 39 || InterpreteComandi.riga_di_ingresso[Loop_INDICE] == '\\') return;
        candidato_CONTA_NUMERI = 0; int voce_CONTA_NUMERI = Dimensione - puntoIniziale;
        if (puntoIniziale == 0) {
            for(int indice_di_elenco=0;indice_di_elenco<2;indice_di_elenco++) {
                String voce_elenco=indice_di_elenco==0?elencoDeiComandi:ComandiDiAmministrazione.Completate_Word();
                int posizioneDiLettura=0;
                while(posizioneDiLettura<voce_elenco.length()) {
                    int chiudere_funzione=posizioneDiLettura;while(chiudere_funzione<voce_elenco.length() && voce_elenco.charAt(chiudere_funzione)!=' ')chiudere_funzione++;
                    Aggiungi_comando_candidato(voce_elenco,posizioneDiLettura,chiudere_funzione,voce_CONTA_NUMERI);posizioneDiLettura=chiudere_funzione+1;
                }
            }
        } else {
            FileMemoria.percorso_START(1); FileMemoria.percorso_byte(0, '.'); FileMemoria.normalizzare_VALORE();
            for (int Loop_INDICE = 0; Loop_INDICE < FileMemoria.File_CONTA_NUMERI; Loop_INDICE++) {
                int START_funzione = FileMemoria.voce_START(FileMemoria.Nome, Loop_INDICE * 64, FileMemoria.lunghezzaDelNome[Loop_INDICE]);
                if (START_funzione >= 0) Aggiungi_candidato(FileMemoria.Nome, Loop_INDICE * 64 + START_funzione, FileMemoria.lunghezzaDelNome[Loop_INDICE] - START_funzione, puntoIniziale, voce_CONTA_NUMERI, false);
            }
            for (int Loop_INDICE = 0; Loop_INDICE < 16; Loop_INDICE++) {
                int START_funzione = FileMemoria.voce_START(FileMemoria.elenco_nome, Loop_INDICE * 64, FileMemoria.elenco_durata[Loop_INDICE]);
                if (START_funzione >= 0) Aggiungi_candidato(FileMemoria.elenco_nome, Loop_INDICE * 64 + START_funzione, FileMemoria.elenco_durata[Loop_INDICE] - START_funzione, puntoIniziale, voce_CONTA_NUMERI, true);
            }
        }
        if (candidato_CONTA_NUMERI != 1) { scheda.scrivere_seriale(7); return; }
        for (int Loop_INDICE = voce_CONTA_NUMERI; Loop_INDICE < candidato_durata && Dimensione < InterpreteComandi.riga_di_ingresso.length - 1; Loop_INDICE++) {
            if (candidato[Loop_INDICE] == ' ' && Loop_INDICE != candidato_durata - 1) InterpreteComandi.riga_di_ingresso[Dimensione++] = '\\';
            InterpreteComandi.riga_di_ingresso[Dimensione++] = candidato[Loop_INDICE];
        }
        cursore_VALORE = Dimensione; retry_VALORE();
    }
    static int leggiEscape() {
        int puntoIniziale = scheda.millisecondo();
        while (scheda.millisecondo() - puntoIniziale < 80) { int byte_dati = scheda.leggiDallaPortaSeriale(); if (byte_dati >= 0) return byte_dati; scheda.REND_CPU(); }
        return -1;
    }
    static void valoreDiEscape() {
        int posizioneDelPrimoElemento = leggiEscape(); if (posizioneDelPrimoElemento != '[' && posizioneDelPrimoElemento != 'O') return;
        int voce_CONTA_NUMERI = 0, chiudere_funzione = -1;
        for (int Loop_INDICE = 0; Loop_INDICE < 12; Loop_INDICE++) { int byte_dati = leggiEscape(); if (byte_dati < 0) return; if (byte_dati >= '0' && byte_dati <= '9') voce_CONTA_NUMERI = voce_CONTA_NUMERI * 10 + byte_dati - '0'; else { chiudere_funzione = byte_dati; break; } }
        if (chiudere_funzione == 'A') registraSpostamento(1);
        else if (chiudere_funzione == 'B') registraSpostamento(-1);
        else if (chiudere_funzione == 'C') { cursore_VALORE = BACK_VALORE(cursore_VALORE); retry_VALORE(); }
        else if (chiudere_funzione == 'D') { cursore_VALORE = frontale_VALORE(cursore_VALORE); retry_VALORE(); }
        else if (chiudere_funzione == 'H' || chiudere_funzione == '~' && (voce_CONTA_NUMERI == 1 || voce_CONTA_NUMERI == 7)) { cursore_VALORE = 0; retry_VALORE(); }
        else if (chiudere_funzione == 'F' || chiudere_funzione == '~' && (voce_CONTA_NUMERI == 4 || voce_CONTA_NUMERI == 8)) { cursore_VALORE = Dimensione; retry_VALORE(); }
        else if (chiudere_funzione == '~' && voce_CONTA_NUMERI == 3 && cursore_VALORE < Dimensione) {
            int Avanti_funzione = BACK_VALORE(cursore_VALORE); for (int Loop_INDICE = Avanti_funzione; Loop_INDICE < Dimensione; Loop_INDICE++) InterpreteComandi.riga_di_ingresso[Loop_INDICE - Avanti_funzione + cursore_VALORE] = InterpreteComandi.riga_di_ingresso[Loop_INDICE]; Dimensione -= Avanti_funzione - cursore_VALORE; retry_VALORE();
        }
        else if (chiudere_funzione == '~' && (voce_CONTA_NUMERI == 5 || voce_CONTA_NUMERI == 6)) scheda.terminale(voce_CONTA_NUMERI == 5 ? 5 : 6);
        else if (chiudere_funzione == '~' && voce_CONTA_NUMERI == 24 && riga_di_comando) { InterpreteComandi.terminale(true); }
    }
    static int Lettura() {
        if (!finestra_sessione.leggiContinuazione) { Dimensione = cursore_VALORE = Cerca_VALORE = START_finestra = 0; mostraPosizioneOrizzontale = false; }
        else { finestra_sessione.leggiContinuazione = false; retry_VALORE(); } boolean overflow = false;
        while (true) {
            int byte_dati = scheda.leggiDallaPortaSeriale(); if (byte_dati == -4096) return -3;
            if (scheda.terminale(14) != 0) retry_VALORE(); if (byte_dati < 0) { scheda.REND_CPU(); continue; }
            if (byte_dati == 10 && InterpreteComandi.Indietro_riga) { InterpreteComandi.Indietro_riga = false; continue; } InterpreteComandi.Indietro_riga = byte_dati == 13;
            if (byte_dati == 27) { valoreDiEscape(); continue; }
            if (byte_dati == 3) { IngressoUscitaTerminale.Scrittura("^C\n"); return -1; }
            if (byte_dati == 4 && Dimensione == 0 && riga_di_comando) { if (scheda.terminale(2) != 0) InterpreteComandi.terminale(true); return -1; }
            if (byte_dati == 13 || byte_dati == 10) { IngressoUscitaTerminale.Caratteri(10); if (!overflow) Aggiunta_LOG(); return overflow ? -2 : Dimensione; }
            if (byte_dati == 9 && riga_di_comando) { Completate_VALORE(); continue; }
            if (byte_dati == 1 || byte_dati == 5) { cursore_VALORE = byte_dati == 1 ? 0 : Dimensione; retry_VALORE(); continue; }
            if (byte_dati == 8 || byte_dati == 127 || byte_dati == 21) {
                if (byte_dati == 21) { for (int Loop_INDICE = cursore_VALORE; Loop_INDICE < Dimensione; Loop_INDICE++) InterpreteComandi.riga_di_ingresso[Loop_INDICE - cursore_VALORE] = InterpreteComandi.riga_di_ingresso[Loop_INDICE]; Dimensione -= cursore_VALORE; cursore_VALORE = 0; }
                else if (cursore_VALORE > 0) { int primaDellaModifica = frontale_VALORE(cursore_VALORE); for (int Loop_INDICE = cursore_VALORE; Loop_INDICE < Dimensione; Loop_INDICE++) InterpreteComandi.riga_di_ingresso[Loop_INDICE - cursore_VALORE + primaDellaModifica] = InterpreteComandi.riga_di_ingresso[Loop_INDICE]; Dimensione -= cursore_VALORE - primaDellaModifica; cursore_VALORE = primaDellaModifica; }
                retry_VALORE(); continue;
            }
            if (byte_dati == 11) { Dimensione = cursore_VALORE; retry_VALORE(); continue; }
            if (byte_dati < 32 && byte_dati != 9) continue;
            if (Dimensione == InterpreteComandi.riga_di_ingresso.length) { overflow = true; continue; }
            for (int Loop_INDICE = Dimensione; Loop_INDICE > cursore_VALORE; Loop_INDICE--) InterpreteComandi.riga_di_ingresso[Loop_INDICE] = InterpreteComandi.riga_di_ingresso[Loop_INDICE - 1];
            InterpreteComandi.riga_di_ingresso[cursore_VALORE++] = byte_dati; Dimensione++;
            if (cursore_VALORE == Dimensione && !mostraPosizioneOrizzontale && estensioneInLarghezza(0, Dimensione) <= larghezzaVisibile()) scheda.scrivere_seriale(byte_dati);
            else if (cursore_VALORE == Dimensione) righeVisibili(); else retry_VALORE();
        }
    }
}
