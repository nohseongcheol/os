// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 같은 RAM VFS와 표준 입출력을 쓰는 Shell 내장 strumenti. */
public final class Shell_Strumenti {
    static int[] dati = new int[16384];
    static int file_di_input = -1;
    static int aperto_File(int argomento_INDICE, int Processi_MODA) {
        int valoreElaborato = InterpreteComandi.percorso(argomento_INDICE); return valoreElaborato < 0 ? valoreElaborato : FileMemoria.Apri(Processi_MODA);
    }
    static boolean Prepara_input(int argomento_INDICE) {
        file_di_input = -1;
        if (argomento_INDICE < InterpreteComandi.token_CONTA_NUMERI) {
            file_di_input = aperto_File(argomento_INDICE, 0);
            if (file_di_input < 0) { InterpreteComandi.errore(file_di_input); return false; }
        }
        return true;
    }
    static int Lettura() {
        if (file_di_input >= 3) return FileMemoria.Lettura(file_di_input);
        while (true) {
            int byte_dati = scheda.leggiDallaPortaSeriale(); if (byte_dati == -2 || byte_dati == 4) return 256;
            if (byte_dati == 3) { InterpreteComandi.risultato = 130; return 256; }
            if (byte_dati >= 0) return byte_dati; scheda.REND_CPU();
        }
    }
    static void Chiudi() { if (file_di_input >= 3) FileMemoria.Chiudi(file_di_input); file_di_input = -1; }
    static void Vista_VALORE() {
        int ultimaPosizione = InterpreteComandi.token_CONTA_NUMERI == 1 ? 2 : InterpreteComandi.token_CONTA_NUMERI;
        for (int argomento_INDICE = 1; argomento_INDICE < ultimaPosizione; argomento_INDICE++) {
            if (!Prepara_input(argomento_INDICE)) continue;
            int byte_dati; while ((byte_dati = Lettura()) != 256 && byte_dati >= 0) scheda.scrivere_seriale(byte_dati);
            if (byte_dati < 0) InterpreteComandi.errore(byte_dati); Chiudi();
        }
    }
    static void File_caso(String Action_numero) {
        if (InterpreteComandi.token_CONTA_NUMERI != 2) { InterpreteComandi.risultato = 2; IngressoUscitaTerminale.Scrittura("사용법: mkdir/rmdir/touch file\n"); return; }
        int valoreElaborato = InterpreteComandi.percorso(1);
        if (valoreElaborato >= 0) {
            if (Action_numero.charAt(0) == 'm') valoreElaborato = FileMemoria.Crea_elenco();
            else if (Action_numero.charAt(0) == 'r') valoreElaborato = FileMemoria.rimuovere_elenco();
            else { valoreElaborato = FileMemoria.Apri(65); if (valoreElaborato >= 3) valoreElaborato = FileMemoria.Chiudi(valoreElaborato); }
        }
        if (valoreElaborato < 0) InterpreteComandi.errore(valoreElaborato);
    }
    static void copiare_VALORE(boolean movimentoRilevato) {
        if (InterpreteComandi.token_CONTA_NUMERI != 3) { InterpreteComandi.risultato = 2; IngressoUscitaTerminale.Scrittura("사용법: cp/mv originale meta_endpoint (file)\n"); return; }
        int valoreElaborato = InterpreteComandi.percorso(1); if (valoreElaborato >= 0) valoreElaborato = FileMemoria.normalizzare_VALORE();
        if (valoreElaborato < 0) { InterpreteComandi.errore(valoreElaborato); return; }
        int numeroDiOrigine = FileMemoria.TROVA_voce(); if (numeroDiOrigine < 0) { InterpreteComandi.errore(-2); return; }
        int voce_CONTA_NUMERI = FileMemoria.durata_VALORE[numeroDiOrigine]; for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) dati[Loop_INDICE] = FileMemoria.leggiDati(numeroDiOrigine, Loop_INDICE);
        valoreElaborato = InterpreteComandi.percorso(2); if (valoreElaborato >= 0) valoreElaborato = FileMemoria.normalizzare_VALORE();
        if (valoreElaborato < 0) { InterpreteComandi.errore(valoreElaborato); return; }
        if (FileMemoria.TROVA_voce() == numeroDiOrigine) { if (!movimentoRilevato) InterpreteComandi.errore(-22); return; }
        if (movimentoRilevato) { valoreElaborato = FileMemoria.Rinomina_voce(numeroDiOrigine); if (valoreElaborato < 0) InterpreteComandi.errore(valoreElaborato); return; }
        int numeroDelFileAperto = FileMemoria.Apri(577); if (numeroDelFileAperto < 0) { InterpreteComandi.errore(numeroDelFileAperto); return; }
        for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) { valoreElaborato = FileMemoria.Scrittura(numeroDelFileAperto, dati[Loop_INDICE]); if (valoreElaborato < 0) { InterpreteComandi.errore(valoreElaborato); break; } }
        FileMemoria.Chiudi(numeroDelFileAperto);
    }
    static int cifra_VALORE(int argomento_INDICE) {
        if (argomento_INDICE >= InterpreteComandi.token_CONTA_NUMERI) return -1;
        int voce_CONTA_NUMERI = 0; for (int Loop_INDICE = 0; Loop_INDICE < InterpreteComandi.durata_VALORE[argomento_INDICE]; Loop_INDICE++) { int punto_di_codice = InterpreteComandi.token_VALORE[InterpreteComandi.puntoIniziale[argomento_INDICE] + Loop_INDICE]; if (punto_di_codice < '0' || punto_di_codice > '9' || voce_CONTA_NUMERI > 10000) return -1; voce_CONTA_NUMERI = voce_CONTA_NUMERI * 10 + punto_di_codice - '0'; } return voce_CONTA_NUMERI;
    }
    static void valoreDelConteggio() {
        int argomento_INDICE = 1, opzione = 0;
        if (InterpreteComandi.testoDiUguaglianza(1, "-c") || InterpreteComandi.testoDiUguaglianza(1, "-l") || InterpreteComandi.testoDiUguaglianza(1, "-w")) { opzione = InterpreteComandi.testoDiUguaglianza(1, "-c") ? 1 : InterpreteComandi.testoDiUguaglianza(1, "-l") ? 2 : 3; argomento_INDICE++; }
        if (InterpreteComandi.token_CONTA_NUMERI > argomento_INDICE + 1) { InterpreteComandi.risultato = 2; IngressoUscitaTerminale.Scrittura("사용법: wc [-c|-l|-w] [file]\n"); return; }
        if (!Prepara_input(argomento_INDICE)) return;
        int byte_CONTA_NUMERI = 0, righeDiTesto = 0, numeroDiElementiLessicali = 0, byte_dati; boolean elementoLessicale = false;
        while ((byte_dati = Lettura()) >= 0 && byte_dati != 256) { byte_CONTA_NUMERI++; if (byte_dati == 10) righeDiTesto++; boolean Space = byte_dati == 32 || byte_dati >= 9 && byte_dati <= 13; if (!Space && !elementoLessicale) numeroDiElementiLessicali++; elementoLessicale = !Space; }
        Chiudi(); if (byte_dati < 0) { InterpreteComandi.errore(byte_dati); return; }
        if (opzione != 0) IngressoUscitaTerminale.numero(opzione == 1 ? byte_CONTA_NUMERI : opzione == 2 ? righeDiTesto : numeroDiElementiLessicali);
        else { IngressoUscitaTerminale.numero(righeDiTesto); IngressoUscitaTerminale.Caratteri(' '); IngressoUscitaTerminale.numero(numeroDiElementiLessicali); IngressoUscitaTerminale.Caratteri(' '); IngressoUscitaTerminale.numero(byte_CONTA_NUMERI); } IngressoUscitaTerminale.Caratteri(10);
    }
    static void TROVA_voce() {
        if (InterpreteComandi.token_CONTA_NUMERI < 2 || InterpreteComandi.token_CONTA_NUMERI > 3) { InterpreteComandi.risultato = 2; IngressoUscitaTerminale.Scrittura("사용법: grep 찾을문구 [file]\n"); return; }
        if (!Prepara_input(2)) return;
        int voce_CONTA_NUMERI = 0, byte_dati, corrisponde = 0;
        while (true) {
            byte_dati = Lettura();
            if (byte_dati == 10 || byte_dati == 256 || byte_dati < 0) {
                boolean ricercaRiuscita = false;
                for (int Loop_INDICE = 0; Loop_INDICE <= voce_CONTA_NUMERI - InterpreteComandi.durata_VALORE[1]; Loop_INDICE++) {
                    boolean èLoStesso = true; for (int inner_funzione = 0; inner_funzione < InterpreteComandi.durata_VALORE[1]; inner_funzione++) if (dati[Loop_INDICE + inner_funzione] != InterpreteComandi.token_VALORE[InterpreteComandi.puntoIniziale[1] + inner_funzione]) èLoStesso = false;
                    if (èLoStesso) ricercaRiuscita = true;
                }
                if (ricercaRiuscita && (voce_CONTA_NUMERI > 0 || byte_dati == 10)) { for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) scheda.scrivere_seriale(dati[Loop_INDICE]); IngressoUscitaTerminale.Caratteri(10); corrisponde++; }
                voce_CONTA_NUMERI = 0; if (byte_dati != 10) break;
            } else if (voce_CONTA_NUMERI < dati.length) dati[voce_CONTA_NUMERI++] = byte_dati;
            else { InterpreteComandi.errore(-28); Chiudi(); return; }
        }
        Chiudi(); if (byte_dati < 0) InterpreteComandi.errore(byte_dati); else if (InterpreteComandi.risultato == 0) InterpreteComandi.risultato = corrisponde == 0 ? 1 : 0;
    }
    static void intestazione_VALORE(boolean posizionePosteriore) {
        int argomento_INDICE = 1, righeDiTesto = 10;
        if (InterpreteComandi.testoDiUguaglianza(1, "-n")) { righeDiTesto = cifra_VALORE(2); argomento_INDICE = 3; }
        if (righeDiTesto < 0 || InterpreteComandi.token_CONTA_NUMERI > argomento_INDICE + 1) { InterpreteComandi.risultato = 2; IngressoUscitaTerminale.Scrittura("사용법: head/tail [-n righeDiTesto] [file]\n"); return; }
        if (!Prepara_input(argomento_INDICE)) return;
        int voce_CONTA_NUMERI = 0, byte_dati;
        while ((byte_dati = Lettura()) != 256 && byte_dati >= 0) { if (voce_CONTA_NUMERI == dati.length) { InterpreteComandi.errore(-28); Chiudi(); return; } dati[voce_CONTA_NUMERI++] = byte_dati; }
        Chiudi(); if (byte_dati < 0) { InterpreteComandi.errore(byte_dati); return; }
        int locale_START = 0, chiudere_funzione = voce_CONTA_NUMERI;
        if (righeDiTesto == 0) return;
        if (posizionePosteriore) { int totale_CONTA_NUMERI = 0; for (int Loop_INDICE = voce_CONTA_NUMERI - 2; Loop_INDICE >= 0; Loop_INDICE--) if (dati[Loop_INDICE] == 10 && ++totale_CONTA_NUMERI == righeDiTesto) { locale_START = Loop_INDICE + 1; break; } }
        else { int totale_CONTA_NUMERI = 0; for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) if (dati[Loop_INDICE] == 10 && ++totale_CONTA_NUMERI == righeDiTesto) { chiudere_funzione = Loop_INDICE + 1; break; } }
        for (int Loop_INDICE = locale_START; Loop_INDICE < chiudere_funzione; Loop_INDICE++) scheda.scrivere_seriale(dati[Loop_INDICE]);
    }
    static void scrivere_Insieme() {
        boolean Aggiunta = InterpreteComandi.testoDiUguaglianza(1, "-a"); int argomento_INDICE = Aggiunta ? 2 : 1;
        if (InterpreteComandi.token_CONTA_NUMERI != argomento_INDICE + 1) { InterpreteComandi.risultato = 2; IngressoUscitaTerminale.Scrittura("사용법: tee [-a] file\n"); return; }
        int numeroDelFileAperto = aperto_File(argomento_INDICE, Aggiunta ? 1089 : 577); if (numeroDelFileAperto < 0) { InterpreteComandi.errore(numeroDelFileAperto); return; }
        file_di_input = -1; int byte_dati;
        while ((byte_dati = Lettura()) != 256 && byte_dati >= 0) { int valoreElaborato = FileMemoria.Scrittura(numeroDelFileAperto, byte_dati); if (valoreElaborato < 0) { InterpreteComandi.errore(valoreElaborato); break; } scheda.scrivere_seriale(byte_dati); }
        FileMemoria.Chiudi(numeroDelFileAperto);
    }
}
