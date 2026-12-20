// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0에서 동작하는 제한형 JVM. file/operando_Pila/fonti/ramo 경계를 Esegui_comando 중 검사한다. */
public final class MacchinaVirtualeJava {
    static int[] file = new int[16 * 16384], file_temporaneo = new int[16384], nome_file_SMS = new int[512];
    static int[] costante_tag = new int[8192], primoValoreDellaCostante = new int[8192], costante_SECONDO_VALORE = new int[8192], stringa_fonti = new int[8192];
    static int[] metodo_nome_SMS = new int[512], metodo_TIPO = new int[512], metodo_accesso = new int[512], metodo_proprietario = new int[512];
    static int[] metodo_START = new int[512], metodo_chiudere = new int[512], profonditàMassimaDellaPilaPerMetodo = new int[512], variabiliLocaliDelMetodo = new int[512];
    static int[] metodo_argomento_CONTA_NUMERI = new int[512], metodo_argomento_TIPO = new int[8192], metodo_Reso = new int[512];
    static int[] limite_VALORE = new int[16 * 16384];
    static int[] locale_VALORE = new int[16384], locale_TIPO = new int[16384], valoriDellaPilaDegliOperandi = new int[16384], tipiDellaPilaDegliOperandi = new int[16384];
    static int[] frame_metodo = new int[128], frame_funzione = new int[128], frame_Pila = new int[128], frame_istruzione = new int[128], inizializzare_frame = new int[128];
    static int[] Corso_definizione_nome = new int[16], Corso_definizione_ridimensionare = new int[16], Corso_definizione_padre = new int[16], Corso_definizione_Stato = new int[16], Corso_slot_CONTA_NUMERI = new int[16], inizializzare_Corso_definizione = new int[16];
    static int[] Corso_interfaccia = new int[16 * 16], Corso_interfaccia_CONTA_NUMERI = new int[16];
    static int[] slot_nome = new int[512], slot_TIPO = new int[512], slot_proprietario = new int[512], slot_Autorizzazioni = new int[512], slot_funzione = new int[512], slot_dati = new int[512];
    static int[] inizioAcquisizione = new int[1024], fineAcquisizione = new int[1024], posizioneDiAcquisizione = new int[1024], classeDiAcquisizione = new int[1024], metodoDiAcquisizione = new int[1024];
    static int[] heap_VALORE = new int[32768], larghezzaDellaMemoriaDinamica = new int[32768], indicatoreDellaMemoriaDinamica = new int[32768], heap_fonti = new int[32768], attendiSchermo = new int[32768];
    static int[] riferimentoTemporaneo = new int[256], elemento_di_matrice = new int[32768], Store_intero = new int[256];
    static int Dimensione, leggiPosizione, metodo_CONTA_NUMERI, nome_della_classe, frame_INDICE = -1, heap_chiudere_funzione = 1, tipo_restituito;
    static int Corso_definizione_CONTA_NUMERI, slot_CONTA_NUMERI, numeroDiAcquisizioni, classeAttualmenteInAnalisi, oggettoLanciato, conteggioTemporaneo, display_CONTA_NUMERI, album_CONTA_NUMERI;
    static int Regolari_thread, Conteggio_dei_thread = 1, voce_Corso_definizione;
    static int[] thread_frame = new int[4], thread_Stato = new int[4], thread_oggetto = new int[4], thread_target = new int[4], attendiIlThread = new int[4];
    static boolean errore, richiesta_di_modifica;
    static int[] blocco_proprietario = new int[32768], profonditàDelBlocco = new int[32768], frame_blocco = new int[128], Corso_blocco = new int[16], Corso_thread = new int[16];

    static void errore_VALORE(String Word_SMS) {
        if (errore) return;
        int area_CODICE = 0;
        if (StrumentiJava.testoDiUguaglianza(Word_SMS, "ArithmeticException: / by zero")) area_CODICE = 4;
        if (StrumentiJava.testoDiUguaglianza(Word_SMS, "NullPointerException") || StrumentiJava.testoDiUguaglianza(Word_SMS, "null or invalid array")) area_CODICE = 5;
        if (StrumentiJava.testoDiUguaglianza(Word_SMS, "ArrayIndexOutOfBoundsException")) area_CODICE = 7;
        if (StrumentiJava.testoDiUguaglianza(Word_SMS, "StringIndexOutOfBoundsException")) area_CODICE = 8;
        if (StrumentiJava.testoDiUguaglianza(Word_SMS, "NumberFormatException")) area_CODICE = 10;
        if (StrumentiJava.testoDiUguaglianza(Word_SMS, "FileNotFoundException: file open failed")) area_CODICE = 12;
        if (StrumentiJava.testoDiUguaglianza(Word_SMS, "IOException: stream closed") || StrumentiJava.testoDiUguaglianza(Word_SMS, "IOException: read failed") || StrumentiJava.testoDiUguaglianza(Word_SMS, "IOException: write failed")) area_CODICE = 11;
        if (StrumentiJava.testoDiUguaglianza(Word_SMS, "ClassCastException")) area_CODICE = 14;
        if (StrumentiJava.testoDiUguaglianza(Word_SMS, "NegativeArraySizeException")) area_CODICE = 15;
        if (area_CODICE != 0 && frame_INDICE >= 0) { lanciaEccezione(area_CODICE, Word_SMS); return; }
        spazio_utente.Scrittura("JVM error: "); spazio_utente.Scrittura(Word_SMS); spazio_utente.scrivere_carattere_VALORE(10); errore = true;
    }
    static boolean ritagliare(int avvia, int durata_VALORE) {
        if (avvia < 0 || avvia >= file.length || durata_VALORE < 0) return false;
        int Corso_definizione = avvia / 16384;
        return avvia % 16384 <= Corso_definizione_ridimensionare[Corso_definizione] && durata_VALORE <= Corso_definizione_ridimensionare[Corso_definizione] - avvia % 16384;
    }
    static int byte_VALORE() {
        if (!ritagliare(leggiPosizione, 1)) { errore_VALORE("truncated class file"); return 0; }
        return file[leggiPosizione++];
    }
    static int valoreInteroCorto() { return byte_VALORE() << 8 | byte_VALORE(); }
    static int intero() { return valoreInteroCorto() << 16 | valoreInteroCorto(); }
    static void saltaByte(int durata_VALORE) { if (!ritagliare(leggiPosizione, durata_VALORE)) errore_VALORE("invalid attribute size"); else leggiPosizione += durata_VALORE; }
    static boolean assegno_costante(int numero, int Kind_VALORE) {
        if (numero <= 0 || numero >= costante_tag.length || costante_tag[numero] != Kind_VALORE) { errore_VALORE("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean SMS_intervallo(int avvia, int durata_VALORE, String Word_SMS) {
        if (!ritagliare(avvia, durata_VALORE)) return false;
        int posizioneDiLettura = avvia, estremoFinale = avvia + durata_VALORE;
        for (int Loop_INDICE = 0; Loop_INDICE < Word_SMS.length(); Loop_INDICE++) {
            int punto_di_codice = Word_SMS.charAt(Loop_INDICE);
            if (punto_di_codice > 0 && punto_di_codice < 128) { if (posizioneDiLettura >= estremoFinale || file[posizioneDiLettura++] != punto_di_codice) return false; }
            else if (punto_di_codice < 2048) {
                if (posizioneDiLettura + 2 > estremoFinale || file[posizioneDiLettura++] != (192 | (punto_di_codice >> 6)) || file[posizioneDiLettura++] != (128 | (punto_di_codice & 63))) return false;
            } else if (posizioneDiLettura + 3 > estremoFinale || file[posizioneDiLettura++] != (224 | (punto_di_codice >> 12)) || file[posizioneDiLettura++] != (128 | ((punto_di_codice >> 6) & 63)) || file[posizioneDiLettura++] != (128 | (punto_di_codice & 63))) return false;
        }
        return posizioneDiLettura == estremoFinale;
    }
    static boolean Word_SMS(int costante_VALORE, String Word_SMS) { return assegno_costante(costante_VALORE, 1) && SMS_intervallo(primoValoreDellaCostante[costante_VALORE], costante_SECONDO_VALORE[costante_VALORE], Word_SMS); }
    static boolean collegamento_movimenti_Word(int primoOperando, int SECONDO_operando) {
        if (!assegno_costante(primoOperando, 1) || !assegno_costante(SECONDO_operando, 1) || costante_SECONDO_VALORE[primoOperando] != costante_SECONDO_VALORE[SECONDO_operando]) return false;
        for (int numero = 0; numero < costante_SECONDO_VALORE[primoOperando]; numero++) if (file[primoValoreDellaCostante[primoOperando] + numero] != file[primoValoreDellaCostante[SECONDO_operando] + numero]) return false;
        return true;
    }
    static int nome_della_classe_SMS(int numero) { return assegno_costante(numero, 7) && assegno_costante(primoValoreDellaCostante[numero], 1) ? primoValoreDellaCostante[numero] : 0; }
    static int fonti_nome(int numero) { return assegno_costante(numero, 12) && assegno_costante(primoValoreDellaCostante[numero], 1) ? primoValoreDellaCostante[numero] : 0; }
    static int tipo_riferimento(int numero) { return assegno_costante(numero, 12) && assegno_costante(costante_SECONDO_VALORE[numero], 1) ? costante_SECONDO_VALORE[numero] : 0; }
    static int descrittore_TIPO(int estremoFinale, boolean vuota_TIPO) {
        if (leggiPosizione >= estremoFinale) { errore_VALORE("invalid descriptor"); return 0; }
        int VALORE = byte_VALORE();
        if (VALORE == 'V' && vuota_TIPO) return 0;
        if (VALORE == 'I' || VALORE == 'B' || VALORE == 'C' || VALORE == 'S' || VALORE == 'Z') return 1;
        if (VALORE == '[') { descrittore_TIPO(estremoFinale, false); return 2; }
        if (VALORE == 'L') {
            int avvia = leggiPosizione;
            while (leggiPosizione < estremoFinale && file[leggiPosizione] != ';') leggiPosizione++;
            if (leggiPosizione == estremoFinale || leggiPosizione == avvia) errore_VALORE("invalid reference descriptor");
            else leggiPosizione++;
            return 2;
        }
        errore_VALORE("unsupported descriptor type"); return 0;
    }
    static void leggiDescrittore(int FUNZIONE_VALORE) {
        int Indietro_articolo = leggiPosizione, numero = metodo_TIPO[FUNZIONE_VALORE];
        if (!assegno_costante(numero, 1)) return;
        leggiPosizione = primoValoreDellaCostante[numero]; int estremoFinale = leggiPosizione + costante_SECONDO_VALORE[numero];
        if (byte_VALORE() != '(') errore_VALORE("invalid method descriptor");
        int articolo_CONTA_NUMERI = 0;
        while (!errore && leggiPosizione < estremoFinale && file[leggiPosizione] != ')') {
            if (articolo_CONTA_NUMERI == 16) { errore_VALORE("too many method arguments"); break; }
            metodo_argomento_TIPO[FUNZIONE_VALORE * 16 + articolo_CONTA_NUMERI++] = descrittore_TIPO(estremoFinale, false);
        }
        if (leggiPosizione >= estremoFinale || byte_VALORE() != ')') errore_VALORE("invalid method descriptor");
        metodo_Reso[FUNZIONE_VALORE] = descrittore_TIPO(estremoFinale, true); metodo_argomento_CONTA_NUMERI[FUNZIONE_VALORE] = articolo_CONTA_NUMERI;
        if (leggiPosizione != estremoFinale) errore_VALORE("invalid method descriptor");
        leggiPosizione = Indietro_articolo;
    }
    static int leggiIndiceDellaCostante() { int VALORE = valoreInteroCorto(); return VALORE == 0 ? 0 : classeAttualmenteInAnalisi * 512 + VALORE; }
    static int leggiCostanteDellIstruzione() { return metodo_proprietario[frame_metodo[frame_INDICE]] * 512 + leggiOperandoCortoDellIstruzione(); }
    static void ignorare_attributo() {
        int articolo_CONTA_NUMERI = valoreInteroCorto();
        for (int numero = 0; numero < articolo_CONTA_NUMERI && !errore; numero++) { assegno_costante(leggiIndiceDellaCostante(), 1); saltaByte(intero()); }
    }
    static int comando_durata(int VALORE) {
        if (VALORE == 16 || VALORE == 18 || VALORE == 21 || VALORE == 25 || VALORE == 54 || VALORE == 58 || VALORE == 188) return 2;
        if (VALORE == 17 || VALORE == 19 || VALORE == 132 || VALORE >= 153 && VALORE <= 167
            || VALORE >= 178 && VALORE <= 184 || VALORE == 187 || VALORE == 189 || VALORE == 192 || VALORE == 193 || VALORE == 198 || VALORE == 199) return 3;
        if (VALORE == 185 || VALORE == 200) return 5;
        if (VALORE >= 0 && VALORE <= 8 || VALORE >= 26 && VALORE <= 29 || VALORE >= 42 && VALORE <= 46 || VALORE >= 50 && VALORE <= 53
            || VALORE >= 59 && VALORE <= 62 || VALORE >= 75 && VALORE <= 79 || VALORE >= 83 && VALORE <= 95
            || VALORE == 96 || VALORE == 100 || VALORE == 104 || VALORE == 108 || VALORE == 112 || VALORE == 116
            || VALORE == 120 || VALORE == 122 || VALORE == 124 || VALORE == 126 || VALORE == 128 || VALORE == 130
            || VALORE >= 145 && VALORE <= 147 || VALORE == 172 || VALORE == 176 || VALORE == 177 || VALORE == 190 || VALORE == 191
            || VALORE == 194 || VALORE == 195) return 1;
        return 0;
    }
    static int funzione_intero(int posizioneDiLettura) {
        if (!ritagliare(posizioneDiLettura, 4)) { errore_VALORE("truncated bytecode operand"); return 0; }
        return file[posizioneDiLettura] << 24 | file[posizioneDiLettura + 1] << 16 | file[posizioneDiLettura + 2] << 8 | file[posizioneDiLettura + 3];
    }
    static int leggiLunghezza(int posizioneDiLettura, int avvia, int estremoFinale) {
        int VALORE = file[posizioneDiLettura], durata_VALORE = comando_durata(VALORE);
        if (VALORE == 170 || VALORE == 171) {
            int BASE_funzione = posizioneDiLettura + 1;
            while ((BASE_funzione - avvia) % 4 != 0) BASE_funzione++;
            if (estremoFinale - BASE_funzione < (VALORE == 170 ? 12 : 8)) return 0;
            int voce_CONTA_NUMERI = VALORE == 170 ? funzione_intero(BASE_funzione + 8) - funzione_intero(BASE_funzione + 4) + 1 : funzione_intero(BASE_funzione + 4);
            if (voce_CONTA_NUMERI < 0 || voce_CONTA_NUMERI > 2048) return 0;
            durata_VALORE = BASE_funzione - posizioneDiLettura + (VALORE == 170 ? 12 + 4 * voce_CONTA_NUMERI : 8 + 8 * voce_CONTA_NUMERI);
        }
        if (VALORE == 196 && posizioneDiLettura + 1 < estremoFinale) {
            int Word_dati = file[posizioneDiLettura + 1]; durata_VALORE = Word_dati == 132 ? 6 : (Word_dati == 21 || Word_dati == 25 || Word_dati == 54 || Word_dati == 58) ? 4 : 0;
        }
        return durata_VALORE > 0 && durata_VALORE <= estremoFinale - posizioneDiLettura ? durata_VALORE : 0;
    }
    static void assegno_meta_VALORE(int meta_VALORE, int FUNZIONE_VALORE) {
        if (meta_VALORE < metodo_START[FUNZIONE_VALORE] || meta_VALORE >= metodo_chiudere[FUNZIONE_VALORE] || limite_VALORE[meta_VALORE] != FUNZIONE_VALORE + 1) errore_VALORE("invalid branch target");
    }
    static void leggiClasse(int Corso_definizione) {
        classeAttualmenteInAnalisi = Corso_definizione; leggiPosizione = Corso_definizione * 16384; Dimensione = leggiPosizione + Corso_definizione_ridimensionare[Corso_definizione];
        if (intero() != 0xcafebabe) { errore_VALORE("not a class file"); return; }
        int revisioneMinore = valoreInteroCorto(), versione_VALORE = valoreInteroCorto();
        if (versione_VALORE < 45 || versione_VALORE > 52 || revisioneMinore != 0) { errore_VALORE("supported class versions: 45..52, minor 0"); return; }
        int costante_CONTA_NUMERI = valoreInteroCorto(), BASE_funzione = Corso_definizione * 512;
        if (costante_CONTA_NUMERI < 1 || costante_CONTA_NUMERI > 512) { errore_VALORE("constant pool limit (511)"); return; }
        for (int voce_CONTA_NUMERI = 1; voce_CONTA_NUMERI < costante_CONTA_NUMERI && !errore; voce_CONTA_NUMERI++) {
            int numero = BASE_funzione + voce_CONTA_NUMERI, Kind_VALORE = byte_VALORE(); costante_tag[numero] = Kind_VALORE;
            if (Kind_VALORE == 1) { costante_SECONDO_VALORE[numero] = valoreInteroCorto(); primoValoreDellaCostante[numero] = leggiPosizione; saltaByte(costante_SECONDO_VALORE[numero]); }
            else if (Kind_VALORE == 3) primoValoreDellaCostante[numero] = intero();
            else if (Kind_VALORE == 7 || Kind_VALORE == 8) primoValoreDellaCostante[numero] = leggiIndiceDellaCostante();
            else if (Kind_VALORE == 9 || Kind_VALORE == 10 || Kind_VALORE == 11 || Kind_VALORE == 12) { primoValoreDellaCostante[numero] = leggiIndiceDellaCostante(); costante_SECONDO_VALORE[numero] = leggiIndiceDellaCostante(); }
            else errore_VALORE("unsupported constant type");
        }
        int privilegio_VALORE = valoreInteroCorto();
        if ((privilegio_VALORE & (0x2000 | 0x4000)) != 0) errore_VALORE("annotation/enum class unsupported");
        Corso_definizione_nome[Corso_definizione] = nome_della_classe_SMS(leggiIndiceDellaCostante());
        Corso_definizione_padre[Corso_definizione] = nome_della_classe_SMS(leggiIndiceDellaCostante());
        int interfaccia_CONTA_NUMERI = valoreInteroCorto(); if (interfaccia_CONTA_NUMERI > 16) { errore_VALORE("interface count limit"); return; }
        Corso_interfaccia_CONTA_NUMERI[Corso_definizione] = interfaccia_CONTA_NUMERI;
        for (int Loop_INDICE = 0; Loop_INDICE < interfaccia_CONTA_NUMERI; Loop_INDICE++) Corso_interfaccia[Corso_definizione * 16 + Loop_INDICE] = nome_della_classe_SMS(leggiIndiceDellaCostante());
        int campo_CONTA_NUMERI = valoreInteroCorto();
        if (campo_CONTA_NUMERI > 512 - slot_CONTA_NUMERI) { errore_VALORE("field count limit (512)"); return; }
        for (int Loop_INDICE = 0; Loop_INDICE < campo_CONTA_NUMERI && !errore; Loop_INDICE++) {
            int File_INDICE = slot_CONTA_NUMERI++; slot_proprietario[File_INDICE] = Corso_definizione; slot_Autorizzazioni[File_INDICE] = valoreInteroCorto(); slot_nome[File_INDICE] = leggiIndiceDellaCostante(); slot_TIPO[File_INDICE] = leggiIndiceDellaCostante();
            assegno_costante(slot_nome[File_INDICE], 1); assegno_costante(slot_TIPO[File_INDICE], 1);
            int valoreConservato = leggiPosizione; leggiPosizione = primoValoreDellaCostante[slot_TIPO[File_INDICE]]; int area_CODICE = descrittore_TIPO(leggiPosizione + costante_SECONDO_VALORE[slot_TIPO[File_INDICE]], false); leggiPosizione = valoreConservato;
            if ((slot_Autorizzazioni[File_INDICE] & 8) == 0) slot_funzione[File_INDICE] = Corso_slot_CONTA_NUMERI[Corso_definizione]++;
            int attributo_dati = valoreInteroCorto();
            for (int inner_funzione = 0; inner_funzione < attributo_dati && !errore; inner_funzione++) {
                int nome_costante = leggiIndiceDellaCostante(), valido_durata = intero();
                if (Word_SMS(nome_costante, "ConstantValue") && valido_durata == 2) {
                    int dati_VALORE = leggiIndiceDellaCostante();
                    if (area_CODICE == 1 && assegno_costante(dati_VALORE, 3)) slot_dati[File_INDICE] = primoValoreDellaCostante[dati_VALORE];
                    else if (area_CODICE == 2 && assegno_costante(dati_VALORE, 8)) slot_dati[File_INDICE] = costante_SMS(primoValoreDellaCostante[dati_VALORE]);
                } else saltaByte(valido_durata);
            }
        }
        int articolo_CONTA_NUMERI = valoreInteroCorto();
        if (articolo_CONTA_NUMERI > 512 - metodo_CONTA_NUMERI) { errore_VALORE("method count limit (512)"); return; }
        for (int Loop_INDICE = 0; Loop_INDICE < articolo_CONTA_NUMERI && !errore; Loop_INDICE++) {
            int numero = metodo_CONTA_NUMERI++; metodo_proprietario[numero] = Corso_definizione;
            metodo_accesso[numero] = valoreInteroCorto(); metodo_nome_SMS[numero] = leggiIndiceDellaCostante(); metodo_TIPO[numero] = leggiIndiceDellaCostante();
            assegno_costante(metodo_nome_SMS[numero], 1); leggiDescrittore(numero);
            if ((metodo_accesso[numero] & 8) == 0) {
                if (metodo_argomento_CONTA_NUMERI[numero] == 16) { errore_VALORE("too many instance method arguments"); return; }
                for (int Confronto_funzione = metodo_argomento_CONTA_NUMERI[numero]; Confronto_funzione > 0; Confronto_funzione--) metodo_argomento_TIPO[numero * 16 + Confronto_funzione] = metodo_argomento_TIPO[numero * 16 + Confronto_funzione - 1];
                metodo_argomento_TIPO[numero * 16] = 2; metodo_argomento_CONTA_NUMERI[numero]++;
            }
            if ((metodo_accesso[numero] & 0x100) != 0) errore_VALORE("user native method unsupported");
            if (Word_SMS(metodo_nome_SMS[numero], "<clinit>")) inizializzare_Corso_definizione[Corso_definizione] = numero + 1;
            for (int frontale_VALORE = 0; frontale_VALORE < numero; frontale_VALORE++) if (metodo_proprietario[frontale_VALORE] == Corso_definizione && collegamento_movimenti_Word(metodo_nome_SMS[frontale_VALORE], metodo_nome_SMS[numero]) && collegamento_movimenti_Word(metodo_TIPO[frontale_VALORE], metodo_TIPO[numero])) errore_VALORE("duplicate method");
            int attributo_CONTA_NUMERI = valoreInteroCorto();
            for (int valore_dell_attributo = 0; valore_dell_attributo < attributo_CONTA_NUMERI && !errore; valore_dell_attributo++) {
                int Nome = leggiIndiceDellaCostante(), durata_VALORE = intero(), avvia = leggiPosizione;
                if (!ritagliare(avvia, durata_VALORE)) { errore_VALORE("truncated method attribute"); break; }
                if (Word_SMS(Nome, "Code")) {
                    if (metodo_START[numero] != 0) errore_VALORE("duplicate Code attribute");
                    profonditàMassimaDellaPilaPerMetodo[numero] = valoreInteroCorto(); variabiliLocaliDelMetodo[numero] = valoreInteroCorto(); int CODICE_durata = intero();
                    if (profonditàMassimaDellaPilaPerMetodo[numero] > 128 || variabiliLocaliDelMetodo[numero] > 128 || variabiliLocaliDelMetodo[numero] < metodo_argomento_CONTA_NUMERI[numero]
                        || CODICE_durata < 1 || CODICE_durata > 8192) errore_VALORE("method memory limits exceeded");
                    metodo_START[numero] = leggiPosizione; saltaByte(CODICE_durata); metodo_chiudere[numero] = leggiPosizione;
                    int quantitàInAcquisizione = valoreInteroCorto();
                    if (quantitàInAcquisizione > 1024 - numeroDiAcquisizioni) { errore_VALORE("exception table limit"); return; }
                    for (int inner_funzione = 0; inner_funzione < quantitàInAcquisizione; inner_funzione++) {
                        int errore_fonti = numeroDiAcquisizioni++; metodoDiAcquisizione[errore_fonti] = numero;
                        inizioAcquisizione[errore_fonti] = metodo_START[numero] + valoreInteroCorto(); fineAcquisizione[errore_fonti] = metodo_START[numero] + valoreInteroCorto();
                        posizioneDiAcquisizione[errore_fonti] = metodo_START[numero] + valoreInteroCorto(); int valoreCodificato = leggiIndiceDellaCostante(); classeDiAcquisizione[errore_fonti] = valoreCodificato == 0 ? 0 : nome_della_classe_SMS(valoreCodificato);
                    }
                    ignorare_attributo();
                    if (leggiPosizione != avvia + durata_VALORE) errore_VALORE("Code attribute size mismatch");
                } else saltaByte(durata_VALORE);
            }
            if ((metodo_accesso[numero] & 0x400) != 0) continue;
            if (metodo_START[numero] == 0) errore_VALORE("missing Code attribute");
            int slot_voce = metodo_START[numero];
            while (slot_voce < metodo_chiudere[numero] && !errore) {
                int durata_VALORE = leggiLunghezza(slot_voce, metodo_START[numero], metodo_chiudere[numero]);
                if (durata_VALORE == 0) { errore_VALORE("unsupported or truncated bytecode"); break; }
                limite_VALORE[slot_voce] = numero + 1; slot_voce += durata_VALORE;
            }
            slot_voce = metodo_START[numero];
            while (slot_voce < metodo_chiudere[numero] && !errore) {
                int VALORE = file[slot_voce];
                if (VALORE >= 153 && VALORE <= 167 || VALORE == 198 || VALORE == 199) assegno_meta_VALORE(slot_voce + (short)(file[slot_voce + 1] << 8 | file[slot_voce + 2]), numero);
                if (VALORE == 200) assegno_meta_VALORE(slot_voce + funzione_intero(slot_voce + 1), numero);
                if (VALORE == 170 || VALORE == 171) {
                    int posizioneDiLettura = slot_voce + 1; while ((posizioneDiLettura - metodo_START[numero]) % 4 != 0) posizioneDiLettura++;
                    assegno_meta_VALORE(slot_voce + funzione_intero(posizioneDiLettura), numero);
                    int voce_CONTA_NUMERI = VALORE == 170 ? funzione_intero(posizioneDiLettura + 8) - funzione_intero(posizioneDiLettura + 4) + 1 : funzione_intero(posizioneDiLettura + 4);
                    posizioneDiLettura += VALORE == 170 ? 12 : 8;
                    for (int inner_funzione = 0; inner_funzione < voce_CONTA_NUMERI; inner_funzione++) assegno_meta_VALORE(slot_voce + funzione_intero(posizioneDiLettura + inner_funzione * (VALORE == 170 ? 4 : 8) + (VALORE == 170 ? 0 : 4)), numero);
                }
                slot_voce += leggiLunghezza(slot_voce, metodo_START[numero], metodo_chiudere[numero]);
            }
            for (int inner_funzione = 0; inner_funzione < numeroDiAcquisizioni; inner_funzione++) if (metodoDiAcquisizione[inner_funzione] == numero) {
                assegno_meta_VALORE(inizioAcquisizione[inner_funzione], numero); assegno_meta_VALORE(posizioneDiAcquisizione[inner_funzione], numero);
                if (fineAcquisizione[inner_funzione] != metodo_chiudere[numero]) assegno_meta_VALORE(fineAcquisizione[inner_funzione], numero);
                if (inizioAcquisizione[inner_funzione] >= fineAcquisizione[inner_funzione]) errore_VALORE("invalid exception range");
            }
        }
        if (!errore) ignorare_attributo();
        if (leggiPosizione != Dimensione) errore_VALORE("extra class file data");
    }
    static int allocare_Memoria(int Kind_VALORE, int durata_VALORE) { return nuovaMemoria(Kind_VALORE, durata_VALORE); }
    static boolean oggetto_VALORE(int fonti, int Kind_VALORE) {
        if (!reparto_IT_valido_oggetto(fonti)) return false;
        if (heap_VALORE[fonti] != Kind_VALORE) { errore_VALORE("object type mismatch"); return false; }
        return true;
    }
    static int costante_SMS(int INDICE) {
        if (!assegno_costante(INDICE, 1)) return 0;
        if (stringa_fonti[INDICE] != 0) return stringa_fonti[INDICE];
        int fonti = allocare_Memoria(1, costante_SECONDO_VALORE[INDICE]); if (errore) return 0;
        int estremoFinale = primoValoreDellaCostante[INDICE] + costante_SECONDO_VALORE[INDICE], numero = primoValoreDellaCostante[INDICE], durata_VALORE = 0;
        while (numero < estremoFinale && !errore) {
            int VALORE = file[numero++];
            if (VALORE == 0) errore_VALORE("invalid modified UTF-8");
            else if (VALORE >= 192 && VALORE <= 223 && numero < estremoFinale) {
                int Avanti_articolo = file[numero++];
                if ((Avanti_articolo & 192) != 128) errore_VALORE("invalid modified UTF-8");
                VALORE = (VALORE & 31) << 6 | Avanti_articolo & 63;
                if (VALORE != 0 && VALORE < 128) errore_VALORE("overlong modified UTF-8");
            } else if (VALORE >= 224 && VALORE <= 239 && numero + 1 < estremoFinale) {
                int primoOperando = file[numero++], SECONDO_operando = file[numero++];
                if ((primoOperando & 192) != 128 || (SECONDO_operando & 192) != 128) errore_VALORE("invalid modified UTF-8");
                VALORE = (VALORE & 15) << 12 | (primoOperando & 63) << 6 | SECONDO_operando & 63;
                if (VALORE < 2048) errore_VALORE("overlong modified UTF-8");
            } else if (VALORE >= 128) errore_VALORE("invalid modified UTF-8");
            heap_VALORE[fonti + 2 + durata_VALORE++] = VALORE;
        }
        heap_VALORE[fonti + 1] = durata_VALORE; stringa_fonti[INDICE] = fonti; return fonti;
    }
    static int host_carattere(String VALORE) {
        int fonti = allocare_Memoria(1, VALORE.length()); if (errore) return 0;
        for (int numero = 0; numero < VALORE.length(); numero++) heap_VALORE[fonti + 2 + numero] = VALORE.charAt(numero);
        return fonti;
    }
    static void scrivere_SMS(int fonti) {
        if (fonti == 0) { spazio_utente.Scrittura("null"); return; }
        if (!oggetto_VALORE(fonti, 1)) return;
        for (int numero = 0; numero < heap_VALORE[fonti + 1]; numero++) spazio_utente.scrivere_carattere_VALORE(heap_VALORE[fonti + 2 + numero]);
    }
    static int cifra_carattere(int VALORE) {
        int fonti = allocare_Memoria(1, 11); if (errore) return 0;
        int durata_VALORE = 0;
        if (VALORE < 0) heap_VALORE[fonti + 2 + durata_VALORE++] = '-'; else VALORE = -VALORE;
        int funzione_INDICE = 1000000000; boolean avvia = false;
        while (funzione_INDICE != 0) {
            int numero = -(VALORE / funzione_INDICE);
            if (numero != 0 || avvia || funzione_INDICE == 1) { heap_VALORE[fonti + 2 + durata_VALORE++] = '0' + numero; avvia = true; }
            VALORE %= funzione_INDICE; funzione_INDICE /= 10;
        }
        heap_VALORE[fonti + 1] = durata_VALORE; return fonti;
    }
    static int decodificaIntero(int fonti) {
        if (!oggetto_VALORE(fonti, 1)) return 0;
        int durata_VALORE = heap_VALORE[fonti + 1], numero = 0, VALORE = 0; boolean negativo_VALORE = false;
        if (durata_VALORE > 0 && (heap_VALORE[fonti + 2] == '-' || heap_VALORE[fonti + 2] == '+')) { negativo_VALORE = heap_VALORE[fonti + 2] == '-'; numero++; }
        if (numero == durata_VALORE) errore_VALORE("NumberFormatException");
        for (; numero < durata_VALORE && !errore; numero++) {
            int cifra_VALORE = heap_VALORE[fonti + 2 + numero] - '0';
            if (cifra_VALORE < 0 || cifra_VALORE > 9 || VALORE < -214748364 || VALORE == -214748364 && cifra_VALORE > (negativo_VALORE ? 8 : 7)) errore_VALORE("NumberFormatException");
            VALORE = VALORE * 10 - cifra_VALORE;
        }
        return negativo_VALORE ? VALORE : -VALORE;
    }
    static void inserisciValore(int VALORE, int TIPO_VALORE) {
        if (errore) return;
        if (frame_INDICE < 0 || frame_Pila[frame_INDICE] >= profonditàMassimaDellaPilaPerMetodo[frame_metodo[frame_INDICE]]) { errore_VALORE("operand stack overflow"); return; }
        int slot_voce = frame_INDICE * 128 + frame_Pila[frame_INDICE]++; valoriDellaPilaDegliOperandi[slot_voce] = VALORE; tipiDellaPilaDegliOperandi[slot_voce] = TIPO_VALORE;
    }
    static int sottraiOperandi(int TIPO_VALORE) {
        if (errore) return 0;
        if (frame_INDICE < 0 || frame_Pila[frame_INDICE] < 1) { errore_VALORE("operand stack underflow"); return 0; }
        int slot_voce = frame_INDICE * 128 + --frame_Pila[frame_INDICE]; tipo_restituito = tipiDellaPilaDegliOperandi[slot_voce];
        if (TIPO_VALORE != 0 && tipo_restituito != TIPO_VALORE) errore_VALORE("operand type mismatch");
        if (tipo_restituito == 2) proteggere_VALORE(valoriDellaPilaDegliOperandi[slot_voce]);
        return valoriDellaPilaDegliOperandi[slot_voce];
    }
    static void leggiVariabileLocale(int INDICE, int TIPO_VALORE) {
        if (INDICE >= variabiliLocaliDelMetodo[frame_metodo[frame_INDICE]] || INDICE < 0 || locale_TIPO[frame_INDICE * 128 + INDICE] != TIPO_VALORE) { errore_VALORE("invalid or uninitialized local"); return; }
        inserisciValore(locale_VALORE[frame_INDICE * 128 + INDICE], TIPO_VALORE);
    }
    static void scrivere_locale(int INDICE, int TIPO_VALORE) {
        if (INDICE >= variabiliLocaliDelMetodo[frame_metodo[frame_INDICE]] || INDICE < 0) { errore_VALORE("local index out of range"); return; }
        int VALORE = sottraiOperandi(TIPO_VALORE); locale_VALORE[frame_INDICE * 128 + INDICE] = VALORE; locale_TIPO[frame_INDICE * 128 + INDICE] = TIPO_VALORE;
    }
    static int leggiByteDellIstruzione() {
        int posizione = frame_funzione[frame_INDICE];
        if (posizione < metodo_START[frame_metodo[frame_INDICE]] || posizione >= metodo_chiudere[frame_metodo[frame_INDICE]]) { errore_VALORE("instruction pointer out of range"); return 0; }
        frame_funzione[frame_INDICE]++; return file[posizione];
    }
    static int leggiOperandoCortoDellIstruzione() { return leggiByteDellIstruzione() << 8 | leggiByteDellIstruzione(); }
    static void spostare_VALORE(int posizione) {
        int FUNZIONE_VALORE = frame_metodo[frame_INDICE];
        if (posizione < metodo_START[FUNZIONE_VALORE] || posizione >= metodo_chiudere[FUNZIONE_VALORE] || limite_VALORE[posizione] != FUNZIONE_VALORE + 1) errore_VALORE("invalid branch target");
        else frame_funzione[frame_INDICE] = posizione;
    }
    static void invocaRoutine(int FUNZIONE_VALORE) {
        if (frame_INDICE % 32 == 31) { errore_VALORE("call stack limit (32)"); return; }
        int Avanti_articolo = frame_INDICE + 1;
        for (int numero = 0; numero < 128; numero++) locale_TIPO[Avanti_articolo * 128 + numero] = 0;
        for (int numero = metodo_argomento_CONTA_NUMERI[FUNZIONE_VALORE] - 1; numero >= 0; numero--) {
            locale_VALORE[Avanti_articolo * 128 + numero] = sottraiOperandi(metodo_argomento_TIPO[FUNZIONE_VALORE * 16 + numero]); locale_TIPO[Avanti_articolo * 128 + numero] = metodo_argomento_TIPO[FUNZIONE_VALORE * 16 + numero];
        }
        if (errore) return;
        frame_INDICE = Avanti_articolo; inizializzare_frame[frame_INDICE] = 0; frame_metodo[frame_INDICE] = FUNZIONE_VALORE; frame_funzione[frame_INDICE] = metodo_START[FUNZIONE_VALORE]; frame_Pila[frame_INDICE] = 0;
    }
    static void Reso_KR(int TIPO_VALORE) {
        if (TIPO_VALORE != metodo_Reso[frame_metodo[frame_INDICE]]) { errore_VALORE("return type mismatch"); return; }
        int VALORE = TIPO_VALORE == 0 ? 0 : sottraiOperandi(TIPO_VALORE);
        if (inizializzare_frame[frame_INDICE] != 0) Corso_definizione_Stato[inizializzare_frame[frame_INDICE] - 1] = 2;
        if (frame_blocco[frame_INDICE] != 0) { release_blocco(frame_blocco[frame_INDICE]); frame_blocco[frame_INDICE] = 0; }
        frame_INDICE--; if (frame_INDICE >= Regolari_thread * 32 && TIPO_VALORE != 0) inserisciValore(VALORE, TIPO_VALORE);
    }
    static int[] Stream_nome_file = new int[64];
    static void File_Stream_Chiama(int proprietario_VALORE, int Nome, int formato_VALORE, int comando) {
        boolean uscitaTesto = Word_SMS(proprietario_VALORE, "java/io/FileOutputStream");
        int Kind_VALORE = uscitaTesto ? 6 : 5;
        if (comando == 183 && Word_SMS(Nome, "<init>")) {
            boolean valoreDiContinuazione = false;
            if (uscitaTesto && Word_SMS(formato_VALORE, "(Ljava/lang/String;Z)V")) valoreDiContinuazione = sottraiOperandi(1) != 0;
            else if (!Word_SMS(formato_VALORE, "(Ljava/lang/String;)V")) { errore_VALORE("unsupported file stream constructor"); return; }
            int File_voce_nome = sottraiOperandi(2), Stream_VALORE = sottraiOperandi(2);
            if (!oggetto_VALORE(File_voce_nome, 1) || !oggetto_VALORE(Stream_VALORE, Kind_VALORE) || errore) return;
            if (heap_VALORE[Stream_VALORE + 3] != 0) { errore_VALORE("file stream already initialized"); return; }
            int durata_VALORE = heap_VALORE[File_voce_nome + 1];
            if (durata_VALORE < 1 || durata_VALORE > 63) { errore_VALORE("invalid file name length"); return; }
            for (int slot_voce = 0; slot_voce < durata_VALORE; slot_voce++) {
                int VALORE = heap_VALORE[File_voce_nome + 2 + slot_voce];
                if (VALORE < 1) { errore_VALORE("invalid file stream path"); return; }
                Stream_nome_file[slot_voce] = VALORE;
            }
            Stream_nome_file[durata_VALORE] = 0;
            int descrittore_voce = spazio_utente.aperto_File_descrittore(Stream_nome_file, uscitaTesto ? (valoreDiContinuazione ? 1089 : 577) : 0);
            if (descrittore_voce < 0) { errore_VALORE("FileNotFoundException: file open failed"); return; }
            heap_VALORE[Stream_VALORE + 2] = descrittore_voce; heap_VALORE[Stream_VALORE + 3] = 1;
            return;
        }
        if (comando != 182) { errore_VALORE("invalid file stream invocation"); return; }
        if ((uscitaTesto && Word_SMS(Nome, "write") || !uscitaTesto && Word_SMS(Nome, "read"))
            && (Word_SMS(formato_VALORE, uscitaTesto ? "([B)V" : "([B)I") || Word_SMS(formato_VALORE, uscitaTesto ? "([BII)V" : "([BII)I"))) {
            boolean ritagliare_VALORE = Word_SMS(formato_VALORE, uscitaTesto ? "([BII)V" : "([BII)I");
            int voce_CONTA_NUMERI = ritagliare_VALORE ? sottraiOperandi(1) : 0, puntoIniziale = ritagliare_VALORE ? sottraiOperandi(1) : 0, dati_array = sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2);
            if (!oggetto_VALORE(dati_array, 20) || !oggetto_VALORE(oggetto_fonti, Kind_VALORE)) return;
            if (!ritagliare_VALORE) voce_CONTA_NUMERI = heap_VALORE[dati_array + 1];
            if (puntoIniziale < 0 || voce_CONTA_NUMERI < 0 || puntoIniziale > heap_VALORE[dati_array + 1] - voce_CONTA_NUMERI) { lanciaEccezione(6, "file buffer bounds"); return; }
            if (heap_VALORE[oggetto_fonti + 3] == 0 || heap_VALORE[oggetto_fonti + 2] < 0) { errore_VALORE("IOException: stream closed"); return; }
            int Completate_CONTA_NUMERI = 0;
            while (Completate_CONTA_NUMERI < voce_CONTA_NUMERI && !errore) {
                int valoreRestituito = uscitaTesto ? spazio_utente.scriviUnByteNelFile(heap_VALORE[oggetto_fonti + 2], heap_VALORE[dati_array + 2 + puntoIniziale + Completate_CONTA_NUMERI]) : spazio_utente.leggiUnByteDalFile(heap_VALORE[oggetto_fonti + 2]);
                if (valoreRestituito < 0) { errore_VALORE(uscitaTesto ? "IOException: write failed" : "IOException: read failed"); break; }
                if (!uscitaTesto && valoreRestituito == 256) break;
                if (!uscitaTesto) heap_VALORE[dati_array + 2 + puntoIniziale + Completate_CONTA_NUMERI] = (byte)valoreRestituito;
                Completate_CONTA_NUMERI++;
            }
            if (!uscitaTesto) inserisciValore(voce_CONTA_NUMERI != 0 && Completate_CONTA_NUMERI == 0 ? -1 : Completate_CONTA_NUMERI, 1);
            return;
        }
        if (uscitaTesto && Word_SMS(Nome, "flush") && Word_SMS(formato_VALORE, "()V")) { int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, Kind_VALORE) && heap_VALORE[oggetto_fonti + 2] < 0) errore_VALORE("IOException: stream closed"); return; }
        int Azione = -1, VALORE = 0;
        if (Word_SMS(Nome, "close") && Word_SMS(formato_VALORE, "()V")) Azione = 0;
        if (!uscitaTesto && Word_SMS(Nome, "read") && Word_SMS(formato_VALORE, "()I")) Azione = 1;
        if (uscitaTesto && Word_SMS(Nome, "write") && Word_SMS(formato_VALORE, "(I)V")) { Azione = 2; VALORE = sottraiOperandi(1); }
        if (Azione < 0) { errore_VALORE("unsupported file stream method"); return; }
        int Stream_VALORE = sottraiOperandi(2);
        if (!oggetto_VALORE(Stream_VALORE, Kind_VALORE) || errore) return;
        if (heap_VALORE[Stream_VALORE + 3] == 0) { errore_VALORE("uninitialized file stream"); return; }
        int descrittore_voce = heap_VALORE[Stream_VALORE + 2];
        if (Azione == 0) {
            if (descrittore_voce >= 0 && spazio_utente.Chiudi_File_descrittore(descrittore_voce) < 0) errore_VALORE("IOException: close failed");
            heap_VALORE[Stream_VALORE + 2] = -1; return;
        }
        if (descrittore_voce < 0) { errore_VALORE("IOException: stream closed"); return; }
        if (Azione == 1) {
            int risultato = spazio_utente.leggiUnByteDalFile(descrittore_voce);
            if (risultato < -1) errore_VALORE("IOException: read failed"); else inserisciValore(risultato == 256 ? -1 : risultato, 1);
        } else if (spazio_utente.scriviUnByteNelFile(descrittore_voce, VALORE) != 1) errore_VALORE("IOException: write failed");
    }
    static void Chiama_metodo(int INDICE, int comando) {
        if (INDICE <= 0 || INDICE >= costante_tag.length || (costante_tag[INDICE] != 10 && costante_tag[INDICE] != 11)) { errore_VALORE("invalid method reference"); return; }
        int proprietario_VALORE = nome_della_classe_SMS(primoValoreDellaCostante[INDICE]), Nome = fonti_nome(costante_SECONDO_VALORE[INDICE]), formato_VALORE = tipo_riferimento(costante_SECONDO_VALORE[INDICE]);
        if (errore) return;
        if (invocaPredefinito(proprietario_VALORE, Nome, formato_VALORE, comando)) return;
        if (Word_SMS(proprietario_VALORE, "java/io/FileInputStream") || Word_SMS(proprietario_VALORE, "java/io/FileOutputStream")) {
            File_Stream_Chiama(proprietario_VALORE, Nome, formato_VALORE, comando); return;
        }
        if (comando == 184 && Word_SMS(proprietario_VALORE, "java/lang/Integer") && Word_SMS(Nome, "parseInt") && Word_SMS(formato_VALORE, "(Ljava/lang/String;)I")) {
            inserisciValore(decodificaIntero(sottraiOperandi(2)), 1); return;
        }
        if (comando == 182 && Word_SMS(proprietario_VALORE, "java/io/PrintStream") && (Word_SMS(Nome, "println") || Word_SMS(Nome, "print"))) {
            int TIPO_VALORE = 0, VALORE = 0;
            if (Word_SMS(formato_VALORE, "(I)V")) { TIPO_VALORE = 1; VALORE = sottraiOperandi(1); }
            else if (Word_SMS(formato_VALORE, "(Z)V")) { TIPO_VALORE = 2; VALORE = sottraiOperandi(1); }
            else if (Word_SMS(formato_VALORE, "(C)V")) { TIPO_VALORE = 3; VALORE = sottraiOperandi(1); }
            else if (Word_SMS(formato_VALORE, "(Ljava/lang/String;)V")) { TIPO_VALORE = 4; VALORE = sottraiOperandi(2); }
            else if (!Word_SMS(formato_VALORE, "()V") || !Word_SMS(Nome, "println")) errore_VALORE("unsupported print descriptor");
            if (sottraiOperandi(2) != -1) errore_VALORE("invalid PrintStream receiver");
            if (errore) return;
            if (TIPO_VALORE == 1) StrumentiJava.scrivere_numero(VALORE);
            if (TIPO_VALORE == 2) spazio_utente.Scrittura(VALORE == 0 ? "false" : "true");
            if (TIPO_VALORE == 3) spazio_utente.scrivere_carattere_VALORE(VALORE & 65535);
            if (TIPO_VALORE == 4) scrivere_SMS(VALORE);
            if (Word_SMS(Nome, "println")) spazio_utente.scrivere_carattere_VALORE(10);
            return;
        }
        if (comando == 182 && Word_SMS(proprietario_VALORE, "java/lang/String")) {
            if (Word_SMS(Nome, "length") && Word_SMS(formato_VALORE, "()I")) {
                int fonti = sottraiOperandi(2); if (oggetto_VALORE(fonti, 1)) inserisciValore(heap_VALORE[fonti + 1], 1); return;
            }
            if (Word_SMS(Nome, "charAt") && Word_SMS(formato_VALORE, "(I)C")) {
                int pedice_VALORE = sottraiOperandi(1), fonti = sottraiOperandi(2);
                if (oggetto_VALORE(fonti, 1)) {
                    if (pedice_VALORE < 0 || pedice_VALORE >= heap_VALORE[fonti + 1]) errore_VALORE("StringIndexOutOfBoundsException"); else inserisciValore(heap_VALORE[fonti + 2 + pedice_VALORE], 1);
                }
                return;
            }
        }
        if (Word_SMS(proprietario_VALORE, "java/lang/StringBuilder")) {
            if (comando == 183 && Word_SMS(Nome, "<init>") && Word_SMS(formato_VALORE, "()V")) { oggetto_VALORE(sottraiOperandi(2), 4); return; }
            if (comando == 182 && Word_SMS(Nome, "toString") && Word_SMS(formato_VALORE, "()Ljava/lang/String;")) {
                int fonti = sottraiOperandi(2); if (oggetto_VALORE(fonti, 4)) inserisciValore(heap_VALORE[fonti + 2] == 0 ? host_carattere("") : heap_VALORE[fonti + 2], 2); return;
            }
            if (comando == 182 && Word_SMS(Nome, "append")) {
                int testo = 0;
                if (Word_SMS(formato_VALORE, "(I)Ljava/lang/StringBuilder;")) testo = cifra_carattere(sottraiOperandi(1));
                else if (Word_SMS(formato_VALORE, "(Z)Ljava/lang/StringBuilder;")) testo = host_carattere(sottraiOperandi(1) == 0 ? "false" : "true");
                else if (Word_SMS(formato_VALORE, "(C)Ljava/lang/StringBuilder;")) {
                    int VALORE = sottraiOperandi(1); testo = allocare_Memoria(1, 1); if (!errore) heap_VALORE[testo + 2] = VALORE & 65535;
                }
                else if (Word_SMS(formato_VALORE, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { testo = sottraiOperandi(2); if (testo == 0) testo = host_carattere("null"); }
                else { errore_VALORE("unsupported StringBuilder append"); return; }
                int fonti = sottraiOperandi(2); if (!oggetto_VALORE(fonti, 4) || !oggetto_VALORE(testo, 1)) return;
                int frontale_VALORE = heap_VALORE[fonti + 2], frontale_VALORE_durata = frontale_VALORE == 0 ? 0 : heap_VALORE[frontale_VALORE + 1], BACK_VALORE_durata = heap_VALORE[testo + 1];
                int nuovoTesto = allocare_Memoria(1, frontale_VALORE_durata + BACK_VALORE_durata); if (errore) return;
                for (int numero = 0; numero < frontale_VALORE_durata; numero++) heap_VALORE[nuovoTesto + 2 + numero] = heap_VALORE[frontale_VALORE + 2 + numero];
                for (int numero = 0; numero < BACK_VALORE_durata; numero++) heap_VALORE[nuovoTesto + 2 + frontale_VALORE_durata + numero] = heap_VALORE[testo + 2 + numero];
                heap_VALORE[fonti + 2] = nuovoTesto; inserisciValore(fonti, 2); return;
            }
        }
        int Corso_definizione = TROVA_Corso_definizione(proprietario_VALORE); if (Corso_definizione < 0 || errore) return;
        int File_INDICE = TROVA_metodo(Corso_definizione, Nome, formato_VALORE);
        if (File_INDICE < 0) {
            for (int punto_di_codice = Corso_definizione, voce_CONTA_NUMERI = 0; punto_di_codice >= 0 && voce_CONTA_NUMERI < 16; voce_CONTA_NUMERI++, punto_di_codice = padre_Corso(punto_di_codice))
                if (Word_SMS(Corso_definizione_padre[punto_di_codice], "java/lang/Thread")) { invocaIlThread(Nome, formato_VALORE, comando); return; }
            errore_VALORE("NoSuchMethodError"); return;
        }
        if (((metodo_accesso[File_INDICE] & 8) != 0) != (comando == 184)) { errore_VALORE("method static/instance mismatch"); return; }
        if (comando == 184) { if (!inizializza(metodo_proprietario[File_INDICE], frame_istruzione[frame_INDICE])) return; }
        else {
            int posizioneDiLettura = frame_Pila[frame_INDICE] - metodo_argomento_CONTA_NUMERI[File_INDICE];
            if (posizioneDiLettura < 0 || tipiDellaPilaDegliOperandi[frame_INDICE * 128 + posizioneDiLettura] != 2) { errore_VALORE("invalid method receiver"); return; }
            int oggetto_fonti = valoriDellaPilaDegliOperandi[frame_INDICE * 128 + posizioneDiLettura];
            if (!reparto_IT_valido_oggetto(oggetto_fonti)) return;
            if (heap_VALORE[oggetto_fonti] < 32 || !contieneClasse(heap_VALORE[oggetto_fonti] - 32, proprietario_VALORE)) { errore_VALORE("method receiver type mismatch"); return; }
            if (comando != 183) File_INDICE = TROVA_metodo(heap_VALORE[oggetto_fonti] - 32, Nome, formato_VALORE);
        }
        if (File_INDICE < 0 || (metodo_accesso[File_INDICE] & 0x400) != 0) { errore_VALORE("AbstractMethodError"); return; }
        int blocco_fonti = 0;
        if ((metodo_accesso[File_INDICE] & 32) != 0) {
            if (comando == 184) { int punto_di_codice = metodo_proprietario[File_INDICE]; if (Corso_blocco[punto_di_codice] == 0) Corso_blocco[punto_di_codice] = allocare_Memoria(8, 0); blocco_fonti = Corso_blocco[punto_di_codice]; }
            else blocco_fonti = valoriDellaPilaDegliOperandi[frame_INDICE * 128 + frame_Pila[frame_INDICE] - metodo_argomento_CONTA_NUMERI[File_INDICE]];
            if (!acquisisciBlocco(blocco_fonti)) { if (!errore) frame_funzione[frame_INDICE] = frame_istruzione[frame_INDICE]; return; }
        }
        invocaRoutine(File_INDICE); if (!errore) frame_blocco[frame_INDICE] = blocco_fonti;
    }
    static boolean puòMemorizzareNellArray(int array_fonti, int dati_VALORE) {
        if (dati_VALORE == 0 || elemento_di_matrice[array_fonti] == 0) return true;
        boolean operazioneRiuscita = elemento_di_matrice[array_fonti] == -1 ? (dati_VALORE > 0 && dati_VALORE < heap_chiudere_funzione && heap_VALORE[dati_VALORE] == 1) : collegamento_movimenti_oggetto(dati_VALORE, elemento_di_matrice[array_fonti]);
        if (!operazioneRiuscita && !errore) lanciaEccezione(17, "array element type mismatch");
        return operazioneRiuscita;
    }
    static int array_slot(int fonti, int pedice_VALORE, int TIPO_VALORE) {
        if (!oggetto_VALORE(fonti, TIPO_VALORE)) return 0;
        if (pedice_VALORE < 0 || pedice_VALORE >= heap_VALORE[fonti + 1]) { errore_VALORE("ArrayIndexOutOfBoundsException"); return 0; }
        return fonti + 2 + pedice_VALORE;
    }
    static void Esegui_comando() {
        int datiResidui = 500000, blocco_VALORE_652d4b53 = 100;
        while (true) {
            if (errore) { if (oggettoLanciato != 0) handle_eccezione(); if (errore || frame_INDICE < Regolari_thread * 32) break; }
            if (frame_INDICE < Regolari_thread * 32 || richiesta_di_modifica || --blocco_VALORE_652d4b53 == 0) { if (!SWITCH_thread()) break; blocco_VALORE_652d4b53 = 100; }
            if (frame_INDICE == 0 && Corso_definizione_Stato[voce_Corso_definizione] != 2 && !inizializza(voce_Corso_definizione, frame_funzione[frame_INDICE])) continue;
            if (frame_INDICE == Regolari_thread * 32 && Regolari_thread != 0 && (metodo_accesso[frame_metodo[frame_INDICE]] & 32) != 0 && frame_blocco[frame_INDICE] == 0) {
                int oggetto_fonti = thread_target[Regolari_thread]; if (!acquisisciBlocco(oggetto_fonti)) { if (errore) break; continue; } frame_blocco[frame_INDICE] = oggetto_fonti;
            }
            conteggioTemporaneo = 0;
            if (--datiResidui == 0) { errore_VALORE("instruction limit (500000)"); break; }
            int avvia = frame_funzione[frame_INDICE]; frame_istruzione[frame_INDICE] = avvia; int VALORE = leggiByteDellIstruzione();
            if (errore) break;
            if (VALORE == 0) continue;
            if (VALORE == 1) { inserisciValore(0, 2); continue; }
            if (VALORE >= 2 && VALORE <= 8) { inserisciValore(VALORE - 3, 1); continue; }
            if (VALORE == 16) { inserisciValore((byte)leggiByteDellIstruzione(), 1); continue; }
            if (VALORE == 17) { inserisciValore((short)leggiOperandoCortoDellIstruzione(), 1); continue; }
            if (VALORE == 18 || VALORE == 19) {
                int numero = metodo_proprietario[frame_metodo[frame_INDICE]] * 512 + (VALORE == 18 ? leggiByteDellIstruzione() : leggiOperandoCortoDellIstruzione());
                if (numero <= 0 || numero >= costante_tag.length) errore_VALORE("invalid ldc constant");
                else if (costante_tag[numero] == 3) inserisciValore(primoValoreDellaCostante[numero], 1);
                else if (costante_tag[numero] == 8) inserisciValore(costante_SMS(primoValoreDellaCostante[numero]), 2);
                else errore_VALORE("unsupported ldc constant");
                continue;
            }
            if (VALORE == 21 || VALORE == 25) { leggiVariabileLocale(leggiByteDellIstruzione(), VALORE == 21 ? 1 : 2); continue; }
            if (VALORE >= 26 && VALORE <= 29) { leggiVariabileLocale(VALORE - 26, 1); continue; }
            if (VALORE >= 42 && VALORE <= 45) { leggiVariabileLocale(VALORE - 42, 2); continue; }
            if (VALORE == 54 || VALORE == 58) { scrivere_locale(leggiByteDellIstruzione(), VALORE == 54 ? 1 : 2); continue; }
            if (VALORE >= 59 && VALORE <= 62) { scrivere_locale(VALORE - 59, 1); continue; }
            if (VALORE >= 75 && VALORE <= 78) { scrivere_locale(VALORE - 75, 2); continue; }
            if (VALORE == 46 || VALORE >= 50 && VALORE <= 53) {
                int voce_funzione = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2), area_CODICE = VALORE == 46 ? 2 : VALORE == 50 ? 3 : VALORE == 51 ? 20 : VALORE == 52 ? 22 : 23;
                if (VALORE == 51 && oggetto_fonti > 0 && oggetto_fonti < heap_chiudere_funzione && heap_VALORE[oggetto_fonti] == 21) area_CODICE = 21;
                int posizioneDiLettura = array_slot(oggetto_fonti, voce_funzione, area_CODICE); if (!errore) inserisciValore(heap_VALORE[posizioneDiLettura], VALORE == 50 ? 2 : 1); continue;
            }
            if (VALORE == 79 || VALORE >= 83 && VALORE <= 86) {
                int voce_fonti = sottraiOperandi(VALORE == 83 ? 2 : 1), voce_funzione = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2), area_CODICE = VALORE == 79 ? 2 : VALORE == 83 ? 3 : VALORE == 84 ? 20 : VALORE == 85 ? 22 : 23;
                if (VALORE == 84 && oggetto_fonti > 0 && oggetto_fonti < heap_chiudere_funzione && heap_VALORE[oggetto_fonti] == 21) area_CODICE = 21;
                int posizioneDiLettura = array_slot(oggetto_fonti, voce_funzione, area_CODICE);
                if (!errore && area_CODICE == 3 && !puòMemorizzareNellArray(oggetto_fonti, voce_fonti)) continue;
                if (!errore) heap_VALORE[posizioneDiLettura] = area_CODICE == 20 ? (byte)voce_fonti : area_CODICE == 21 ? voce_fonti & 1 : area_CODICE == 22 ? (char)voce_fonti : area_CODICE == 23 ? (short)voce_fonti : voce_fonti;
                continue;
            }
            if (VALORE >= 87 && VALORE <= 95) { Pila_istruzione(VALORE); continue; }
            if (VALORE == 96 || VALORE == 100 || VALORE == 104 || VALORE == 108 || VALORE == 112 || VALORE == 120
                || VALORE == 122 || VALORE == 124 || VALORE == 126 || VALORE == 128 || VALORE == 130) {
                int SECONDO_operando = sottraiOperandi(1), primoOperando = sottraiOperandi(1), risultato = 0;
                if ((VALORE == 108 || VALORE == 112) && SECONDO_operando == 0) { errore_VALORE("ArithmeticException: / by zero"); continue; }
                if (VALORE == 96) risultato = primoOperando + SECONDO_operando;
                if (VALORE == 100) risultato = primoOperando - SECONDO_operando;
                if (VALORE == 104) risultato = primoOperando * SECONDO_operando;
                if (VALORE == 108) risultato = primoOperando / SECONDO_operando;
                if (VALORE == 112) risultato = primoOperando % SECONDO_operando;
                if (VALORE == 120) risultato = primoOperando << SECONDO_operando;
                if (VALORE == 122) risultato = primoOperando >> SECONDO_operando;
                if (VALORE == 124) risultato = primoOperando >>> SECONDO_operando;
                if (VALORE == 126) risultato = primoOperando & SECONDO_operando;
                if (VALORE == 128) risultato = primoOperando | SECONDO_operando;
                if (VALORE == 130) risultato = primoOperando ^ SECONDO_operando;
                inserisciValore(risultato, 1); continue;
            }
            if (VALORE == 116) { inserisciValore(-sottraiOperandi(1), 1); continue; }
            if (VALORE == 132) {
                int locale_Scope = leggiByteDellIstruzione(), incremento_passaggio = (byte)leggiByteDellIstruzione(); leggiVariabileLocale(locale_Scope, 1); inserisciValore(sottraiOperandi(1) + incremento_passaggio, 1); scrivere_locale(locale_Scope, 1); continue;
            }
            if (VALORE >= 145 && VALORE <= 147) {
                int numero = sottraiOperandi(1); inserisciValore(VALORE == 145 ? (byte)numero : VALORE == 146 ? (char)numero : (short)numero, 1); continue;
            }
            if (VALORE >= 153 && VALORE <= 167 || VALORE == 198 || VALORE == 199) {
                int meta_VALORE = avvia + (short)leggiOperandoCortoDellIstruzione(); boolean deveProseguire = VALORE == 167;
                if (VALORE >= 153 && VALORE <= 158) {
                    int numero = sottraiOperandi(1); deveProseguire = VALORE == 153 ? numero == 0 : VALORE == 154 ? numero != 0 : VALORE == 155 ? numero < 0 : VALORE == 156 ? numero >= 0 : VALORE == 157 ? numero > 0 : numero <= 0;
                } else if (VALORE >= 159 && VALORE <= 166) {
                    int SECONDO_operando = sottraiOperandi(VALORE >= 165 ? 2 : 1), primoOperando = sottraiOperandi(VALORE >= 165 ? 2 : 1);
                    deveProseguire = VALORE == 159 || VALORE == 165 ? primoOperando == SECONDO_operando : VALORE == 160 || VALORE == 166 ? primoOperando != SECONDO_operando : VALORE == 161 ? primoOperando < SECONDO_operando : VALORE == 162 ? primoOperando >= SECONDO_operando : VALORE == 163 ? primoOperando > SECONDO_operando : primoOperando <= SECONDO_operando;
                } else if (VALORE == 198 || VALORE == 199) { int numero = sottraiOperandi(2); deveProseguire = VALORE == 198 ? numero == 0 : numero != 0; }
                if (deveProseguire) spostare_VALORE(meta_VALORE); continue;
            }
            if (VALORE == 172 || VALORE == 176 || VALORE == 177) { Reso_KR(VALORE == 172 ? 1 : VALORE == 176 ? 2 : 0); continue; }
            if (VALORE >= 178 && VALORE <= 181) { invocaCampo(leggiCostanteDellIstruzione(), VALORE, avvia); continue; }
            if (VALORE >= 182 && VALORE <= 185) {
                int valoreCodificato = leggiCostanteDellIstruzione();
                if (VALORE == 185) { int totale_CONTA_NUMERI = leggiByteDellIstruzione(); if (totale_CONTA_NUMERI == 0 || leggiByteDellIstruzione() != 0) { errore_VALORE("invalid invokeinterface operands"); continue; } }
                Chiama_metodo(valoreCodificato, VALORE); continue;
            }
            if (VALORE == 187) { nuovoOggetto(nome_della_classe_SMS(leggiCostanteDellIstruzione()), avvia); continue; }
            if (VALORE == 188 || VALORE == 189) {
                int area_CODICE = 3, componente = 0;
                if (VALORE == 188) { int datiTemporanei = leggiByteDellIstruzione(); area_CODICE = datiTemporanei == 10 ? 2 : datiTemporanei == 8 ? 20 : datiTemporanei == 4 ? 21 : datiTemporanei == 5 ? 22 : datiTemporanei == 9 ? 23 : 0; }
                else componente = nome_della_classe_SMS(leggiCostanteDellIstruzione());
                if (area_CODICE == 0) { errore_VALORE("unsupported primitive array type"); continue; }
                int valido_durata = sottraiOperandi(1), oggetto_fonti = allocare_Memoria(area_CODICE, valido_durata); if (!errore) elemento_di_matrice[oggetto_fonti] = componente; inserisciValore(oggetto_fonti, 2); continue;
            }
            if (VALORE == 190) {
                int oggetto_fonti = sottraiOperandi(2);
                if (reparto_IT_valido_oggetto(oggetto_fonti)) { int Confronto_funzione = heap_VALORE[oggetto_fonti]; if (Confronto_funzione != 2 && Confronto_funzione != 3 && (Confronto_funzione < 20 || Confronto_funzione > 23)) errore_VALORE("not an array"); else inserisciValore(heap_VALORE[oggetto_fonti + 1], 1); }
                continue;
            }
            if (VALORE == 191) {
                int oggetto_fonti = sottraiOperandi(2); if (reparto_IT_valido_oggetto(oggetto_fonti)) { if (heap_VALORE[oggetto_fonti] != 9) errore_VALORE("athrow requires supported Throwable"); else { oggettoLanciato = oggetto_fonti; errore = true; } }
                continue;
            }
            if (VALORE == 192 || VALORE == 193) {
                int nome_costante = nome_della_classe_SMS(leggiCostanteDellIstruzione()), oggetto_fonti = sottraiOperandi(2); boolean match = collegamento_movimenti_oggetto(oggetto_fonti, nome_costante);
                if (VALORE == 193) inserisciValore(oggetto_fonti != 0 && match ? 1 : 0, 1);
                else { if (!match && !errore) errore_VALORE("ClassCastException"); inserisciValore(oggetto_fonti, 2); }
                continue;
            }
            if (VALORE == 170 || VALORE == 171) {
                int posizioneDiLettura = avvia + 1, File_INDICE = frame_metodo[frame_INDICE], tasto_fonti = sottraiOperandi(1);
                while ((posizioneDiLettura - metodo_START[File_INDICE]) % 4 != 0) posizioneDiLettura++;
                int target_e_mail = funzione_intero(posizioneDiLettura);
                if (VALORE == 170) { int valoreBasso = funzione_intero(posizioneDiLettura + 4), valoreAlto = funzione_intero(posizioneDiLettura + 8); if (tasto_fonti >= valoreBasso && tasto_fonti <= valoreAlto) target_e_mail = funzione_intero(posizioneDiLettura + 12 + (tasto_fonti - valoreBasso) * 4); }
                else { int totale_CONTA_NUMERI = funzione_intero(posizioneDiLettura + 4); for (int Loop_INDICE = 0; Loop_INDICE < totale_CONTA_NUMERI; Loop_INDICE++) if (funzione_intero(posizioneDiLettura + 8 + Loop_INDICE * 8) == tasto_fonti) target_e_mail = funzione_intero(posizioneDiLettura + 12 + Loop_INDICE * 8); }
                spostare_VALORE(avvia + target_e_mail); continue;
            }
            if (VALORE == 200) { spostare_VALORE(avvia + funzione_intero(avvia + 1)); continue; }
            if (VALORE == 194 || VALORE == 195) {
                int oggetto_fonti = sottraiOperandi(2);
                if (VALORE == 195) release_blocco(oggetto_fonti);
                else if (!acquisisciBlocco(oggetto_fonti) && !errore) { inserisciValore(oggetto_fonti, 2); frame_funzione[frame_INDICE] = avvia; }
                continue;
            }
            if (VALORE == 196) {
                int comando_CODICE = leggiByteDellIstruzione(), voce_funzione = leggiOperandoCortoDellIstruzione();
                if (comando_CODICE == 21 || comando_CODICE == 25) leggiVariabileLocale(voce_funzione, comando_CODICE == 21 ? 1 : 2);
                else if (comando_CODICE == 54 || comando_CODICE == 58) scrivere_locale(voce_funzione, comando_CODICE == 54 ? 1 : 2);
                else if (comando_CODICE == 132) { int DELTA_VALORE = (short)leggiOperandoCortoDellIstruzione(); leggiVariabileLocale(voce_funzione, 1); inserisciValore(sottraiOperandi(1) + DELTA_VALORE, 1); scrivere_locale(voce_funzione, 1); }
                else errore_VALORE("unsupported wide opcode");
                continue;
            }
            errore_VALORE("unsupported bytecode");
        }
    }
    static int TROVA_Corso_definizione(int Nome) {
        for (int Loop_INDICE = 0; Loop_INDICE < Corso_definizione_CONTA_NUMERI; Loop_INDICE++) if (Corso_definizione_nome[Loop_INDICE] != 0 && collegamento_movimenti_Word(Corso_definizione_nome[Loop_INDICE], Nome)) return Loop_INDICE;
        return carico_Corso_definizione(costante_SMS(Nome));
    }
    static int carico_Corso_definizione(int nome_stringa) {
        if (!oggetto_VALORE(nome_stringa, 1)) return -1;
        int durata_VALORE = heap_VALORE[nome_stringa + 1];
        if (durata_VALORE < 1 || durata_VALORE > 505 || Corso_definizione_CONTA_NUMERI == 16) { errore_VALORE("class name/count limit"); return -1; }
        for (int Loop_INDICE = 0; Loop_INDICE < durata_VALORE; Loop_INDICE++) { int punto_di_codice = heap_VALORE[nome_stringa + 2 + Loop_INDICE]; nome_file_SMS[Loop_INDICE] = punto_di_codice == '/' ? '.' : punto_di_codice; }
        nome_file_SMS[durata_VALORE] = '.'; nome_file_SMS[durata_VALORE + 1] = 'c'; nome_file_SMS[durata_VALORE + 2] = 'l'; nome_file_SMS[durata_VALORE + 3] = 'a'; nome_file_SMS[durata_VALORE + 4] = 's'; nome_file_SMS[durata_VALORE + 5] = 's'; nome_file_SMS[durata_VALORE + 6] = 0;
        int Dimensione = spazio_utente.leggiFile(nome_file_SMS, file_temporaneo);
        if (Dimensione < 0) { errore_VALORE("ClassNotFoundException"); return -1; }
        int Corso_definizione = Corso_definizione_CONTA_NUMERI++; Corso_definizione_ridimensionare[Corso_definizione] = Dimensione;
        for (int Loop_INDICE = 0; Loop_INDICE < Dimensione; Loop_INDICE++) file[Corso_definizione * 16384 + Loop_INDICE] = file_temporaneo[Loop_INDICE];
        leggiClasse(Corso_definizione); if (errore) return -1;
        int effettivo_dati = costante_SMS(Corso_definizione_nome[Corso_definizione]);
        if (!testi_uguali(effettivo_dati, nome_stringa, true)) { errore_VALORE("class name does not match file"); return -1; }
        int padre_VALORE = Corso_definizione_padre[Corso_definizione];
        if (padre_VALORE != 0 && !Word_SMS(padre_VALORE, "java/lang/Object") && !Word_SMS(padre_VALORE, "java/lang/Thread")) {
            // 한 번 등록한 클래스를 retry_VALORE 적재하지 않지만 상속 고리는 명시적으로 거부한다.
            int valoreDellaCima = TROVA_Corso_definizione(padre_VALORE);
            if (errore || valoreDellaCima < 0) return -1;
            int posizioneDiLettura = valoreDellaCima, area_CONTA_NUMERI = 0;
            while (posizioneDiLettura >= 0 && area_CONTA_NUMERI++ < 16) {
                if (posizioneDiLettura == Corso_definizione) { errore_VALORE("cyclic inheritance"); return -1; }
                posizioneDiLettura = padre_Corso(posizioneDiLettura);
            }
            int scostamentoIniziale = Corso_slot_CONTA_NUMERI[valoreDellaCima];
            for (int File_INDICE = 0; File_INDICE < slot_CONTA_NUMERI; File_INDICE++) if (slot_proprietario[File_INDICE] == Corso_definizione && (slot_Autorizzazioni[File_INDICE] & 8) == 0) slot_funzione[File_INDICE] += scostamentoIniziale;
            Corso_slot_CONTA_NUMERI[Corso_definizione] += scostamentoIniziale;
        }
        return Corso_definizione;
    }
    static int padre_Corso(int Corso_definizione) {
        int Nome = Corso_definizione_padre[Corso_definizione];
        for (int Loop_INDICE = 0; Loop_INDICE < Corso_definizione_CONTA_NUMERI; Loop_INDICE++) if (Nome != 0 && Corso_definizione_nome[Loop_INDICE] != 0 && collegamento_movimenti_Word(Corso_definizione_nome[Loop_INDICE], Nome)) return Loop_INDICE;
        return -1;
    }
    static int TROVA_metodo(int Corso_definizione, int Nome, int formato_VALORE) {
        for (int valoreDellaProfondità = 0; Corso_definizione >= 0 && valoreDellaProfondità < 16; valoreDellaProfondità++, Corso_definizione = padre_Corso(Corso_definizione)) {
            for (int Loop_INDICE = 0; Loop_INDICE < metodo_CONTA_NUMERI; Loop_INDICE++) if (metodo_proprietario[Loop_INDICE] == Corso_definizione && collegamento_movimenti_Word(metodo_nome_SMS[Loop_INDICE], Nome) && collegamento_movimenti_Word(metodo_TIPO[Loop_INDICE], formato_VALORE)) return Loop_INDICE;
        }
        return -1;
    }
    static int nome_metodo(int Corso_definizione, String Nome, String formato_VALORE) {
        for (int valoreDellaProfondità = 0; Corso_definizione >= 0 && valoreDellaProfondità < 16; valoreDellaProfondità++, Corso_definizione = padre_Corso(Corso_definizione))
            for (int Loop_INDICE = 0; Loop_INDICE < metodo_CONTA_NUMERI; Loop_INDICE++) if (metodo_proprietario[Loop_INDICE] == Corso_definizione && Word_SMS(metodo_nome_SMS[Loop_INDICE], Nome) && Word_SMS(metodo_TIPO[Loop_INDICE], formato_VALORE)) return Loop_INDICE;
        return -1;
    }
    static int TIPO_Kind(int Nome) { return file[primoValoreDellaCostante[Nome]] == 'L' || file[primoValoreDellaCostante[Nome]] == '[' ? 2 : 1; }
    static boolean inizializza(int Corso_definizione, int comando_START) {
        if (Corso_definizione < 0 || errore) return false;
        if (Corso_definizione_Stato[Corso_definizione] == 3) { errore_VALORE("NoClassDefFoundError: initialization failed"); return false; }
        if (Corso_definizione_Stato[Corso_definizione] == 1 && Corso_thread[Corso_definizione] != Regolari_thread) { frame_funzione[frame_INDICE] = comando_START; richiesta_di_modifica = true; return false; }
        if (Corso_definizione_Stato[Corso_definizione] != 0) return true;
        int valoreDellaCima = padre_Corso(Corso_definizione);
        if (valoreDellaCima >= 0 && !inizializza(valoreDellaCima, comando_START)) return false;
        Corso_definizione_Stato[Corso_definizione] = 1; Corso_thread[Corso_definizione] = Regolari_thread;
        if (inizializzare_Corso_definizione[Corso_definizione] != 0) {
            frame_funzione[frame_INDICE] = comando_START;
            invocaRoutine(inizializzare_Corso_definizione[Corso_definizione] - 1); if (!errore) inizializzare_frame[frame_INDICE] = Corso_definizione + 1;
            return false;
        }
        Corso_definizione_Stato[Corso_definizione] = 2; return true;
    }
    static void invocaCampo(int INDICE, int comando, int avvia) {
        if (!assegno_costante(INDICE, 9)) return;
        int proprietario_VALORE = nome_della_classe_SMS(primoValoreDellaCostante[INDICE]), Nome = fonti_nome(costante_SECONDO_VALORE[INDICE]), formato_VALORE = tipo_riferimento(costante_SECONDO_VALORE[INDICE]);
        if (Word_SMS(proprietario_VALORE, "java/lang/System") && (Word_SMS(Nome, "out") || Word_SMS(Nome, "err")) && Word_SMS(formato_VALORE, "Ljava/io/PrintStream;") && comando == 178) { inserisciValore(-1, 2); return; }
        int Corso_definizione = TROVA_Corso_definizione(proprietario_VALORE); if (Corso_definizione < 0 || errore) return;
        int valoreTrovato = -1;
        for (int posizioneDiLettura = Corso_definizione, valoreDellaProfondità = 0; posizioneDiLettura >= 0 && valoreDellaProfondità < 16 && valoreTrovato < 0; valoreDellaProfondità++, posizioneDiLettura = padre_Corso(posizioneDiLettura))
            for (int File_INDICE = 0; File_INDICE < slot_CONTA_NUMERI; File_INDICE++) if (slot_proprietario[File_INDICE] == posizioneDiLettura && collegamento_movimenti_Word(slot_nome[File_INDICE], Nome) && collegamento_movimenti_Word(slot_TIPO[File_INDICE], formato_VALORE)) valoreTrovato = File_INDICE;
        if (valoreTrovato < 0) { errore_VALORE("NoSuchFieldError"); return; }
        boolean statico_VALORE = comando == 178 || comando == 179;
        if (statico_VALORE != ((slot_Autorizzazioni[valoreTrovato] & 8) != 0)) { errore_VALORE("field static/instance mismatch"); return; }
        if (statico_VALORE && !inizializza(slot_proprietario[valoreTrovato], avvia)) return;
        int TIPO_VALORE = TIPO_Kind(formato_VALORE), VALORE = 0;
        if (comando == 179 || comando == 181) VALORE = sottraiOperandi(TIPO_VALORE);
        if (statico_VALORE) { if (comando == 178) inserisciValore(slot_dati[valoreTrovato], TIPO_VALORE); else if (!errore) slot_dati[valoreTrovato] = VALORE; return; }
        int oggetto_fonti = sottraiOperandi(2);
        if (!reparto_IT_valido_oggetto(oggetto_fonti)) return;
        if (heap_VALORE[oggetto_fonti] < 32 || !contieneClasse(heap_VALORE[oggetto_fonti] - 32, proprietario_VALORE)) { errore_VALORE("field receiver type mismatch"); return; }
        int posizioneConservata = oggetto_fonti + 2 + slot_funzione[valoreTrovato];
        if (comando == 180) inserisciValore(heap_VALORE[posizioneConservata], TIPO_VALORE);
        else if (!errore) { heap_VALORE[posizioneConservata] = VALORE; heap_fonti[posizioneConservata] = TIPO_VALORE == 2 ? 1 : 0; }
    }
    static boolean contieneClasse(int Corso_definizione, int Nome) {
        for (int profonditàAttuale = 0; Corso_definizione >= 0 && profonditàAttuale < 16; profonditàAttuale++, Corso_definizione = padre_Corso(Corso_definizione)) {
            if (collegamento_movimenti_Word(Corso_definizione_nome[Corso_definizione], Nome) || (Corso_definizione_padre[Corso_definizione] != 0 && collegamento_movimenti_Word(Corso_definizione_padre[Corso_definizione], Nome))) return true;
            for (int inner_funzione = 0; inner_funzione < Corso_interfaccia_CONTA_NUMERI[Corso_definizione]; inner_funzione++) if (collegamento_movimenti_Word(Corso_interfaccia[Corso_definizione * 16 + inner_funzione], Nome)) return true;
        }
        return false;
    }
    static boolean testi_uguali(int primiDati, int byte_dati, boolean percorso) {
        if (primiDati == byte_dati) return true;
        if (primiDati <= 0 || byte_dati <= 0 || heap_VALORE[primiDati] != 1 || heap_VALORE[byte_dati] != 1 || heap_VALORE[primiDati + 1] != heap_VALORE[byte_dati + 1]) return false;
        for (int Loop_INDICE = 0; Loop_INDICE < heap_VALORE[primiDati + 1]; Loop_INDICE++) {
            int coordinata_x = heap_VALORE[primiDati + 2 + Loop_INDICE], Y_coordinata = heap_VALORE[byte_dati + 2 + Loop_INDICE];
            if (percorso) { if (coordinata_x == '.') coordinata_x = '/'; if (Y_coordinata == '.') Y_coordinata = '/'; }
            if (coordinata_x != Y_coordinata) return false;
        }
        return true;
    }
    static boolean reparto_IT_valido_oggetto(int oggetto_fonti) {
        if (oggetto_fonti == 0) { errore_VALORE("NullPointerException"); return false; }
        if (oggetto_fonti < 1 || oggetto_fonti >= heap_chiudere_funzione || larghezzaDellaMemoriaDinamica[oggetto_fonti] < 2 || heap_VALORE[oggetto_fonti] == 0) { errore_VALORE("invalid object reference"); return false; }
        return true;
    }
    static void proteggere_VALORE(int oggetto_fonti) {
        if (oggetto_fonti > 0 && oggetto_fonti < heap_chiudere_funzione && larghezzaDellaMemoriaDinamica[oggetto_fonti] >= 2 && conteggioTemporaneo < riferimentoTemporaneo.length) riferimentoTemporaneo[conteggioTemporaneo++] = oggetto_fonti;
    }
    static void mostrare_VALORE(int oggetto_fonti) {
        if (oggetto_fonti > 0 && oggetto_fonti < heap_chiudere_funzione && larghezzaDellaMemoriaDinamica[oggetto_fonti] >= 2 && heap_VALORE[oggetto_fonti] != 0 && indicatoreDellaMemoriaDinamica[oggetto_fonti] == 0) {
            indicatoreDellaMemoriaDinamica[oggetto_fonti] = 1; attendiSchermo[display_CONTA_NUMERI++] = oggetto_fonti;
        }
    }
    static void recuperaMemoria() {
        display_CONTA_NUMERI = 0; album_CONTA_NUMERI++;
        for (int assegno_funzione = 1; assegno_funzione < heap_chiudere_funzione; assegno_funzione += larghezzaDellaMemoriaDinamica[assegno_funzione]) indicatoreDellaMemoriaDinamica[assegno_funzione] = 0;
        for (int Loop_INDICE = 0; Loop_INDICE < stringa_fonti.length; Loop_INDICE++) mostrare_VALORE(stringa_fonti[Loop_INDICE]);
        for (int Loop_INDICE = 0; Loop_INDICE < slot_CONTA_NUMERI; Loop_INDICE++) if ((slot_Autorizzazioni[Loop_INDICE] & 8) != 0 && TIPO_Kind(slot_TIPO[Loop_INDICE]) == 2) mostrare_VALORE(slot_dati[Loop_INDICE]);
        for (int datiTemporanei = 0; datiTemporanei < Conteggio_dei_thread; datiTemporanei++) {
            mostrare_VALORE(thread_oggetto[datiTemporanei]); mostrare_VALORE(thread_target[datiTemporanei]);
            int posizioneDellaCima = datiTemporanei == Regolari_thread ? frame_INDICE : thread_frame[datiTemporanei];
            for (int File_INDICE = datiTemporanei * 32; File_INDICE <= posizioneDellaCima; File_INDICE++) {
                for (int inner_funzione = 0; inner_funzione < variabiliLocaliDelMetodo[frame_metodo[File_INDICE]]; inner_funzione++) if (locale_TIPO[File_INDICE * 128 + inner_funzione] == 2) mostrare_VALORE(locale_VALORE[File_INDICE * 128 + inner_funzione]);
                for (int inner_funzione = 0; inner_funzione < frame_Pila[File_INDICE]; inner_funzione++) if (tipiDellaPilaDegliOperandi[File_INDICE * 128 + inner_funzione] == 2) mostrare_VALORE(valoriDellaPilaDegliOperandi[File_INDICE * 128 + inner_funzione]);
            }
        }
        for (int Loop_INDICE = 0; Loop_INDICE < schermata_fonti.length; Loop_INDICE++) mostrare_VALORE(schermata_fonti[Loop_INDICE]);
        for (int Loop_INDICE = 0; Loop_INDICE < conteggioSuccessivo; Loop_INDICE++) mostrare_VALORE(pianificaPerDopo[Loop_INDICE]);
        for (int Loop_INDICE = 0; Loop_INDICE < Store_intero.length; Loop_INDICE++) mostrare_VALORE(Store_intero[Loop_INDICE]);
        for (int Loop_INDICE = 0; Loop_INDICE < Corso_definizione_CONTA_NUMERI; Loop_INDICE++) mostrare_VALORE(Corso_blocco[Loop_INDICE]);
        for (int assegno_funzione = 1; assegno_funzione < heap_chiudere_funzione; assegno_funzione += larghezzaDellaMemoriaDinamica[assegno_funzione]) if (profonditàDelBlocco[assegno_funzione] > 0) mostrare_VALORE(assegno_funzione);
        mostrare_VALORE(oggettoLanciato);
        for (int Loop_INDICE = 0; Loop_INDICE < conteggioTemporaneo; Loop_INDICE++) mostrare_VALORE(riferimentoTemporaneo[Loop_INDICE]);
        while (display_CONTA_NUMERI > 0) {
            int oggetto_fonti = attendiSchermo[--display_CONTA_NUMERI], area_CODICE = heap_VALORE[oggetto_fonti];
            for (int Loop_INDICE = oggetto_fonti + 2; Loop_INDICE < oggetto_fonti + larghezzaDellaMemoriaDinamica[oggetto_fonti]; Loop_INDICE++) if (area_CODICE == 3 || area_CODICE == 4 || heap_fonti[Loop_INDICE] != 0) mostrare_VALORE(heap_VALORE[Loop_INDICE]);
        }
        for (int assegno_funzione = 1; assegno_funzione < heap_chiudere_funzione; assegno_funzione += larghezzaDellaMemoriaDinamica[assegno_funzione]) if (indicatoreDellaMemoriaDinamica[assegno_funzione] == 0) heap_VALORE[assegno_funzione] = 0;
        for (int assegno_funzione = 1; assegno_funzione < heap_chiudere_funzione; assegno_funzione += larghezzaDellaMemoriaDinamica[assegno_funzione]) if (heap_VALORE[assegno_funzione] == 0) {
            while (assegno_funzione + larghezzaDellaMemoriaDinamica[assegno_funzione] < heap_chiudere_funzione && heap_VALORE[assegno_funzione + larghezzaDellaMemoriaDinamica[assegno_funzione]] == 0) { int Avanti_funzione = assegno_funzione + larghezzaDellaMemoriaDinamica[assegno_funzione]; larghezzaDellaMemoriaDinamica[assegno_funzione] += larghezzaDellaMemoriaDinamica[Avanti_funzione]; larghezzaDellaMemoriaDinamica[Avanti_funzione] = 0; }
            if (assegno_funzione + larghezzaDellaMemoriaDinamica[assegno_funzione] == heap_chiudere_funzione) { heap_chiudere_funzione = assegno_funzione; break; }
        }
    }
    static int nuovaMemoria(int Kind_VALORE, int durata_VALORE) {
        if (durata_VALORE < 0) { errore_VALORE("NegativeArraySizeException"); return 0; }
        if (durata_VALORE > heap_VALORE.length - 3) { errore_VALORE("object heap exhausted"); return 0; }
        int quantitàNecessaria = durata_VALORE + 2, oggetto_fonti = 0;
        if (quantitàNecessaria <= heap_VALORE.length - heap_chiudere_funzione) { oggetto_fonti = heap_chiudere_funzione; heap_chiudere_funzione += quantitàNecessaria; }
        else {
            recuperaMemoria();
            for (int posizioneDiLettura = 1; posizioneDiLettura < heap_chiudere_funzione; posizioneDiLettura += larghezzaDellaMemoriaDinamica[posizioneDiLettura]) if (heap_VALORE[posizioneDiLettura] == 0 && larghezzaDellaMemoriaDinamica[posizioneDiLettura] >= quantitàNecessaria) { oggetto_fonti = posizioneDiLettura; break; }
            if (oggetto_fonti != 0) {
                int lunghezzaRimanente = larghezzaDellaMemoriaDinamica[oggetto_fonti] - quantitàNecessaria;
                if (lunghezzaRimanente >= 2) { larghezzaDellaMemoriaDinamica[oggetto_fonti + quantitàNecessaria] = lunghezzaRimanente; heap_VALORE[oggetto_fonti + quantitàNecessaria] = 0; }
                else quantitàNecessaria += lunghezzaRimanente;
            } else if (quantitàNecessaria <= heap_VALORE.length - heap_chiudere_funzione) { oggetto_fonti = heap_chiudere_funzione; heap_chiudere_funzione += quantitàNecessaria; }
        }
        if (oggetto_fonti == 0) { errore_VALORE("object heap exhausted"); return 0; }
        for (int Loop_INDICE = 0; Loop_INDICE < quantitàNecessaria; Loop_INDICE++) { heap_VALORE[oggetto_fonti + Loop_INDICE] = 0; heap_fonti[oggetto_fonti + Loop_INDICE] = 0; larghezzaDellaMemoriaDinamica[oggetto_fonti + Loop_INDICE] = 0; }
        elemento_di_matrice[oggetto_fonti] = 0;
        larghezzaDellaMemoriaDinamica[oggetto_fonti] = quantitàNecessaria; heap_VALORE[oggetto_fonti] = Kind_VALORE; heap_VALORE[oggetto_fonti + 1] = durata_VALORE; proteggere_VALORE(oggetto_fonti); return oggetto_fonti;
    }
    static int eccezione_Corso(String nome_costante) {
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/Throwable")) return 1;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/Exception")) return 2;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/RuntimeException")) return 3;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/ArithmeticException")) return 4;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/NullPointerException")) return 5;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/IndexOutOfBoundsException")) return 6;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/ArrayIndexOutOfBoundsException")) return 7;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/StringIndexOutOfBoundsException")) return 8;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/IllegalArgumentException")) return 9;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/NumberFormatException")) return 10;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/io/IOException")) return 11;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/io/FileNotFoundException")) return 12;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/IllegalStateException")) return 13;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/ClassCastException")) return 14;
        if (StrumentiJava.testoDiUguaglianza(nome_costante, "java/lang/NegativeArraySizeException")) return 15;
        return 0;
    }
    static int eccezione_costante(int Nome) {
        for (int Loop_INDICE = 1; Loop_INDICE <= 41; Loop_INDICE++) if (Word_SMS(Nome, eccezione_nome(Loop_INDICE))) return Loop_INDICE;
        return 0;
    }
    static String eccezione_nome(int account_VALORE) {
        if (account_VALORE == 40) return "java/lang/InterruptedException";
        if (account_VALORE == 41) return "Italiano/nativo/EccezioneDiAttesaInterrotta";
        if (account_VALORE == 39) return "java/net/SocketException";
        if (account_VALORE == 20) return "Italiano/nativo/eccezione";
        if (account_VALORE == 21) return "Italiano/nativo/esecuzione_eccezione";
        if (account_VALORE == 22) return "Italiano/nativo/I_O_eccezione";
        if (account_VALORE == 23) return "Italiano/nativo/aspetta_TIMEOUT_eccezione";
        if (account_VALORE == 24) return "Italiano/nativo/e_mail_CERCA_eccezione";
        if (account_VALORE == 25) return "Italiano/nativo/EccezioneFileMancante";
        if (account_VALORE == 26) return "Italiano/nativo/comunicazione_eccezione";
        if (account_VALORE == 27) return "Italiano/nativo/non_valida_argomento_eccezione";
        if (account_VALORE == 28) return "Italiano/nativo/numero_formato_errore";
        if (account_VALORE == 29) return "Italiano/nativo/EccezioneDiIntervallo";
        if (account_VALORE == 30) return "Italiano/nativo/EccezioneIndiceVettore";
        if (account_VALORE == 31) return "Italiano/nativo/EccezioneIndiceStringa";
        if (account_VALORE == 32) return "Italiano/nativo/riferimento_Null_eccezione";
        if (account_VALORE == 33) return "Italiano/nativo/aritmetico_errore";
        if (account_VALORE == 34) return "Italiano/nativo/Stato_eccezione";
        if (account_VALORE == 35) return "Italiano/nativo/TIPO_cast_eccezione";
        if (account_VALORE == 36) return "Italiano/nativo/negativo_array_ridimensionare_errore";
        if (account_VALORE == 37) return "Italiano/nativo/array_Store_errore";
        if (account_VALORE == 38) return "Italiano/nativo/thread_Stato_eccezione";
        if (account_VALORE == 1) return "java/lang/Throwable"; if (account_VALORE == 2) return "java/lang/Exception";
        if (account_VALORE == 3) return "java/lang/RuntimeException"; if (account_VALORE == 4) return "java/lang/ArithmeticException";
        if (account_VALORE == 5) return "java/lang/NullPointerException"; if (account_VALORE == 6) return "java/lang/IndexOutOfBoundsException";
        if (account_VALORE == 7) return "java/lang/ArrayIndexOutOfBoundsException"; if (account_VALORE == 8) return "java/lang/StringIndexOutOfBoundsException";
        if (account_VALORE == 9) return "java/lang/IllegalArgumentException"; if (account_VALORE == 10) return "java/lang/NumberFormatException";
        if (account_VALORE == 11) return "java/io/IOException"; if (account_VALORE == 12) return "java/io/FileNotFoundException";
        if (account_VALORE == 17) return "java/lang/ArrayStoreException";
        if (account_VALORE == 18) return "java/net/UnknownHostException";
        if (account_VALORE == 19) return "java/net/SocketTimeoutException";
        if (account_VALORE == 16) return "java/lang/IllegalThreadStateException";
        if (account_VALORE == 13) return "java/lang/IllegalStateException"; if (account_VALORE == 14) return "java/lang/ClassCastException";
        return "java/lang/NegativeArraySizeException";
    }
    static int eccezione_padre(int account_VALORE) {
        if (account_VALORE == 40) return 2;
        if (account_VALORE == 41) return 40;
        if (account_VALORE == 39) return 11;
        if (account_VALORE == 1) return 0;
        if (account_VALORE == 2) return 1;
        if (account_VALORE == 3) return 2;
        if (account_VALORE == 4) return 3;
        if (account_VALORE == 5) return 3;
        if (account_VALORE == 6) return 3;
        if (account_VALORE == 7) return 6;
        if (account_VALORE == 8) return 6;
        if (account_VALORE == 9) return 3;
        if (account_VALORE == 10) return 9;
        if (account_VALORE == 11) return 2;
        if (account_VALORE == 12) return 11;
        if (account_VALORE == 13) return 3;
        if (account_VALORE == 14) return 3;
        if (account_VALORE == 15) return 3;
        if (account_VALORE == 16) return 9;
        if (account_VALORE == 17) return 3;
        if (account_VALORE == 18) return 11;
        if (account_VALORE == 19) return 11;
        if (account_VALORE == 20) return 2;
        if (account_VALORE == 21) return 3;
        if (account_VALORE == 22) return 11;
        if (account_VALORE == 23) return 22;
        if (account_VALORE == 24) return 22;
        if (account_VALORE == 25) return 22;
        if (account_VALORE == 26) return 22;
        if (account_VALORE == 27) return 9;
        if (account_VALORE == 28) return 27;
        if (account_VALORE == 29) return 6;
        if (account_VALORE == 30) return 29;
        if (account_VALORE == 31) return 29;
        if (account_VALORE == 32) return 5;
        if (account_VALORE == 33) return 4;
        if (account_VALORE == 34) return 13;
        if (account_VALORE == 35) return 14;
        if (account_VALORE == 36) return 15;
        if (account_VALORE == 37) return 17;
        if (account_VALORE == 38) return 16;
        return 0;
    }
    static boolean contieneEccezione(int valore_effettivo, int valoreDesiderato) {
        for (int valoreDellaProfondità = 0; valore_effettivo != 0 && valoreDellaProfondità < 16; valoreDellaProfondità++, valore_effettivo = eccezione_padre(valore_effettivo))
            if (valore_effettivo == valoreDesiderato) return true;
        return false;
    }
    static void lanciaEccezione(int account_VALORE, String README_fonti) {
        int oggetto_fonti = nuovaMemoria(9, 2); if (errore) return;
        heap_VALORE[oggetto_fonti + 2] = account_VALORE; heap_VALORE[oggetto_fonti + 3] = host_carattere(README_fonti); heap_fonti[oggetto_fonti + 3] = 1;
        oggettoLanciato = oggetto_fonti; errore = true;
    }
    static boolean collegamento_movimenti_oggetto(int oggetto_fonti, int Nome) {
        if (oggetto_fonti == 0) return true;
        if (!reparto_IT_valido_oggetto(oggetto_fonti)) return false;
        int area_CODICE = heap_VALORE[oggetto_fonti];
        if (Word_SMS(Nome, "java/lang/Object")) return true;
        if (area_CODICE >= 32) return contieneClasse(area_CODICE - 32, Nome);
        if (area_CODICE == 9) { int target_e_mail = eccezione_costante(Nome); return target_e_mail != 0 && contieneEccezione(heap_VALORE[oggetto_fonti + 2], target_e_mail); }
        if (area_CODICE == 1) return Word_SMS(Nome, "java/lang/String") || Word_SMS(Nome, "java/lang/CharSequence");
        if (area_CODICE == 4) return Word_SMS(Nome, "java/lang/StringBuilder") || Word_SMS(Nome, "java/lang/CharSequence");
        if (area_CODICE == 10) return Word_SMS(Nome, "java/util/ArrayList") || Word_SMS(Nome, "java/util/List");
        if (area_CODICE == 11) return Word_SMS(Nome, "java/util/HashMap") || Word_SMS(Nome, "java/util/Map");
        if (area_CODICE == 12) return Word_SMS(Nome, "java/lang/Integer") || Word_SMS(Nome, "java/lang/Number");
        if (area_CODICE >= 24 && area_CODICE <= 28 && heap_VALORE[oggetto_fonti + 13] != 0) return classeDelloSchermoCoreano(Nome) == area_CODICE || Word_SMS(Nome, "Italiano/nativo/schermata_elemento");
        if (area_CODICE >= 24 && area_CODICE <= 28) return (classeDelloSchermoCoreano(Nome) == 0 && schermata_Corso(Nome) == area_CODICE) || Word_SMS(Nome, "java/awt/Component") || Word_SMS(Nome, "java/awt/Container") || Word_SMS(Nome, "javax/swing/JComponent");
        if (area_CODICE == 29) return Word_SMS(Nome, heap_VALORE[oggetto_fonti + 3] != 0 ? "Italiano/nativo/Action_informativa" : "java/awt/event/ActionEvent");
        if (area_CODICE == 30) return Word_SMS(Nome, "java/awt/FlowLayout") || Word_SMS(Nome, "java/awt/LayoutManager");
        if (area_CODICE == 17) return Word_SMS(Nome, "java/net/Socket");
        if (area_CODICE == 18) return Word_SMS(Nome, "java/net/ServerSocket");
        if (area_CODICE == 19) return Word_SMS(Nome, heap_VALORE[oggetto_fonti + 3] == 0 ? "java/io/InputStream" : "java/io/OutputStream");
        if (area_CODICE == 14) return Word_SMS(Nome, "java/net/InetAddress");
        if (area_CODICE == 15) return Word_SMS(Nome, "java/net/DatagramSocket");
        if (area_CODICE == 16) return Word_SMS(Nome, "java/net/DatagramPacket");
        if (area_CODICE == 13) return Word_SMS(Nome, heap_VALORE[oggetto_fonti + 3] != 0 ? "Italiano/nativo/esecutoreAsincrono" : "java/lang/Thread");
        if (area_CODICE == 2) return Word_SMS(Nome, "[I"); if (area_CODICE == 20) return Word_SMS(Nome, "[B"); if (area_CODICE == 21) return Word_SMS(Nome, "[Z");
        if (area_CODICE == 22) return Word_SMS(Nome, "[C"); if (area_CODICE == 23) return Word_SMS(Nome, "[S");
        if (area_CODICE != 3) return false;
        if (Word_SMS(Nome, "[Ljava/lang/Object;")) return true;
        int componente = elemento_di_matrice[oggetto_fonti];
        if (componente == -1) return Word_SMS(Nome, "[Ljava/lang/String;") || Word_SMS(Nome, "[Ljava/lang/CharSequence;");
        if (componente == 0) return false;
        if (confrontaClassiDiArray(componente, Nome)) return true;
        if ((Word_SMS(componente, "java/lang/String") || Word_SMS(componente, "java/lang/StringBuilder")) && Word_SMS(Nome, "[Ljava/lang/CharSequence;")) return true;
        for (int Loop_INDICE = 0; Loop_INDICE < Corso_definizione_CONTA_NUMERI; Loop_INDICE++) if (collegamento_movimenti_Word(Corso_definizione_nome[Loop_INDICE], componente)) {
            for (int punto_di_codice = Loop_INDICE, profonditàAttuale = 0; punto_di_codice >= 0 && profonditàAttuale < 16; profonditàAttuale++, punto_di_codice = padre_Corso(punto_di_codice)) {
                if (confrontaClassiDiArray(Corso_definizione_padre[punto_di_codice], Nome)) return true;
                for (int inner_funzione = 0; inner_funzione < Corso_interfaccia_CONTA_NUMERI[punto_di_codice]; inner_funzione++) if (confrontaClassiDiArray(Corso_interfaccia[punto_di_codice * 16 + inner_funzione], Nome)) return true;
            }
        }
        return false;
    }
    static boolean confrontaClassiDiArray(int nome_costante, int descrittore) {
        int assegno_funzione = primoValoreDellaCostante[descrittore], voce_CONTA_NUMERI = costante_SECONDO_VALORE[descrittore];
        if (nome_costante == 0 || voce_CONTA_NUMERI < 4 || file[assegno_funzione] != '[' || file[assegno_funzione + 1] != 'L' || file[assegno_funzione + voce_CONTA_NUMERI - 1] != ';' || costante_SECONDO_VALORE[nome_costante] != voce_CONTA_NUMERI - 3) return false;
        for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI - 3; Loop_INDICE++) if (file[primoValoreDellaCostante[nome_costante] + Loop_INDICE] != file[assegno_funzione + 2 + Loop_INDICE]) return false;
        return true;
    }
    static void handle_eccezione() {
        if (oggettoLanciato == 0) return;
        errore = false;
        while (frame_INDICE >= Regolari_thread * 32) {
            int File_INDICE = frame_metodo[frame_INDICE], posizioneDiLettura = frame_istruzione[frame_INDICE];
            for (int Loop_INDICE = 0; Loop_INDICE < numeroDiAcquisizioni; Loop_INDICE++) if (metodoDiAcquisizione[Loop_INDICE] == File_INDICE && posizioneDiLettura >= inizioAcquisizione[Loop_INDICE] && posizioneDiLettura < fineAcquisizione[Loop_INDICE]
                && (classeDiAcquisizione[Loop_INDICE] == 0 || collegamento_movimenti_oggetto(oggettoLanciato, classeDiAcquisizione[Loop_INDICE]))) {
                frame_funzione[frame_INDICE] = posizioneDiAcquisizione[Loop_INDICE]; frame_Pila[frame_INDICE] = 0; inserisciValore(oggettoLanciato, 2); oggettoLanciato = 0; return;
            }
            if (inizializzare_frame[frame_INDICE] != 0) Corso_definizione_Stato[inizializzare_frame[frame_INDICE] - 1] = 3;
            if (frame_blocco[frame_INDICE] != 0) { release_blocco(frame_blocco[frame_INDICE]); frame_blocco[frame_INDICE] = 0; }
            frame_INDICE--;
        }
        spazio_utente.Scrittura("Uncaught ");
        if (heap_VALORE[oggettoLanciato] == 9) { spazio_utente.Scrittura(eccezione_nome(heap_VALORE[oggettoLanciato + 2])); spazio_utente.Scrittura(": "); scrivere_SMS(heap_VALORE[oggettoLanciato + 3]); }
        else spazio_utente.Scrittura("user exception");
        spazio_utente.scrivere_carattere_VALORE(10); oggettoLanciato = 0; errore = true;
    }
    // 이 JVM의 operando_Pila 항목은 Regolari_articolo category-1(int/reference)만 허용한다.
    static void Pila_istruzione(int comando_CODICE) {
        int primiDati = sottraiOperandi(0), primoFormato = tipo_restituito;
        if (comando_CODICE == 87) return;
        if (comando_CODICE == 89) { inserisciValore(primiDati, primoFormato); inserisciValore(primiDati, primoFormato); return; }
        int byte_dati = sottraiOperandi(0), SECONDO_formato = tipo_restituito;
        if (comando_CODICE == 88) return;
        if (comando_CODICE == 90) { inserisciValore(primiDati, primoFormato); inserisciValore(byte_dati, SECONDO_formato); inserisciValore(primiDati, primoFormato); return; }
        if (comando_CODICE == 92) { inserisciValore(byte_dati, SECONDO_formato); inserisciValore(primiDati, primoFormato); inserisciValore(byte_dati, SECONDO_formato); inserisciValore(primiDati, primoFormato); return; }
        if (comando_CODICE == 95) { inserisciValore(primiDati, primoFormato); inserisciValore(byte_dati, SECONDO_formato); return; }
        int punto_di_codice = sottraiOperandi(0), terzoFormato = tipo_restituito;
        if (comando_CODICE == 91) { inserisciValore(primiDati, primoFormato); inserisciValore(punto_di_codice, terzoFormato); inserisciValore(byte_dati, SECONDO_formato); inserisciValore(primiDati, primoFormato); return; }
        if (comando_CODICE == 93) { inserisciValore(byte_dati, SECONDO_formato); inserisciValore(primiDati, primoFormato); inserisciValore(punto_di_codice, terzoFormato); inserisciValore(byte_dati, SECONDO_formato); inserisciValore(primiDati, primoFormato); return; }
        int finale_VALORE = sottraiOperandi(0), quartoFormato = tipo_restituito;
        inserisciValore(byte_dati, SECONDO_formato); inserisciValore(primiDati, primoFormato); inserisciValore(finale_VALORE, quartoFormato); inserisciValore(punto_di_codice, terzoFormato); inserisciValore(byte_dati, SECONDO_formato); inserisciValore(primiDati, primoFormato);
    }
    static void nuovoOggetto(int nome_costante, int puntoIniziale) {
        int area_CODICE = 0, valido_durata = 0, eccezione_fonti = eccezione_costante(nome_costante);
        if (Word_SMS(nome_costante, "java/lang/StringBuilder")) { area_CODICE = 4; valido_durata = 1; }
        if (Word_SMS(nome_costante, "java/io/FileInputStream")) { area_CODICE = 5; valido_durata = 2; }
        if (Word_SMS(nome_costante, "java/io/FileOutputStream")) { area_CODICE = 6; valido_durata = 2; }
        if (eccezione_fonti != 0) { area_CODICE = 9; valido_durata = 2; }
        if (Word_SMS(nome_costante, "java/util/ArrayList")) { area_CODICE = 10; valido_durata = 2; }
        if (Word_SMS(nome_costante, "java/util/HashMap")) { area_CODICE = 11; valido_durata = 2; }
        if (Word_SMS(nome_costante, "java/lang/Integer")) { area_CODICE = 12; valido_durata = 1; }
        if (Word_SMS(nome_costante, "java/net/Socket")) { area_CODICE = 17; valido_durata = 5; }
        if (Word_SMS(nome_costante, "java/net/ServerSocket")) { area_CODICE = 18; valido_durata = 5; }
        if (Word_SMS(nome_costante, "java/net/DatagramSocket")) { area_CODICE = 15; valido_durata = 3; }
        if (Word_SMS(nome_costante, "java/net/DatagramPacket")) { area_CODICE = 16; valido_durata = 4; }
        if (Word_SMS(nome_costante, "java/lang/Thread") || Word_SMS(nome_costante, "Italiano/nativo/esecutoreAsincrono")) { area_CODICE = 13; valido_durata = 2; }
        if (Word_SMS(nome_costante, "java/lang/Object")) { area_CODICE = 8; }
        if (area_CODICE == 0 && schermata_Corso(nome_costante) != 0) { area_CODICE = schermata_Corso(nome_costante); valido_durata = 12; }
        if (area_CODICE == 0) {
            int punto_di_codice = TROVA_Corso_definizione(nome_costante); if (punto_di_codice < 0 || errore || !inizializza(punto_di_codice, puntoIniziale)) return;
            area_CODICE = 32 + punto_di_codice; valido_durata = Corso_slot_CONTA_NUMERI[punto_di_codice];
        }
        int oggetto_fonti = allocare_Memoria(area_CODICE, valido_durata); if (errore) return;
        if (area_CODICE == 13 && Word_SMS(nome_costante, "Italiano/nativo/esecutoreAsincrono")) heap_VALORE[oggetto_fonti + 3] = 1;
        if (area_CODICE >= 24 && area_CODICE <= 28 && classeDelloSchermoCoreano(nome_costante) != 0) heap_VALORE[oggetto_fonti + 13] = 1;
        if (area_CODICE == 5 || area_CODICE == 6 || area_CODICE == 15 || area_CODICE == 17 || area_CODICE == 18) heap_VALORE[oggetto_fonti + 2] = -1;
        if (area_CODICE == 9) heap_VALORE[oggetto_fonti + 2] = eccezione_fonti;
        inserisciValore(oggetto_fonti, 2);
    }
    static boolean valoriUguali(int primiDati, int byte_dati) {
        if (primiDati == byte_dati) return true;
        if (primiDati == 0 || byte_dati == 0 || primiDati < 0 || byte_dati < 0 || primiDati >= heap_chiudere_funzione || byte_dati >= heap_chiudere_funzione) return false;
        if (heap_VALORE[primiDati] == 1 && heap_VALORE[byte_dati] == 1) return testi_uguali(primiDati, byte_dati, false);
        return heap_VALORE[primiDati] == 12 && heap_VALORE[byte_dati] == 12 && heap_VALORE[primiDati + 2] == heap_VALORE[byte_dati + 2];
    }
    static int SMS_blocco(int oggetto_fonti, int START_funzione, int chiudere_funzione) {
        if (!oggetto_VALORE(oggetto_fonti, 1)) return 0;
        if (START_funzione < 0 || chiudere_funzione < START_funzione || chiudere_funzione > heap_VALORE[oggetto_fonti + 1]) { errore_VALORE("StringIndexOutOfBoundsException"); return 0; }
        int valoreRestituito = allocare_Memoria(1, chiudere_funzione - START_funzione); if (errore) return 0;
        for (int Loop_INDICE = START_funzione; Loop_INDICE < chiudere_funzione; Loop_INDICE++) heap_VALORE[valoreRestituito + 2 + Loop_INDICE - START_funzione] = heap_VALORE[oggetto_fonti + 2 + Loop_INDICE];
        return valoreRestituito;
    }
    static int join_SMS(int primiDati, int byte_dati) {
        if (!oggetto_VALORE(primiDati, 1) || !oggetto_VALORE(byte_dati, 1)) return 0;
        int voce_CONTA_NUMERI = heap_VALORE[primiDati + 1], metodo_INDICE = heap_VALORE[byte_dati + 1], valoreRestituito = allocare_Memoria(1, voce_CONTA_NUMERI + metodo_INDICE); if (errore) return 0;
        for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) heap_VALORE[valoreRestituito + 2 + Loop_INDICE] = heap_VALORE[primiDati + 2 + Loop_INDICE];
        for (int Loop_INDICE = 0; Loop_INDICE < metodo_INDICE; Loop_INDICE++) heap_VALORE[valoreRestituito + 2 + voce_CONTA_NUMERI + Loop_INDICE] = heap_VALORE[byte_dati + 2 + Loop_INDICE];
        return valoreRestituito;
    }
    static boolean invocaPredefinito(int proprietario, int nome_costante, int descrittore_costante, int comando_CODICE) {
        if (Word_SMS(proprietario, "Italiano/nativo/ArgomentiDiEsecuzione") && comando_CODICE == 184) {
            if (Word_SMS(nome_costante, "articolo_CONTA_NUMERI") && Word_SMS(descrittore_costante, "()I")) { inserisciValore(spazio_utente.conteggioDegliArgomenti() - 1, 1); return true; }
            if (Word_SMS(nome_costante, "testo") && Word_SMS(descrittore_costante, "(I)Ljava/lang/String;")) {
                int indiceOrdinale = sottraiOperandi(1);
                if (indiceOrdinale < 0 || indiceOrdinale >= spazio_utente.conteggioDegliArgomenti() - 1) lanciaEccezione(29, "Esegui_comando argomenti 범위를 벗어났습니다");
                else inserisciValore(host_carattere(spazio_utente.argomenti(indiceOrdinale + 1)), 2);
                return true;
            }
            errore_VALORE("지원하지 않는 Italiano Esegui_comando argomenti invocaRoutine"); return true;
        }
        if (Word_SMS(proprietario, "Italiano/nativo/esecutoreAsincrono")) { Processi_thread(nome_costante, descrittore_costante, comando_CODICE, true); return true; }
        if (gestoreDelloSchermoCoreano(proprietario)) { invocaSchermoCoreano(proprietario, nome_costante, descrittore_costante, comando_CODICE); return true; }
        if (schermata_proprietario(proprietario)) { invocaSchermo(proprietario, nome_costante, descrittore_costante, comando_CODICE); return true; }
        if (Word_SMS(proprietario, "java/net/Socket") || Word_SMS(proprietario, "java/net/ServerSocket") || Word_SMS(proprietario, "java/io/InputStream") || Word_SMS(proprietario, "java/io/OutputStream")) { invocaFlusso(proprietario, nome_costante, descrittore_costante, comando_CODICE); return true; }
        if (Word_SMS(proprietario, "Italiano/nativo/kernel_VALORE") && comando_CODICE == 184) {
            if (Word_SMS(nome_costante, "larghezzaDelloSchermo") && Word_SMS(descrittore_costante, "()I")) { inserisciValore(spazio_utente.larghezzaDelloSchermo(), 1); return true; }
            if (Word_SMS(nome_costante, "schermata_altezza") && Word_SMS(descrittore_costante, "()I")) { inserisciValore(spazio_utente.schermata_altezza(), 1); return true; }
            if (Word_SMS(nome_costante, "millisecondo") && Word_SMS(descrittore_costante, "()I")) { inserisciValore(spazio_utente.millisecondo(), 1); return true; }
            if (Word_SMS(nome_costante, "attendiImmagine") && Word_SMS(descrittore_costante, "()I")) { inserisciValore(spazio_utente.attendiImmagine(), 1); return true; }
            if (Word_SMS(nome_costante, "rettangolo") && Word_SMS(descrittore_costante, "(IIIII)I")) { int coloreDelPixel = sottraiOperandi(1), altezza_VALORE = sottraiOperandi(1), larghezza = sottraiOperandi(1), Y_coordinata = sottraiOperandi(1), coordinata_x = sottraiOperandi(1); inserisciValore(spazio_utente.rettangolo(coordinata_x, Y_coordinata, larghezza, altezza_VALORE, coloreDelPixel), 1); return true; }
        }
        if (Word_SMS(proprietario, "java/net/InetAddress") || Word_SMS(proprietario, "java/net/DatagramPacket") || Word_SMS(proprietario, "java/net/DatagramSocket")) { invocaRete(proprietario, nome_costante, descrittore_costante, comando_CODICE); return true; }
        if (Word_SMS(proprietario, "java/lang/Thread")) { invocaIlThread(nome_costante, descrittore_costante, comando_CODICE); return true; }
        if (Word_SMS(proprietario, "java/lang/Object")) {
            if (Word_SMS(nome_costante, "<init>") && Word_SMS(descrittore_costante, "()V") && comando_CODICE == 183) { reparto_IT_valido_oggetto(sottraiOperandi(2)); return true; }
            if (Word_SMS(nome_costante, "equals") && Word_SMS(descrittore_costante, "(Ljava/lang/Object;)Z")) { int byte_dati = sottraiOperandi(2), primiDati = sottraiOperandi(2); if (reparto_IT_valido_oggetto(primiDati)) inserisciValore(primiDati == byte_dati ? 1 : 0, 1); return true; }
        }
        if (eccezione_costante(proprietario) != 0) {
            if (Word_SMS(nome_costante, "<init>") && comando_CODICE == 183 && (Word_SMS(descrittore_costante, "()V") || Word_SMS(descrittore_costante, "(Ljava/lang/String;)V"))) {
                int prompt = Word_SMS(descrittore_costante, "()V") ? 0 : sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2);
                if (oggetto_VALORE(oggetto_fonti, 9)) { heap_VALORE[oggetto_fonti + 3] = prompt; heap_fonti[oggetto_fonti + 3] = 1; } return true;
            }
            if ((Word_SMS(nome_costante, "getMessage") || Word_SMS(nome_costante, "Descrizione")) && Word_SMS(descrittore_costante, "()Ljava/lang/String;")) { int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, 9)) inserisciValore(heap_VALORE[oggetto_fonti + 3], 2); return true; }
        }
        if (Word_SMS(proprietario, "java/lang/String")) {
            if (comando_CODICE == 182 && Word_SMS(nome_costante, "getBytes") && (Word_SMS(descrittore_costante, "()[B") || Word_SMS(descrittore_costante, "(Ljava/lang/String;)[B"))) {
                int Codifica_nome = Word_SMS(descrittore_costante, "()[B") ? 0 : sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2);
                if (!oggetto_VALORE(oggetto_fonti, 1)) return true;
                if (Codifica_nome != 0 && !testi_uguali(Codifica_nome, host_carattere("UTF-8"), false) && !testi_uguali(Codifica_nome, host_carattere("UTF8"), false) && !testi_uguali(Codifica_nome, host_carattere("utf-8"), false)) { lanciaEccezione(11, "only UTF-8 encoding is supported"); return true; }
                int voce_CONTA_NUMERI = heap_VALORE[oggetto_fonti + 1], valoreRestituito = allocare_Memoria(20, voce_CONTA_NUMERI * 3), quantitàUtilizzata = 0; if (errore) return true;
                for (int inner_funzione = 0; inner_funzione < voce_CONTA_NUMERI; inner_funzione++) {
                    int punto_di_codice = heap_VALORE[oggetto_fonti + 2 + inner_funzione];
                    if (punto_di_codice >= 0xd800 && punto_di_codice <= 0xdbff && inner_funzione + 1 < voce_CONTA_NUMERI && heap_VALORE[oggetto_fonti + 3 + inner_funzione] >= 0xdc00 && heap_VALORE[oggetto_fonti + 3 + inner_funzione] <= 0xdfff) punto_di_codice = 0x10000 + ((punto_di_codice - 0xd800) << 10) + heap_VALORE[oggetto_fonti + 2 + ++inner_funzione] - 0xdc00;
                    else if (punto_di_codice >= 0xd800 && punto_di_codice <= 0xdfff) punto_di_codice = '?';
                    if (punto_di_codice < 128) heap_VALORE[valoreRestituito + 2 + quantitàUtilizzata++] = punto_di_codice;
                    else { int byte_CONTA_NUMERI = punto_di_codice < 2048 ? 2 : punto_di_codice < 65536 ? 3 : 4; heap_VALORE[valoreRestituito + 2 + quantitàUtilizzata++] = (byte)((byte_CONTA_NUMERI == 2 ? 192 : byte_CONTA_NUMERI == 3 ? 224 : 240) | punto_di_codice >> (6 * (byte_CONTA_NUMERI - 1))); for (int Confronto_funzione = byte_CONTA_NUMERI - 1; Confronto_funzione > 0; Confronto_funzione--) heap_VALORE[valoreRestituito + 2 + quantitàUtilizzata++] = (byte)(128 | punto_di_codice >> (6 * (Confronto_funzione - 1)) & 63); }
                }
                heap_VALORE[valoreRestituito + 1] = quantitàUtilizzata; inserisciValore(valoreRestituito, 2); return true;
            }
            if (comando_CODICE == 184 && Word_SMS(nome_costante, "valueOf") && Word_SMS(descrittore_costante, "(I)Ljava/lang/String;")) { inserisciValore(cifra_carattere(sottraiOperandi(1)), 2); return true; }
            if (comando_CODICE != 182) return false;
            if (Word_SMS(nome_costante, "equals") && Word_SMS(descrittore_costante, "(Ljava/lang/Object;)Z")) { int byte_dati = sottraiOperandi(2), primiDati = sottraiOperandi(2); if (oggetto_VALORE(primiDati, 1)) inserisciValore(testi_uguali(primiDati, byte_dati, false) ? 1 : 0, 1); return true; }
            if (Word_SMS(nome_costante, "isEmpty") && Word_SMS(descrittore_costante, "()Z")) { int primiDati = sottraiOperandi(2); if (oggetto_VALORE(primiDati, 1)) inserisciValore(heap_VALORE[primiDati + 1] == 0 ? 1 : 0, 1); return true; }
            if (Word_SMS(nome_costante, "substring") && (Word_SMS(descrittore_costante, "(I)Ljava/lang/String;") || Word_SMS(descrittore_costante, "(II)Ljava/lang/String;"))) {
                boolean SECONDO_VALORE = Word_SMS(descrittore_costante, "(II)Ljava/lang/String;"); int chiudere_funzione = SECONDO_VALORE ? sottraiOperandi(1) : 0, puntoIniziale = sottraiOperandi(1), primiDati = sottraiOperandi(2);
                if (oggetto_VALORE(primiDati, 1)) inserisciValore(SMS_blocco(primiDati, puntoIniziale, SECONDO_VALORE ? chiudere_funzione : heap_VALORE[primiDati + 1]), 2); return true;
            }
            if (Word_SMS(nome_costante, "concat") && Word_SMS(descrittore_costante, "(Ljava/lang/String;)Ljava/lang/String;")) { int byte_dati = sottraiOperandi(2), primiDati = sottraiOperandi(2); inserisciValore(join_SMS(primiDati, byte_dati), 2); return true; }
            if (Word_SMS(nome_costante, "hashCode") && Word_SMS(descrittore_costante, "()I")) { int primiDati = sottraiOperandi(2), hash_VALORE = 0; if (oggetto_VALORE(primiDati, 1)) { for (int Loop_INDICE = 0; Loop_INDICE < heap_VALORE[primiDati + 1]; Loop_INDICE++) hash_VALORE = hash_VALORE * 31 + heap_VALORE[primiDati + 2 + Loop_INDICE]; inserisciValore(hash_VALORE, 1); } return true; }
            if (Word_SMS(nome_costante, "toString") && Word_SMS(descrittore_costante, "()Ljava/lang/String;")) { int primiDati = sottraiOperandi(2); if (oggetto_VALORE(primiDati, 1)) inserisciValore(primiDati, 2); return true; }
        }
        if (Word_SMS(proprietario, "java/lang/Integer")) {
            if (comando_CODICE == 184 && Word_SMS(nome_costante, "valueOf") && Word_SMS(descrittore_costante, "(I)Ljava/lang/Integer;")) { int dati_VALORE = sottraiOperandi(1), oggetto_fonti = dati_VALORE >= -128 && dati_VALORE <= 127 ? Store_intero[dati_VALORE + 128] : 0; if (oggetto_fonti == 0) { oggetto_fonti = allocare_Memoria(12, 1); if (!errore) { heap_VALORE[oggetto_fonti + 2] = dati_VALORE; if (dati_VALORE >= -128 && dati_VALORE <= 127) Store_intero[dati_VALORE + 128] = oggetto_fonti; } } inserisciValore(oggetto_fonti, 2); return true; }
            if (comando_CODICE == 183 && Word_SMS(nome_costante, "<init>") && Word_SMS(descrittore_costante, "(I)V")) { int dati_VALORE = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, 12)) heap_VALORE[oggetto_fonti + 2] = dati_VALORE; return true; }
            if (comando_CODICE == 182 && Word_SMS(nome_costante, "intValue") && Word_SMS(descrittore_costante, "()I")) { int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, 12)) inserisciValore(heap_VALORE[oggetto_fonti + 2], 1); return true; }
            if (comando_CODICE == 184 && Word_SMS(nome_costante, "toString") && Word_SMS(descrittore_costante, "(I)Ljava/lang/String;")) { inserisciValore(cifra_carattere(sottraiOperandi(1)), 2); return true; }
        }
        if (Word_SMS(proprietario, "java/lang/Math") && comando_CODICE == 184) {
            if (Word_SMS(nome_costante, "abs") && Word_SMS(descrittore_costante, "(I)I")) { int valoreLetto = sottraiOperandi(1); inserisciValore(valoreLetto < 0 ? -valoreLetto : valoreLetto, 1); return true; }
            if ((Word_SMS(nome_costante, "min") || Word_SMS(nome_costante, "max")) && Word_SMS(descrittore_costante, "(II)I")) { int byte_dati = sottraiOperandi(1), primiDati = sottraiOperandi(1); inserisciValore(Word_SMS(nome_costante, "min") ? (primiDati < byte_dati ? primiDati : byte_dati) : (primiDati > byte_dati ? primiDati : byte_dati), 1); return true; }
        }
        if (Word_SMS(proprietario, "java/lang/System") && comando_CODICE == 184) {
            if (Word_SMS(nome_costante, "gc") && Word_SMS(descrittore_costante, "()V")) { recuperaMemoria(); return true; }
            if (Word_SMS(nome_costante, "arraycopy") && Word_SMS(descrittore_costante, "(Ljava/lang/Object;ILjava/lang/Object;II)V")) {
                int voce_CONTA_NUMERI = sottraiOperandi(1), meta_VALORE_INDICE = sottraiOperandi(1), byte_dati = sottraiOperandi(2), START_funzione = sottraiOperandi(1), primiDati = sottraiOperandi(2);
                if (reparto_IT_valido_oggetto(primiDati) && reparto_IT_valido_oggetto(byte_dati)) {
                    int area_CODICE = heap_VALORE[primiDati];
                    if (heap_VALORE[byte_dati] != area_CODICE || (area_CODICE != 2 && area_CODICE != 3 && (area_CODICE < 20 || area_CODICE > 23))) errore_VALORE("arraycopy type mismatch");
                    else if (voce_CONTA_NUMERI < 0 || START_funzione < 0 || meta_VALORE_INDICE < 0 || START_funzione > heap_VALORE[primiDati + 1] - voce_CONTA_NUMERI || meta_VALORE_INDICE > heap_VALORE[byte_dati + 1] - voce_CONTA_NUMERI) errore_VALORE("ArrayIndexOutOfBoundsException");
                    else if (primiDati == byte_dati && meta_VALORE_INDICE > START_funzione) { for (int Loop_INDICE = voce_CONTA_NUMERI - 1; Loop_INDICE >= 0; Loop_INDICE--) heap_VALORE[byte_dati + 2 + meta_VALORE_INDICE + Loop_INDICE] = heap_VALORE[primiDati + 2 + START_funzione + Loop_INDICE]; }
                    else { for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI && !errore; Loop_INDICE++) { int dati_VALORE = heap_VALORE[primiDati + 2 + START_funzione + Loop_INDICE]; if (area_CODICE != 3 || puòMemorizzareNellArray(byte_dati, dati_VALORE)) heap_VALORE[byte_dati + 2 + meta_VALORE_INDICE + Loop_INDICE] = dati_VALORE; } }
                }
                return true;
            }
        }
        if (Word_SMS(proprietario, "java/util/ArrayList") || Word_SMS(proprietario, "java/util/List") || Word_SMS(proprietario, "java/util/HashMap") || Word_SMS(proprietario, "java/util/Map")) {
            invocaRaccolta(proprietario, nome_costante, descrittore_costante, comando_CODICE); return true;
        }
        return false;
    }
    static void espandiRaccolta(int oggetto_fonti, int quantitàNecessaria) {
        int Indietro_VALORE = heap_VALORE[oggetto_fonti + 2], capacità_dati = Indietro_VALORE == 0 ? 0 : heap_VALORE[Indietro_VALORE + 1];
        if (capacità_dati >= quantitàNecessaria) return;
        int Avanti_funzione = capacità_dati < 8 ? 8 : capacità_dati * 2; if (Avanti_funzione < quantitàNecessaria) Avanti_funzione = quantitàNecessaria;
        int dati_array = allocare_Memoria(3, Avanti_funzione); if (errore) return;
        for (int Loop_INDICE = 0; Loop_INDICE < capacità_dati; Loop_INDICE++) heap_VALORE[dati_array + 2 + Loop_INDICE] = heap_VALORE[Indietro_VALORE + 2 + Loop_INDICE];
        heap_VALORE[oggetto_fonti + 2] = dati_array; heap_fonti[oggetto_fonti + 2] = 1;
    }
    static void invocaRaccolta(int proprietario, int nome_costante, int descrittore_costante, int comando_CODICE) {
        boolean riferimentoMappato = Word_SMS(proprietario, "java/util/HashMap") || Word_SMS(proprietario, "java/util/Map"); int area_CODICE = riferimentoMappato ? 11 : 10;
        if (Word_SMS(nome_costante, "<init>") && comando_CODICE == 183 && Word_SMS(descrittore_costante, "()V")) { int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, area_CODICE)) espandiRaccolta(oggetto_fonti, 8); return; }
        if (comando_CODICE != 182 && comando_CODICE != 185) { errore_VALORE("invalid collection invocation"); return; }
        if (Word_SMS(nome_costante, "size") && Word_SMS(descrittore_costante, "()I") || Word_SMS(nome_costante, "isEmpty") && Word_SMS(descrittore_costante, "()Z")) {
            int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, area_CODICE)) inserisciValore(Word_SMS(nome_costante, "size") ? heap_VALORE[oggetto_fonti + 3] : heap_VALORE[oggetto_fonti + 3] == 0 ? 1 : 0, 1); return;
        }
        if (Word_SMS(nome_costante, "clear") && Word_SMS(descrittore_costante, "()V")) { int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, area_CODICE)) { int dati_array = heap_VALORE[oggetto_fonti + 2]; for (int Loop_INDICE = 0; Loop_INDICE < heap_VALORE[dati_array + 1]; Loop_INDICE++) heap_VALORE[dati_array + 2 + Loop_INDICE] = 0; heap_VALORE[oggetto_fonti + 3] = 0; } return; }
        if (!riferimentoMappato && Word_SMS(nome_costante, "add") && Word_SMS(descrittore_costante, "(Ljava/lang/Object;)Z")) {
            int dati_VALORE = sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, 10)) return;
            int voce_CONTA_NUMERI = heap_VALORE[oggetto_fonti + 3]; espandiRaccolta(oggetto_fonti, voce_CONTA_NUMERI + 1); if (!errore) { heap_VALORE[heap_VALORE[oggetto_fonti + 2] + 2 + voce_CONTA_NUMERI] = dati_VALORE; heap_VALORE[oggetto_fonti + 3] = voce_CONTA_NUMERI + 1; inserisciValore(1, 1); } return;
        }
        if (!riferimentoMappato && (Word_SMS(nome_costante, "get") || Word_SMS(nome_costante, "remove")) && Word_SMS(descrittore_costante, "(I)Ljava/lang/Object;") || !riferimentoMappato && Word_SMS(nome_costante, "set") && Word_SMS(descrittore_costante, "(ILjava/lang/Object;)Ljava/lang/Object;")) {
            boolean reparto_IT_Assegnato = Word_SMS(nome_costante, "set"); int dati_VALORE = reparto_IT_Assegnato ? sottraiOperandi(2) : 0, voce_funzione = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2);
            if (!oggetto_VALORE(oggetto_fonti, 10)) return;
            int voce_CONTA_NUMERI = heap_VALORE[oggetto_fonti + 3], dati_array = heap_VALORE[oggetto_fonti + 2];
            if (voce_funzione < 0 || voce_funzione >= voce_CONTA_NUMERI) { lanciaEccezione(6, "list index"); return; }
            int Indietro_VALORE = heap_VALORE[dati_array + 2 + voce_funzione];
            if (reparto_IT_Assegnato) heap_VALORE[dati_array + 2 + voce_funzione] = dati_VALORE;
            if (Word_SMS(nome_costante, "remove")) { for (int Loop_INDICE = voce_funzione + 1; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) heap_VALORE[dati_array + 1 + Loop_INDICE] = heap_VALORE[dati_array + 2 + Loop_INDICE]; heap_VALORE[dati_array + 1 + voce_CONTA_NUMERI] = 0; heap_VALORE[oggetto_fonti + 3] = voce_CONTA_NUMERI - 1; }
            inserisciValore(Indietro_VALORE, 2); return;
        }
        if (riferimentoMappato && (Word_SMS(nome_costante, "get") || Word_SMS(nome_costante, "remove")) && Word_SMS(descrittore_costante, "(Ljava/lang/Object;)Ljava/lang/Object;") || riferimentoMappato && Word_SMS(nome_costante, "put") && Word_SMS(descrittore_costante, "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;") || riferimentoMappato && Word_SMS(nome_costante, "containsKey") && Word_SMS(descrittore_costante, "(Ljava/lang/Object;)Z")) {
            boolean èUnInserimento = Word_SMS(nome_costante, "put"), rimuovere = Word_SMS(nome_costante, "remove");
            int dati_VALORE = èUnInserimento ? sottraiOperandi(2) : 0, tasto_fonti = sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, 11)) return;
            int voce_CONTA_NUMERI = heap_VALORE[oggetto_fonti + 3], dati_array = heap_VALORE[oggetto_fonti + 2], ricercaRiuscita = -1;
            for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) if (valoriUguali(tasto_fonti, heap_VALORE[dati_array + 2 + 2 * Loop_INDICE])) { ricercaRiuscita = Loop_INDICE; break; }
            int Indietro_VALORE = ricercaRiuscita < 0 ? 0 : heap_VALORE[dati_array + 3 + 2 * ricercaRiuscita];
            if (èUnInserimento) {
                if (ricercaRiuscita < 0) { espandiRaccolta(oggetto_fonti, (voce_CONTA_NUMERI + 1) * 2); dati_array = heap_VALORE[oggetto_fonti + 2]; ricercaRiuscita = voce_CONTA_NUMERI; if (!errore) heap_VALORE[oggetto_fonti + 3] = voce_CONTA_NUMERI + 1; }
                if (!errore) { heap_VALORE[dati_array + 2 + 2 * ricercaRiuscita] = tasto_fonti; heap_VALORE[dati_array + 3 + 2 * ricercaRiuscita] = dati_VALORE; }
            }
            if (rimuovere && ricercaRiuscita >= 0) { for (int Loop_INDICE = ricercaRiuscita + 1; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) { heap_VALORE[dati_array + 2 * Loop_INDICE] = heap_VALORE[dati_array + 2 + 2 * Loop_INDICE]; heap_VALORE[dati_array + 1 + 2 * Loop_INDICE] = heap_VALORE[dati_array + 3 + 2 * Loop_INDICE]; } heap_VALORE[dati_array + 2 * voce_CONTA_NUMERI] = 0; heap_VALORE[dati_array + 1 + 2 * voce_CONTA_NUMERI] = 0; heap_VALORE[oggetto_fonti + 3] = voce_CONTA_NUMERI - 1; }
            if (Word_SMS(nome_costante, "containsKey")) inserisciValore(ricercaRiuscita >= 0 ? 1 : 0, 1); else inserisciValore(Indietro_VALORE, 2);
            return;
        }
        errore_VALORE("unsupported collection method");
    }
    static boolean acquisisciBlocco(int oggetto_fonti) {
        if (!reparto_IT_valido_oggetto(oggetto_fonti)) return false;
        if (profonditàDelBlocco[oggetto_fonti] != 0 && blocco_proprietario[oggetto_fonti] != Regolari_thread + 1) { richiesta_di_modifica = true; return false; }
        blocco_proprietario[oggetto_fonti] = Regolari_thread + 1; profonditàDelBlocco[oggetto_fonti]++; return true;
    }
    static void release_blocco(int oggetto_fonti) {
        if (!reparto_IT_valido_oggetto(oggetto_fonti)) return;
        if (profonditàDelBlocco[oggetto_fonti] == 0 || blocco_proprietario[oggetto_fonti] != Regolari_thread + 1) { lanciaEccezione(13, "monitor not owned"); return; }
        if (--profonditàDelBlocco[oggetto_fonti] == 0) blocco_proprietario[oggetto_fonti] = 0;
    }
    static boolean SWITCH_thread() {
        thread_frame[Regolari_thread] = frame_INDICE;
        if (frame_INDICE < Regolari_thread * 32) thread_Stato[Regolari_thread] = 3;
        for (int Loop_INDICE = 0; Loop_INDICE < Conteggio_dei_thread; Loop_INDICE++) if (thread_Stato[Loop_INDICE] == 2 && thread_Stato[attendiIlThread[Loop_INDICE]] == 3) thread_Stato[Loop_INDICE] = 1;
        for (int Loop_INDICE = 1; Loop_INDICE <= Conteggio_dei_thread; Loop_INDICE++) {
            int Avanti_funzione = (Regolari_thread + Loop_INDICE) % Conteggio_dei_thread;
            if (thread_Stato[Avanti_funzione] == 1) { Regolari_thread = Avanti_funzione; frame_INDICE = thread_frame[Avanti_funzione]; richiesta_di_modifica = false; return true; }
        }
        for (int Loop_INDICE = 0; Loop_INDICE < Conteggio_dei_thread; Loop_INDICE++) if (thread_Stato[Loop_INDICE] != 3) { errore_VALORE("thread deadlock"); return false; }
        return false;
    }
    static void invocaIlThread(int nome_costante, int descrittore_costante, int comando_CODICE) { Processi_thread(nome_costante, descrittore_costante, comando_CODICE, false); }
    static void Processi_thread(int nome_costante, int descrittore_costante, int comando_CODICE, boolean Italiano) {
        if (comando_CODICE == 184 && Word_SMS(nome_costante, Italiano ? "REND_task" : "yield") && Word_SMS(descrittore_costante, "()V")) { richiesta_di_modifica = true; return; }
        if (comando_CODICE == 184 && Word_SMS(nome_costante, "currentThread") && Word_SMS(descrittore_costante, "()Ljava/lang/Thread;")) { inserisciValore(thread_oggetto[Regolari_thread], 2); return; }
        if (comando_CODICE == 183 && Word_SMS(nome_costante, "<init>") && (Word_SMS(descrittore_costante, "()V") || Word_SMS(descrittore_costante, Italiano ? "(LItaliano/nativo/AttivitàEseguibile;)V" : "(Ljava/lang/Runnable;)V"))) {
            int target_e_mail = Word_SMS(descrittore_costante, "()V") ? 0 : sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2);
            if (!reparto_IT_valido_oggetto(oggetto_fonti)) return;
            if (heap_VALORE[oggetto_fonti] == 13) { heap_VALORE[oggetto_fonti + 2] = target_e_mail; heap_fonti[oggetto_fonti + 2] = 1; }
            else if (target_e_mail != 0) errore_VALORE("Runnable constructor for Thread subclass unsupported");
            return;
        }
        if (comando_CODICE == 182 && (Word_SMS(nome_costante, Italiano ? "START_task" : "start") || Word_SMS(nome_costante, Italiano ? "attendiCompletamento" : "join")) && Word_SMS(descrittore_costante, "()V") || comando_CODICE == 182 && Word_SMS(nome_costante, Italiano ? "èAttivo" : "isAlive") && Word_SMS(descrittore_costante, "()Z")) {
            int oggetto_fonti = sottraiOperandi(2); if (!reparto_IT_valido_oggetto(oggetto_fonti)) return;
            int account_VALORE = -1; for (int Loop_INDICE = 0; Loop_INDICE < Conteggio_dei_thread; Loop_INDICE++) if (thread_oggetto[Loop_INDICE] == oggetto_fonti) account_VALORE = Loop_INDICE;
            if (Word_SMS(nome_costante, Italiano ? "èAttivo" : "isAlive")) { inserisciValore(account_VALORE >= 0 && thread_Stato[account_VALORE] != 3 ? 1 : 0, 1); return; }
            if (Word_SMS(nome_costante, Italiano ? "attendiCompletamento" : "join")) { if (account_VALORE >= 0 && thread_Stato[account_VALORE] != 3) { attendiIlThread[Regolari_thread] = account_VALORE; thread_Stato[Regolari_thread] = 2; richiesta_di_modifica = true; } return; }
            if (account_VALORE >= 0) { lanciaEccezione(Italiano ? 38 : 16, "thread already started"); return; }
            if (Conteggio_dei_thread == 4) { errore_VALORE("thread limit (4 including main)"); return; }
            int target_e_mail = heap_VALORE[oggetto_fonti] == 13 ? heap_VALORE[oggetto_fonti + 2] : oggetto_fonti;
            int File_INDICE = target_e_mail > 0 && heap_VALORE[target_e_mail] >= 32 ? nome_metodo(heap_VALORE[target_e_mail] - 32, Italiano ? "Esegui" : "run", "()V") : -1;
            if (target_e_mail != 0 && File_INDICE < 0) { errore_VALORE("Runnable.run required"); return; }
            account_VALORE = Conteggio_dei_thread++; thread_oggetto[account_VALORE] = oggetto_fonti; thread_target[account_VALORE] = target_e_mail;
            int frame = account_VALORE * 32; thread_frame[account_VALORE] = File_INDICE < 0 ? frame - 1 : frame; thread_Stato[account_VALORE] = File_INDICE < 0 ? 3 : 1;
            if (File_INDICE >= 0) { frame_metodo[frame] = File_INDICE; frame_funzione[frame] = metodo_START[File_INDICE]; locale_VALORE[frame * 128] = target_e_mail; locale_TIPO[frame * 128] = 2; }
            return;
        }
        errore_VALORE("unsupported Thread method");
    }
    static int[] valoreTemporaneoDiRete = new int[514], e_mail_SMS = new int[16];
    static int locale_e_mail() { return e_mail_oggetto(0x7f000001); }
    static int e_mail_oggetto(int VALORE) { int oggetto_fonti = allocare_Memoria(14, 1); if (!errore) heap_VALORE[oggetto_fonti + 2] = VALORE; return oggetto_fonti; }
    static int decodificaIndirizzo(int oggetto_fonti) {
        if (oggetto_fonti == 0 || testi_uguali(oggetto_fonti, host_carattere("localhost"), false)) return 0x7f000001;
        if (!oggetto_VALORE(oggetto_fonti, 1)) return 0;
        int dati_VALORE = 0, totale_CONTA_NUMERI = 0, e_mail_byte = 0, cifre = 0, voce_CONTA_NUMERI = heap_VALORE[oggetto_fonti + 1];
        for (int Loop_INDICE = 0; Loop_INDICE <= voce_CONTA_NUMERI; Loop_INDICE++) {
            int punto_di_codice = Loop_INDICE == voce_CONTA_NUMERI ? '.' : heap_VALORE[oggetto_fonti + 2 + Loop_INDICE];
            if (punto_di_codice == '.') { if (cifre == 0 || totale_CONTA_NUMERI == 4) { lanciaEccezione(18, "numeric IPv4 address required; DNS unavailable"); return 0; } dati_VALORE = dati_VALORE << 8 | e_mail_byte; totale_CONTA_NUMERI++; e_mail_byte = cifre = 0; }
            else { if (punto_di_codice < '0' || punto_di_codice > '9' || ++cifre > 3 || (e_mail_byte = e_mail_byte * 10 + punto_di_codice - '0') > 255) { lanciaEccezione(18, "numeric IPv4 address required; DNS unavailable"); return 0; } }
        }
        if (totale_CONTA_NUMERI != 4) { lanciaEccezione(18, "invalid IPv4 address"); return 0; } return dati_VALORE;
    }
    static int e_mail_carattere(int dati_VALORE) {
        int voce_CONTA_NUMERI = 0;
        for (int scorrere = 24; scorrere >= 0; scorrere -= 8) {
            int e_mail_byte = dati_VALORE >>> scorrere & 255;
            if (e_mail_byte >= 100) e_mail_SMS[voce_CONTA_NUMERI++] = '0' + e_mail_byte / 100;
            if (e_mail_byte >= 10) e_mail_SMS[voce_CONTA_NUMERI++] = '0' + e_mail_byte / 10 % 10;
            e_mail_SMS[voce_CONTA_NUMERI++] = '0' + e_mail_byte % 10; if (scorrere != 0) e_mail_SMS[voce_CONTA_NUMERI++] = '.';
        }
        int oggetto_fonti = allocare_Memoria(1, voce_CONTA_NUMERI); if (!errore) for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) heap_VALORE[oggetto_fonti + 2 + Loop_INDICE] = e_mail_SMS[Loop_INDICE]; return oggetto_fonti;
    }
    static void invocaRete(int proprietario, int nome_costante, int descrittore_costante, int comando_CODICE) {
        if (Word_SMS(proprietario, "java/net/InetAddress")) {
            if (comando_CODICE == 184 && Word_SMS(nome_costante, "getLoopbackAddress") && Word_SMS(descrittore_costante, "()Ljava/net/InetAddress;")) { inserisciValore(locale_e_mail(), 2); return; }
            if (comando_CODICE == 184 && Word_SMS(nome_costante, "getByName") && Word_SMS(descrittore_costante, "(Ljava/lang/String;)Ljava/net/InetAddress;")) {
                int dati_VALORE = decodificaIndirizzo(sottraiOperandi(2)); if (oggettoLanciato == 0 && !errore) inserisciValore(e_mail_oggetto(dati_VALORE), 2); return;
            }
            if (comando_CODICE == 182 && Word_SMS(nome_costante, "getHostAddress") && Word_SMS(descrittore_costante, "()Ljava/lang/String;")) { int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, 14)) inserisciValore(e_mail_carattere(heap_VALORE[oggetto_fonti + 2]), 2); return; }
        }
        if (Word_SMS(proprietario, "java/net/DatagramPacket")) {
            if (comando_CODICE == 183 && Word_SMS(nome_costante, "<init>") && (Word_SMS(descrittore_costante, "([BI)V") || Word_SMS(descrittore_costante, "([BILjava/net/InetAddress;I)V"))) {
                boolean meta_VALORE_fonti = Word_SMS(descrittore_costante, "([BILjava/net/InetAddress;I)V"); int numero_di_porta = meta_VALORE_fonti ? sottraiOperandi(1) : 0, e_mail_fonti = meta_VALORE_fonti ? sottraiOperandi(2) : 0;
                int voce_CONTA_NUMERI = sottraiOperandi(1), dati_array = sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2);
                if (!oggetto_VALORE(oggetto_fonti, 16) || !oggetto_VALORE(dati_array, 20)) return;
                if (voce_CONTA_NUMERI < 0 || voce_CONTA_NUMERI > heap_VALORE[dati_array + 1] || numero_di_porta < 0 || numero_di_porta > 65535) { lanciaEccezione(9, "invalid datagram length/port"); return; }
                if (e_mail_fonti != 0 && !oggetto_VALORE(e_mail_fonti, 14)) return;
                heap_VALORE[oggetto_fonti + 2] = dati_array; heap_fonti[oggetto_fonti + 2] = 1; heap_VALORE[oggetto_fonti + 3] = voce_CONTA_NUMERI;
                heap_VALORE[oggetto_fonti + 4] = e_mail_fonti; heap_fonti[oggetto_fonti + 4] = 1; heap_VALORE[oggetto_fonti + 5] = numero_di_porta; return;
            }
            if (comando_CODICE == 182 && Word_SMS(nome_costante, "setLength") && Word_SMS(descrittore_costante, "(I)V")) {
                int voce_CONTA_NUMERI = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, 16)) return;
                if (voce_CONTA_NUMERI < 0 || voce_CONTA_NUMERI > heap_VALORE[heap_VALORE[oggetto_fonti + 2] + 1]) lanciaEccezione(9, "invalid datagram length"); else heap_VALORE[oggetto_fonti + 3] = voce_CONTA_NUMERI; return;
            }
            if (comando_CODICE == 182 && (Word_SMS(nome_costante, "getData") && Word_SMS(descrittore_costante, "()[B") || Word_SMS(nome_costante, "getLength") && Word_SMS(descrittore_costante, "()I") || Word_SMS(nome_costante, "getAddress") && Word_SMS(descrittore_costante, "()Ljava/net/InetAddress;") || Word_SMS(nome_costante, "getPort") && Word_SMS(descrittore_costante, "()I"))) {
                int oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, 16)) return;
                int voce_funzione = Word_SMS(nome_costante, "getData") ? 2 : Word_SMS(nome_costante, "getLength") ? 3 : Word_SMS(nome_costante, "getAddress") ? 4 : 5;
                inserisciValore(heap_VALORE[oggetto_fonti + voce_funzione], voce_funzione == 2 || voce_funzione == 4 ? 2 : 1); return;
            }
        }
        if (Word_SMS(proprietario, "java/net/DatagramSocket")) {
            if (comando_CODICE == 183 && Word_SMS(nome_costante, "<init>") && (Word_SMS(descrittore_costante, "()V") || Word_SMS(descrittore_costante, "(I)V"))) {
                int numero_di_porta = Word_SMS(descrittore_costante, "()V") ? 0 : sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, 15)) return;
                if (numero_di_porta < 0 || numero_di_porta > 65535) { lanciaEccezione(9, "invalid port"); return; }
                int numeroDelFileAperto = spazio_utente.aperto_rete(numero_di_porta); if (numeroDelFileAperto < 0) lanciaEccezione(39, "UDP socket/bind failed"); else heap_VALORE[oggetto_fonti + 2] = numeroDelFileAperto; return;
            }
            if (comando_CODICE == 182 && Word_SMS(nome_costante, "setSoTimeout") && Word_SMS(descrittore_costante, "(I)V")) {
                int tempoInMillisecondi = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, 15)) return;
                if (tempoInMillisecondi < 0) lanciaEccezione(9, "negative timeout"); else heap_VALORE[oggetto_fonti + 3] = tempoInMillisecondi; return;
            }
            if (comando_CODICE == 182 && Word_SMS(nome_costante, "getLocalPort") && Word_SMS(descrittore_costante, "()I")) { int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, 15)) inserisciValore(heap_VALORE[oggetto_fonti + 2] < 0 ? -1 : spazio_utente.rete_porta(heap_VALORE[oggetto_fonti + 2]), 1); return; }
            if (comando_CODICE == 182 && Word_SMS(nome_costante, "isClosed") && Word_SMS(descrittore_costante, "()Z")) { int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, 15)) inserisciValore(heap_VALORE[oggetto_fonti + 2] < 0 ? 1 : 0, 1); return; }
            if (comando_CODICE == 182 && Word_SMS(nome_costante, "close") && Word_SMS(descrittore_costante, "()V")) { int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, 15) && heap_VALORE[oggetto_fonti + 2] >= 0) { spazio_utente.Chiudi_File_descrittore(heap_VALORE[oggetto_fonti + 2]); heap_VALORE[oggetto_fonti + 2] = -1; } return; }
            if (comando_CODICE == 182 && (Word_SMS(nome_costante, "send") || Word_SMS(nome_costante, "receive")) && Word_SMS(descrittore_costante, "(Ljava/net/DatagramPacket;)V")) {
                int pacchetto = sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(pacchetto, 16) || !oggetto_VALORE(oggetto_fonti, 15)) return;
                int dati_array = heap_VALORE[pacchetto + 2], valido_durata = heap_VALORE[pacchetto + 3], numeroDelFileAperto = heap_VALORE[oggetto_fonti + 2];
                if (numeroDelFileAperto < 0) { lanciaEccezione(39, "socket closed"); return; }
                if (Word_SMS(nome_costante, "send")) {
                    if (!oggetto_VALORE(heap_VALORE[pacchetto + 4], 14)) return;
                    if (valido_durata > 512) { lanciaEccezione(11, "datagram limit (512 bytes)"); return; }
                    for (int Loop_INDICE = 0; Loop_INDICE < valido_durata; Loop_INDICE++) valoreTemporaneoDiRete[Loop_INDICE] = heap_VALORE[dati_array + 2 + Loop_INDICE];
                    if (spazio_utente.inviare_rete(numeroDelFileAperto, heap_VALORE[heap_VALORE[pacchetto + 4] + 2], heap_VALORE[pacchetto + 5], valoreTemporaneoDiRete, valido_durata) < 0) lanciaEccezione(11, "UDP send failed");
                } else {
                    int voce_CONTA_NUMERI = spazio_utente.ricevere_rete(numeroDelFileAperto, valoreTemporaneoDiRete, valido_durata > 512 ? 512 : valido_durata);
                    if (voce_CONTA_NUMERI == -11) {
                        int posizione_corrente = spazio_utente.millisecondo();
                        if (heap_VALORE[oggetto_fonti + 4] == 0) heap_VALORE[oggetto_fonti + 4] = posizione_corrente + 1;
                        if (heap_VALORE[oggetto_fonti + 3] > 0 && posizione_corrente - (heap_VALORE[oggetto_fonti + 4] - 1) >= heap_VALORE[oggetto_fonti + 3]) { heap_VALORE[oggetto_fonti + 4] = 0; lanciaEccezione(19, "receive timed out"); return; }
                        inserisciValore(oggetto_fonti, 2); inserisciValore(pacchetto, 2); frame_funzione[frame_INDICE] = frame_istruzione[frame_INDICE]; richiesta_di_modifica = true; return;
                    }
                    heap_VALORE[oggetto_fonti + 4] = 0;
                    if (voce_CONTA_NUMERI < 0) { lanciaEccezione(11, "UDP receive failed"); return; }
                    for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) heap_VALORE[dati_array + 2 + Loop_INDICE] = (byte)valoreTemporaneoDiRete[Loop_INDICE];
                    heap_VALORE[pacchetto + 3] = voce_CONTA_NUMERI; heap_VALORE[pacchetto + 4] = e_mail_oggetto(valoreTemporaneoDiRete[513]); heap_fonti[pacchetto + 4] = 1; heap_VALORE[pacchetto + 5] = valoreTemporaneoDiRete[512];
                }
                return;
            }
        }
        errore_VALORE("unsupported java.net method");
    }
    static boolean attendiFlusso(int oggetto_fonti) {
        int posizione_corrente = spazio_utente.millisecondo();
        if (heap_VALORE[oggetto_fonti + 5] == 0) heap_VALORE[oggetto_fonti + 5] = posizione_corrente + 1;
        if (heap_VALORE[oggetto_fonti + 3] > 0 && posizione_corrente - (heap_VALORE[oggetto_fonti + 5] - 1) >= heap_VALORE[oggetto_fonti + 3]) { heap_VALORE[oggetto_fonti + 5] = 0; lanciaEccezione(19, "stream wait timed out"); return false; }
        frame_funzione[frame_INDICE] = frame_istruzione[frame_INDICE]; richiesta_di_modifica = true; return true;
    }
    static void invocaFlusso(int proprietario, int nome_costante, int descrittore_costante, int comando_CODICE) {
        boolean ricevere_pagina = Word_SMS(proprietario, "java/net/ServerSocket"), Stream = Word_SMS(proprietario, "java/io/InputStream") || Word_SMS(proprietario, "java/io/OutputStream");
        if (!Stream && comando_CODICE == 183 && Word_SMS(nome_costante, "<init>")) {
            boolean reparto_IT_vuota_Stato = Word_SMS(descrittore_costante, "()V"), nomePresente = Word_SMS(descrittore_costante, "(Ljava/lang/String;I)V"), conIndirizzo = Word_SMS(descrittore_costante, "(Ljava/net/InetAddress;I)V");
            if (!(reparto_IT_vuota_Stato || ricevere_pagina && Word_SMS(descrittore_costante, "(I)V") || !ricevere_pagina && (nomePresente || conIndirizzo))) { errore_VALORE("unsupported socket constructor"); return; }
            int numero_di_porta = reparto_IT_vuota_Stato ? 0 : sottraiOperandi(1), e_mail_fonti = nomePresente || conIndirizzo ? sottraiOperandi(2) : 0, oggetto_fonti = sottraiOperandi(2);
            if (!oggetto_VALORE(oggetto_fonti, ricevere_pagina ? 18 : 17)) return;
            if (numero_di_porta < 0 || numero_di_porta > 65535) { lanciaEccezione(9, "invalid port"); return; }
            if (conIndirizzo && !oggetto_VALORE(e_mail_fonti, 14)) return;
            int ID_rete = nomePresente ? decodificaIndirizzo(e_mail_fonti) : conIndirizzo ? heap_VALORE[e_mail_fonti + 2] : 0x7f000001;
            if (errore || oggettoLanciato != 0) return;
            int numeroDelFileAperto = spazio_utente.Stream_controllo(0, 0, 0); if (numeroDelFileAperto < 0) { lanciaEccezione(39, "socket slots exhausted"); return; }
            int valoreElaborato = reparto_IT_vuota_Stato ? 0 : ricevere_pagina ? spazio_utente.Stream_controllo(1, numeroDelFileAperto, numero_di_porta) : spazio_utente.CONNETTI_Stream(numeroDelFileAperto, ID_rete, numero_di_porta);
            if (valoreElaborato < 0) { spazio_utente.Chiudi_File_descrittore(numeroDelFileAperto); lanciaEccezione(39, "socket bind/connect failed"); return; }
            heap_VALORE[oggetto_fonti + 2] = numeroDelFileAperto; heap_VALORE[oggetto_fonti + 4] = numero_di_porta; heap_VALORE[oggetto_fonti + 6] = reparto_IT_vuota_Stato ? 0 : 1; return;
        }
        if (!Stream && Word_SMS(nome_costante, "setSoTimeout") && Word_SMS(descrittore_costante, "(I)V")) { int tempoInMillisecondi = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, ricevere_pagina ? 18 : 17)) return; if (tempoInMillisecondi < 0) lanciaEccezione(9, "negative timeout"); else heap_VALORE[oggetto_fonti + 3] = tempoInMillisecondi; return; }
        if (!Stream && Word_SMS(nome_costante, "close") && Word_SMS(descrittore_costante, "()V")) { int oggetto_fonti = sottraiOperandi(2); if (oggetto_VALORE(oggetto_fonti, ricevere_pagina ? 18 : 17) && heap_VALORE[oggetto_fonti + 2] >= 0) { spazio_utente.Chiudi_File_descrittore(heap_VALORE[oggetto_fonti + 2]); heap_VALORE[oggetto_fonti + 2] = -1; } return; }
        if (!Stream && (Word_SMS(nome_costante, "getLocalPort") || Word_SMS(nome_costante, "getPort") || Word_SMS(nome_costante, "isClosed") || Word_SMS(nome_costante, "isConnected"))) {
            int oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, ricevere_pagina ? 18 : 17)) return;
            inserisciValore(Word_SMS(nome_costante, "isClosed") ? heap_VALORE[oggetto_fonti + 2] < 0 ? 1 : 0 : Word_SMS(nome_costante, "isConnected") ? heap_VALORE[oggetto_fonti + 6] : Word_SMS(nome_costante, "getPort") ? heap_VALORE[oggetto_fonti + 4] : heap_VALORE[oggetto_fonti + 2] < 0 ? -1 : spazio_utente.Stream_controllo(4, heap_VALORE[oggetto_fonti + 2], 0), 1); return;
        }
        if (ricevere_pagina && Word_SMS(nome_costante, "accept") && Word_SMS(descrittore_costante, "()Ljava/net/Socket;")) {
            int oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, 18)) return; int numeroDelFileAperto = spazio_utente.Stream_controllo(3, heap_VALORE[oggetto_fonti + 2], 0);
            if (numeroDelFileAperto == -11) { if (attendiFlusso(oggetto_fonti)) inserisciValore(oggetto_fonti, 2); return; }
            heap_VALORE[oggetto_fonti + 5] = 0; if (numeroDelFileAperto < 0) { lanciaEccezione(11, "accept failed"); return; }
            int valoreRestituito = allocare_Memoria(17, 5); if (errore) { spazio_utente.Chiudi_File_descrittore(numeroDelFileAperto); return; } heap_VALORE[valoreRestituito + 2] = numeroDelFileAperto; heap_VALORE[valoreRestituito + 4] = spazio_utente.Stream_controllo(5, numeroDelFileAperto, 0); heap_VALORE[valoreRestituito + 6] = 1; inserisciValore(valoreRestituito, 2); return;
        }
        if (!ricevere_pagina && !Stream && ((Word_SMS(nome_costante, "getInputStream") && Word_SMS(descrittore_costante, "()Ljava/io/InputStream;")) || (Word_SMS(nome_costante, "getOutputStream") && Word_SMS(descrittore_costante, "()Ljava/io/OutputStream;")))) {
            int oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, 17)) return; if (heap_VALORE[oggetto_fonti + 2] < 0 || heap_VALORE[oggetto_fonti + 6] == 0) { lanciaEccezione(39, "socket is not connected"); return; }
            int valoreRestituito = allocare_Memoria(19, 4); if (errore) return; heap_VALORE[valoreRestituito + 2] = oggetto_fonti; heap_fonti[valoreRestituito + 2] = 1; heap_VALORE[valoreRestituito + 3] = Word_SMS(nome_costante, "getInputStream") ? 0 : 1; inserisciValore(valoreRestituito, 2); return;
        }
        if (Stream) {
            boolean letturaEseguita = Word_SMS(nome_costante, "read"), reparto_IT_scrivere_operazione = Word_SMS(nome_costante, "write"), Blocca = Word_SMS(descrittore_costante, "([B)I") || Word_SMS(descrittore_costante, "([B)V"), reparto_IT_MATRICE_SECONDARIA = Word_SMS(descrittore_costante, "([BII)I") || Word_SMS(descrittore_costante, "([BII)V");
            int voce_CONTA_NUMERI = reparto_IT_MATRICE_SECONDARIA ? sottraiOperandi(1) : 0, scostamentoIniziale = reparto_IT_MATRICE_SECONDARIA ? sottraiOperandi(1) : 0, dati_array = Blocca || reparto_IT_MATRICE_SECONDARIA ? sottraiOperandi(2) : 0;
            int dati_VALORE = reparto_IT_scrivere_operazione && Word_SMS(descrittore_costante, "(I)V") ? sottraiOperandi(1) : 0, oggetto_fonti = sottraiOperandi(2);
            if (!oggetto_VALORE(oggetto_fonti, 19)) return; int padre_fonti = heap_VALORE[oggetto_fonti + 2], numeroDelFileAperto = heap_VALORE[padre_fonti + 2];
            if (numeroDelFileAperto < 0) { lanciaEccezione(11, "stream closed"); return; }
            if (Word_SMS(nome_costante, "close") && Word_SMS(descrittore_costante, "()V")) { spazio_utente.Chiudi_File_descrittore(numeroDelFileAperto); heap_VALORE[padre_fonti + 2] = -1; return; }
            if (Word_SMS(nome_costante, "flush") && Word_SMS(descrittore_costante, "()V")) return;
            if ((!letturaEseguita && !reparto_IT_scrivere_operazione) || letturaEseguita != (heap_VALORE[oggetto_fonti + 3] == 0)) { errore_VALORE("unsupported stream operation"); return; }
            if (Blocca || reparto_IT_MATRICE_SECONDARIA) { if (!oggetto_VALORE(dati_array, 20)) return; if (Blocca) voce_CONTA_NUMERI = heap_VALORE[dati_array + 1]; if (scostamentoIniziale < 0 || voce_CONTA_NUMERI < 0 || scostamentoIniziale > heap_VALORE[dati_array + 1] - voce_CONTA_NUMERI) { lanciaEccezione(6, "stream array bounds"); return; } }
            else voce_CONTA_NUMERI = 1;
            if (voce_CONTA_NUMERI == 0) { if (letturaEseguita) inserisciValore(0, 1); return; }
            int Completate_CONTA_NUMERI = reparto_IT_scrivere_operazione ? heap_VALORE[oggetto_fonti + 4] : 0, valoreElaborato = 0;
            while (Completate_CONTA_NUMERI < voce_CONTA_NUMERI) {
                valoreElaborato = letturaEseguita ? spazio_utente.leggiUnByteDalFile(numeroDelFileAperto) : spazio_utente.scriviUnByteNelFile(numeroDelFileAperto, Blocca || reparto_IT_MATRICE_SECONDARIA ? heap_VALORE[dati_array + 2 + scostamentoIniziale + Completate_CONTA_NUMERI] : dati_VALORE);
                if (valoreElaborato < 0 || letturaEseguita && valoreElaborato == 256) break;
                if (letturaEseguita && (Blocca || reparto_IT_MATRICE_SECONDARIA)) heap_VALORE[dati_array + 2 + scostamentoIniziale + Completate_CONTA_NUMERI] = (byte)valoreElaborato;
                Completate_CONTA_NUMERI++; if (letturaEseguita && !(Blocca || reparto_IT_MATRICE_SECONDARIA)) break;
            }
            if (valoreElaborato == -11 && (reparto_IT_scrivere_operazione || Completate_CONTA_NUMERI == 0)) {
                heap_VALORE[oggetto_fonti + 4] = Completate_CONTA_NUMERI;
                if (attendiFlusso(padre_fonti)) { inserisciValore(oggetto_fonti, 2); if (Blocca || reparto_IT_MATRICE_SECONDARIA) inserisciValore(dati_array, 2); if (reparto_IT_MATRICE_SECONDARIA) { inserisciValore(scostamentoIniziale, 1); inserisciValore(voce_CONTA_NUMERI, 1); } if (reparto_IT_scrivere_operazione && !(Blocca || reparto_IT_MATRICE_SECONDARIA)) inserisciValore(dati_VALORE, 1); } return;
            }
            heap_VALORE[oggetto_fonti + 4] = 0; heap_VALORE[padre_fonti + 5] = 0;
            if (valoreElaborato < 0 && valoreElaborato != -11) { lanciaEccezione(11, "stream I/O failed"); return; }
            if (letturaEseguita) inserisciValore(Completate_CONTA_NUMERI == 0 && valoreElaborato == 256 ? -1 : Blocca || reparto_IT_MATRICE_SECONDARIA ? Completate_CONTA_NUMERI : valoreElaborato, 1); return;
        }
        errore_VALORE("unsupported Socket/ServerSocket method");
    }
    static int[] schermata_fonti = new int[32], testoTemporaneoDelloSchermo = new int[256], pianificaPerDopo = new int[8];
    static int conteggioSuccessivo;
    static int[] valoreCoreanoSuccessivo = new int[8];
    static boolean gestioneEventoInCorso;
    static int classeDelloSchermoCoreano(int nome_costante) {
        if (Word_SMS(nome_costante, "Italiano/nativo/Finestra")) return 24;
        if (Word_SMS(nome_costante, "Italiano/nativo/Etichetta")) return 26;
        if (Word_SMS(nome_costante, "Italiano/nativo/pulsante")) return 27;
        if (Word_SMS(nome_costante, "Italiano/nativo/campo_di_testo")) return 28;
        if (Word_SMS(nome_costante, "Italiano/nativo/Action_informativa")) return 29;
        return 0;
    }
    static boolean gestoreDelloSchermoCoreano(int nome_costante) {
        return classeDelloSchermoCoreano(nome_costante) != 0 || Word_SMS(nome_costante, "Italiano/nativo/schermata_elemento") || Word_SMS(nome_costante, "Italiano/nativo/evento_coda");
    }
    static int schermata_Corso(int nome_costante) {
        int ClasseCoreana = classeDelloSchermoCoreano(nome_costante); if (ClasseCoreana != 0) return ClasseCoreana;
        if (Word_SMS(nome_costante, "javax/swing/JFrame")) return 24;
        if (Word_SMS(nome_costante, "javax/swing/JPanel")) return 25;
        if (Word_SMS(nome_costante, "javax/swing/JLabel")) return 26;
        if (Word_SMS(nome_costante, "javax/swing/JButton")) return 27;
        if (Word_SMS(nome_costante, "javax/swing/JTextField")) return 28;
        if (Word_SMS(nome_costante, "java/awt/event/ActionEvent")) return 29;
        if (Word_SMS(nome_costante, "java/awt/FlowLayout")) return 30;
        return 0;
    }
    static boolean schermata_proprietario(int nome_costante) {
        return schermata_Corso(nome_costante) != 0 || Word_SMS(nome_costante, "java/awt/Component") || Word_SMS(nome_costante, "java/awt/Container") || Word_SMS(nome_costante, "javax/swing/JComponent") || Word_SMS(nome_costante, "javax/swing/AbstractButton") || Word_SMS(nome_costante, "javax/swing/text/JTextComponent") || Word_SMS(nome_costante, "javax/swing/SwingUtilities");
    }
    static boolean schermata_oggetto(int oggetto_fonti) { if (!reparto_IT_valido_oggetto(oggetto_fonti)) return false; if (heap_VALORE[oggetto_fonti] < 24 || heap_VALORE[oggetto_fonti] > 28) { errore_VALORE("unsupported Swing receiver"); return false; } return true; }
    static void set_schermata_carattere(int oggetto_fonti, int SMS_fonti) {
        if (SMS_fonti != 0 && !oggetto_VALORE(SMS_fonti, 1)) return;
        int voce_CONTA_NUMERI = SMS_fonti == 0 ? 0 : heap_VALORE[SMS_fonti + 1]; if (voce_CONTA_NUMERI > 254) { lanciaEccezione(9, "GUI text limit"); return; }
        for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) testoTemporaneoDelloSchermo[Loop_INDICE] = heap_VALORE[SMS_fonti + 2 + Loop_INDICE];
        if (spazio_utente.schermata_SMS(heap_VALORE[oggetto_fonti + 2], testoTemporaneoDelloSchermo, voce_CONTA_NUMERI) < 0) { lanciaEccezione(9, "GUI text too long/invalid"); return; }
        heap_VALORE[oggetto_fonti + 3] = SMS_fonti; heap_fonti[oggetto_fonti + 3] = 1;
    }
    static int leggiCarattereDalloSchermo(int oggetto_fonti) {
        int account_VALORE = heap_VALORE[oggetto_fonti + 2], voce_CONTA_NUMERI = spazio_utente.schermata_connessione(8, account_VALORE, 0, 0, 0, 0), quantitàUtilizzata = 0;
        if (voce_CONTA_NUMERI < 0) { errore_VALORE("GUI text read failed"); return 0; }
        for (int Loop_INDICE = 0; Loop_INDICE < voce_CONTA_NUMERI; Loop_INDICE++) { int valoreCodificato = spazio_utente.schermata_connessione(9, account_VALORE, Loop_INDICE, 0, 0, 0); if (valoreCodificato >= 65536) { valoreCodificato -= 65536; testoTemporaneoDelloSchermo[quantitàUtilizzata++] = 0xd800 | valoreCodificato >> 10; testoTemporaneoDelloSchermo[quantitàUtilizzata++] = 0xdc00 | valoreCodificato & 1023; } else testoTemporaneoDelloSchermo[quantitàUtilizzata++] = valoreCodificato; }
        int valoreRestituito = allocare_Memoria(1, quantitàUtilizzata); if (!errore) for (int Loop_INDICE = 0; Loop_INDICE < quantitàUtilizzata; Loop_INDICE++) heap_VALORE[valoreRestituito + 2 + Loop_INDICE] = testoTemporaneoDelloSchermo[Loop_INDICE]; return valoreRestituito;
    }
    /* Italiano 객체를 직접 만들고 kernel_VALORE schermata 기능에 연결한다. Swing oggetto_VALORE/어댑터를 만들지 않는다. */
    static void invocaSchermoCoreano(int proprietario, int nome_costante, int descrittore_costante, int comando_CODICE) {
        if (Word_SMS(proprietario, "Italiano/nativo/evento_coda")) {
            if (comando_CODICE == 184 && Word_SMS(nome_costante, "invocaPiùTardi") && Word_SMS(descrittore_costante, "(LItaliano/nativo/AttivitàEseguibile;)V")) {
                int task_Action = sottraiOperandi(2); if (!reparto_IT_valido_oggetto(task_Action)) return;
                if (conteggioSuccessivo == 8) { errore_VALORE("schermata Attività 대기열이 가득 찼습니다"); return; }
                valoreCoreanoSuccessivo[conteggioSuccessivo] = 1; pianificaPerDopo[conteggioSuccessivo++] = task_Action; return;
            }
            if (comando_CODICE == 184 && Word_SMS(nome_costante, "distribuzioneEventiInCorso") && Word_SMS(descrittore_costante, "()Z")) { inserisciValore(gestioneEventoInCorso ? 1 : 0, 1); return; }
            errore_VALORE("지원하지 않는 Italiano schermata 일정 invocaRoutine"); return;
        }
        if (Word_SMS(proprietario, "Italiano/nativo/Action_informativa")) {
            int informativa = sottraiOperandi(2); if (!oggetto_VALORE(informativa, 29) || heap_VALORE[informativa + 3] == 0) return;
            if (Word_SMS(nome_costante, "origine_evento") && Word_SMS(descrittore_costante, "()LItaliano/nativo/schermata_elemento;")) inserisciValore(heap_VALORE[informativa + 2], 2);
            else if (Word_SMS(nome_costante, "comando_SMS") && Word_SMS(descrittore_costante, "()Ljava/lang/String;")) inserisciValore(leggiCarattereDalloSchermo(heap_VALORE[informativa + 2]), 2);
            else if (Word_SMS(nome_costante, "INDICE") && Word_SMS(descrittore_costante, "()I")) inserisciValore(1001, 1);
            else errore_VALORE("지원하지 않는 Italiano Azione informativa invocaRoutine"); return;
        }
        if (comando_CODICE == 183 && Word_SMS(nome_costante, "<init>")) {
            int Kind_VALORE = classeDelloSchermoCoreano(proprietario), valoreRicevuto = 0, posizioneOrizzontale = 0, Verticale_funzione = 0, estensioneInLarghezza = 0, altezza_VALORE = 0;
            if (Kind_VALORE == 24 && Word_SMS(descrittore_costante, "(Ljava/lang/String;II)V")) {
                altezza_VALORE = sottraiOperandi(1); estensioneInLarghezza = sottraiOperandi(1); posizioneOrizzontale = (spazio_utente.larghezzaDelloSchermo() - estensioneInLarghezza) / 2; Verticale_funzione = (spazio_utente.schermata_altezza() - altezza_VALORE) / 2;
            } else if ((Kind_VALORE == 26 || Kind_VALORE == 28) && Word_SMS(descrittore_costante, "(Ljava/lang/String;IIII)V") || Kind_VALORE == 27 && Word_SMS(descrittore_costante, "(Ljava/lang/String;IIIILItaliano/nativo/DestinatarioAzioni;)V")) {
                if (Kind_VALORE == 27) valoreRicevuto = sottraiOperandi(2);
                altezza_VALORE = sottraiOperandi(1); estensioneInLarghezza = sottraiOperandi(1); Verticale_funzione = sottraiOperandi(1); posizioneOrizzontale = sottraiOperandi(1);
            } else { errore_VALORE("지원하지 않는 Italiano schermata 생성자"); return; }
            int testo = sottraiOperandi(2), elemento_VALORE = sottraiOperandi(2); if (!schermata_oggetto(elemento_VALORE)) return;
            if (estensioneInLarghezza < 1 || altezza_VALORE < 1 || posizioneOrizzontale < 0 || Verticale_funzione < 0 || estensioneInLarghezza > spazio_utente.larghezzaDelloSchermo() - posizioneOrizzontale || altezza_VALORE > spazio_utente.schermata_altezza() - Verticale_funzione) { lanciaEccezione(27, "schermata 영역을 벗어난 크기입니다"); return; }
            int INDICE = spazio_utente.schermata_connessione(0, Kind_VALORE - 23, 0, 0, 0, 0);
            if (INDICE < 1 || INDICE > 32) { errore_VALORE("schermata elemento_VALORE 자리가 가득 찼습니다"); return; }
            heap_VALORE[elemento_VALORE + 2] = INDICE; schermata_fonti[INDICE - 1] = elemento_VALORE;
            heap_VALORE[elemento_VALORE + 5] = posizioneOrizzontale; heap_VALORE[elemento_VALORE + 6] = Verticale_funzione; heap_VALORE[elemento_VALORE + 7] = estensioneInLarghezza; heap_VALORE[elemento_VALORE + 8] = altezza_VALORE; heap_VALORE[elemento_VALORE + 10] = 2;
            heap_VALORE[elemento_VALORE + 4] = valoreRicevuto; heap_fonti[elemento_VALORE + 4] = 1; heap_VALORE[elemento_VALORE + 12] = 1;
            spazio_utente.schermata_connessione(1, INDICE, posizioneOrizzontale, Verticale_funzione, estensioneInLarghezza, altezza_VALORE);
            if (Kind_VALORE == 24) spazio_utente.schermata_connessione(7, INDICE, 2, 0, 0, 0);
            set_schermata_carattere(elemento_VALORE, testo); return;
        }
        if (comando_CODICE != 182) { errore_VALORE("잘못된 Italiano schermata invocaRoutine comando"); return; }
        if (Word_SMS(nome_costante, "scrivere_SMS") && Word_SMS(descrittore_costante, "(Ljava/lang/String;)V")) {
            int testo = sottraiOperandi(2), elemento_VALORE = sottraiOperandi(2); if (schermata_oggetto(elemento_VALORE)) set_schermata_carattere(elemento_VALORE, testo); return;
        }
        if (Word_SMS(nome_costante, "leggiTesto") && Word_SMS(descrittore_costante, "()Ljava/lang/String;")) {
            int elemento_VALORE = sottraiOperandi(2); if (schermata_oggetto(elemento_VALORE)) inserisciValore(leggiCarattereDalloSchermo(elemento_VALORE), 2); return;
        }
        if (Word_SMS(nome_costante, "impostaDestinatarioDelleAzioni") && Word_SMS(descrittore_costante, "(LItaliano/nativo/DestinatarioAzioni;)V")) {
            int valoreRicevuto = sottraiOperandi(2), elemento_VALORE = sottraiOperandi(2);
            if (schermata_oggetto(elemento_VALORE)) { heap_VALORE[elemento_VALORE + 4] = valoreRicevuto; heap_fonti[elemento_VALORE + 4] = 1; heap_VALORE[elemento_VALORE + 12] = 1; } return;
        }
        if (Word_SMS(nome_costante, "Aggiungi_elemento") && Word_SMS(descrittore_costante, "(LItaliano/nativo/schermata_elemento;)V")) {
            int figlio_VALORE = sottraiOperandi(2), padre_VALORE = sottraiOperandi(2); if (!schermata_oggetto(figlio_VALORE) || !schermata_oggetto(padre_VALORE)) return;
            if (spazio_utente.schermata_connessione(2, heap_VALORE[padre_VALORE + 2], heap_VALORE[figlio_VALORE + 2], 0, 0, 0) < 0) { lanciaEccezione(27, "잘못된 schermata 부모입니다"); return; }
            heap_VALORE[figlio_VALORE + 11] = padre_VALORE; heap_fonti[figlio_VALORE + 11] = 1; return;
        }
        if (Word_SMS(nome_costante, "impostaLimiti") && Word_SMS(descrittore_costante, "(IIII)V")) {
            int altezza_VALORE = sottraiOperandi(1), estensioneInLarghezza = sottraiOperandi(1), Verticale_funzione = sottraiOperandi(1), posizioneOrizzontale = sottraiOperandi(1), elemento_VALORE = sottraiOperandi(2); if (!schermata_oggetto(elemento_VALORE)) return;
            if (spazio_utente.schermata_connessione(1, heap_VALORE[elemento_VALORE + 2], posizioneOrizzontale, Verticale_funzione, estensioneInLarghezza, altezza_VALORE) < 0) { lanciaEccezione(27, "schermata 영역을 벗어난 자리입니다"); return; }
            heap_VALORE[elemento_VALORE + 5] = posizioneOrizzontale; heap_VALORE[elemento_VALORE + 6] = Verticale_funzione; heap_VALORE[elemento_VALORE + 7] = estensioneInLarghezza; heap_VALORE[elemento_VALORE + 8] = altezza_VALORE; return;
        }
        if ((Word_SMS(nome_costante, "mostrare_finestra") || Word_SMS(nome_costante, "Chiudi")) && Word_SMS(descrittore_costante, "()V")) {
            boolean Visibilità_VALORE = Word_SMS(nome_costante, "mostrare_finestra"); int elemento_VALORE = sottraiOperandi(2); if (!schermata_oggetto(elemento_VALORE)) return;
            if (spazio_utente.schermata_connessione(Visibilità_VALORE ? 3 : 4, heap_VALORE[elemento_VALORE + 2], Visibilità_VALORE ? 1 : 0, 0, 0, 0) < 0) { errore_VALORE("화면은 interattivo 명령에서 실행해야 합니다"); return; }
            heap_VALORE[elemento_VALORE + 9] = Visibilità_VALORE ? 1 : 0; return;
        }
        if (Word_SMS(nome_costante, "èVisibile") && Word_SMS(descrittore_costante, "()Z")) { int elemento_VALORE = sottraiOperandi(2); if (schermata_oggetto(elemento_VALORE)) inserisciValore(heap_VALORE[elemento_VALORE + 9], 1); return; }
        errore_VALORE("지원하지 않는 Italiano schermata metodo_VALORE");
    }
    static void invocaSchermo(int proprietario, int nome_costante, int descrittore_costante, int comando_CODICE) {
        if (Word_SMS(proprietario, "javax/swing/SwingUtilities")) {
            if (comando_CODICE == 184 && Word_SMS(nome_costante, "invokeLater") && Word_SMS(descrittore_costante, "(Ljava/lang/Runnable;)V")) { int oggetto_fonti = sottraiOperandi(2); if (!reparto_IT_valido_oggetto(oggetto_fonti)) return; if (conteggioSuccessivo == 8) { errore_VALORE("invokeLater queue full"); return; } pianificaPerDopo[conteggioSuccessivo++] = oggetto_fonti; return; }
            if (comando_CODICE == 184 && Word_SMS(nome_costante, "isEventDispatchThread") && Word_SMS(descrittore_costante, "()Z")) { inserisciValore(gestioneEventoInCorso ? 1 : 0, 1); return; }
            errore_VALORE("unsupported SwingUtilities method"); return;
        }
        if (Word_SMS(proprietario, "java/awt/event/ActionEvent")) {
            int oggetto_fonti = sottraiOperandi(2); if (!oggetto_VALORE(oggetto_fonti, 29)) return;
            if (Word_SMS(nome_costante, "getSource") && Word_SMS(descrittore_costante, "()Ljava/lang/Object;")) inserisciValore(heap_VALORE[oggetto_fonti + 2], 2);
            else if (Word_SMS(nome_costante, "getActionCommand") && Word_SMS(descrittore_costante, "()Ljava/lang/String;")) inserisciValore(leggiCarattereDalloSchermo(heap_VALORE[oggetto_fonti + 2]), 2);
            else if (Word_SMS(nome_costante, "getID") && Word_SMS(descrittore_costante, "()I")) inserisciValore(1001, 1);
            else errore_VALORE("unsupported ActionEvent method"); return;
        }
        if (comando_CODICE == 183 && Word_SMS(nome_costante, "<init>")) {
            int COLONNE = 0, SMS_fonti = 0;
            if (Word_SMS(descrittore_costante, "(I)V")) COLONNE = sottraiOperandi(1);
            else if (Word_SMS(descrittore_costante, "(Ljava/lang/String;I)V")) { COLONNE = sottraiOperandi(1); SMS_fonti = sottraiOperandi(2); }
            else if (Word_SMS(descrittore_costante, "(Ljava/lang/String;)V")) SMS_fonti = sottraiOperandi(2);
            else if (Word_SMS(descrittore_costante, "(Ljava/awt/LayoutManager;)V")) sottraiOperandi(2);
            else if (!Word_SMS(descrittore_costante, "()V")) { errore_VALORE("unsupported Swing constructor"); return; }
            int oggetto_fonti = sottraiOperandi(2); if (!reparto_IT_valido_oggetto(oggetto_fonti)) return;
            if (heap_VALORE[oggetto_fonti] == 30) { errore_VALORE("FlowLayout is not implemented; use setLayout(null) and bounds"); return; }
            if (!schermata_oggetto(oggetto_fonti) || COLONNE < 0) return;
            int account_VALORE = spazio_utente.schermata_connessione(0, heap_VALORE[oggetto_fonti] - 23, 0, 0, 0, 0);
            if (account_VALORE < 1 || account_VALORE > 32) { errore_VALORE("GUI widget slots exhausted"); return; }
            heap_VALORE[oggetto_fonti + 2] = account_VALORE; schermata_fonti[account_VALORE - 1] = oggetto_fonti; heap_VALORE[oggetto_fonti + 5] = heap_VALORE[oggetto_fonti] == 24 ? 130 : 16; heap_VALORE[oggetto_fonti + 6] = heap_VALORE[oggetto_fonti] == 24 ? 110 : 16;
            heap_VALORE[oggetto_fonti + 7] = heap_VALORE[oggetto_fonti] == 24 ? 380 : 220; heap_VALORE[oggetto_fonti + 8] = heap_VALORE[oggetto_fonti] == 24 ? 240 : 28; heap_VALORE[oggetto_fonti + 10] = 1;
            set_schermata_carattere(oggetto_fonti, SMS_fonti); return;
        }
        if (Word_SMS(nome_costante, "setText") || Word_SMS(nome_costante, "setTitle")) { int SMS_fonti = sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2); if (schermata_oggetto(oggetto_fonti) && Word_SMS(descrittore_costante, "(Ljava/lang/String;)V")) set_schermata_carattere(oggetto_fonti, SMS_fonti); return; }
        if (Word_SMS(nome_costante, "getText") || Word_SMS(nome_costante, "getTitle")) { int oggetto_fonti = sottraiOperandi(2); if (schermata_oggetto(oggetto_fonti) && Word_SMS(descrittore_costante, "()Ljava/lang/String;")) inserisciValore(leggiCarattereDalloSchermo(oggetto_fonti), 2); return; }
        if (Word_SMS(nome_costante, "addActionListener") && Word_SMS(descrittore_costante, "(Ljava/awt/event/ActionListener;)V")) { int ricevere_fonti = sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2); if (schermata_oggetto(oggetto_fonti)) { heap_VALORE[oggetto_fonti + 4] = ricevere_fonti; heap_fonti[oggetto_fonti + 4] = 1; } return; }
        if (Word_SMS(nome_costante, "getContentPane") && Word_SMS(descrittore_costante, "()Ljava/awt/Container;")) { int oggetto_fonti = sottraiOperandi(2); if (schermata_oggetto(oggetto_fonti)) inserisciValore(oggetto_fonti, 2); return; }
        if (Word_SMS(nome_costante, "setLayout") && Word_SMS(descrittore_costante, "(Ljava/awt/LayoutManager;)V")) { int Layout_fonti = sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2); if (schermata_oggetto(oggetto_fonti) && Layout_fonti != 0) errore_VALORE("only absolute layout (null) is supported"); return; }
        if (Word_SMS(nome_costante, "add") && (Word_SMS(descrittore_costante, "(Ljava/awt/Component;)Ljava/awt/Component;") || Word_SMS(descrittore_costante, "(Ljava/awt/Component;Ljava/lang/Object;)V"))) {
            boolean Layout_condizione = Word_SMS(descrittore_costante, "(Ljava/awt/Component;Ljava/lang/Object;)V"); if (Layout_condizione) sottraiOperandi(2);
            int figlio_fonti = sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2); if (!schermata_oggetto(figlio_fonti) || !schermata_oggetto(oggetto_fonti)) return;
            if (spazio_utente.schermata_connessione(2, heap_VALORE[oggetto_fonti + 2], heap_VALORE[figlio_fonti + 2], 0, 0, 0) < 0) { lanciaEccezione(9, "invalid GUI parent"); return; }
            heap_VALORE[figlio_fonti + 11] = oggetto_fonti; heap_fonti[figlio_fonti + 11] = 1; if (!Layout_condizione) inserisciValore(figlio_fonti, 2); return;
        }
        if (Word_SMS(nome_costante, "setBounds") && Word_SMS(descrittore_costante, "(IIII)V")) {
            int altezza_VALORE = sottraiOperandi(1), larghezza = sottraiOperandi(1), Y_coordinata = sottraiOperandi(1), coordinata_x = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2); if (!schermata_oggetto(oggetto_fonti)) return;
            if (spazio_utente.schermata_connessione(1, heap_VALORE[oggetto_fonti + 2], coordinata_x, Y_coordinata, larghezza, altezza_VALORE) < 0) { lanciaEccezione(9, "GUI bounds"); return; }
            heap_VALORE[oggetto_fonti + 5] = coordinata_x; heap_VALORE[oggetto_fonti + 6] = Y_coordinata; heap_VALORE[oggetto_fonti + 7] = larghezza; heap_VALORE[oggetto_fonti + 8] = altezza_VALORE; return;
        }
        if (Word_SMS(nome_costante, "setSize") && Word_SMS(descrittore_costante, "(II)V")) {
            int altezza_VALORE = sottraiOperandi(1), larghezza = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2); if (!schermata_oggetto(oggetto_fonti)) return;
            if (spazio_utente.schermata_connessione(1, heap_VALORE[oggetto_fonti + 2], heap_VALORE[oggetto_fonti + 5], heap_VALORE[oggetto_fonti + 6], larghezza, altezza_VALORE) < 0) lanciaEccezione(9, "GUI size"); else { heap_VALORE[oggetto_fonti + 7] = larghezza; heap_VALORE[oggetto_fonti + 8] = altezza_VALORE; } return;
        }
        if (Word_SMS(nome_costante, "setLocationRelativeTo") && Word_SMS(descrittore_costante, "(Ljava/awt/Component;)V")) { int percorsoRelativo = sottraiOperandi(2), oggetto_fonti = sottraiOperandi(2); if (!schermata_oggetto(oggetto_fonti)) return; if (percorsoRelativo != 0) { errore_VALORE("only screen centering supported"); return; } heap_VALORE[oggetto_fonti + 5] = (spazio_utente.larghezzaDelloSchermo() - heap_VALORE[oggetto_fonti + 7]) / 2; heap_VALORE[oggetto_fonti + 6] = (spazio_utente.schermata_altezza() - heap_VALORE[oggetto_fonti + 8]) / 2; spazio_utente.schermata_connessione(1, heap_VALORE[oggetto_fonti + 2], heap_VALORE[oggetto_fonti + 5], heap_VALORE[oggetto_fonti + 6], heap_VALORE[oggetto_fonti + 7], heap_VALORE[oggetto_fonti + 8]); return; }
        if (Word_SMS(nome_costante, "setDefaultCloseOperation") && Word_SMS(descrittore_costante, "(I)V")) { int norma = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2); if (schermata_oggetto(oggetto_fonti)) { if (norma < 0 || norma > 3) lanciaEccezione(9, "close policy"); else { heap_VALORE[oggetto_fonti + 10] = norma; spazio_utente.schermata_connessione(7, heap_VALORE[oggetto_fonti + 2], norma, 0, 0, 0); } } return; }
        if (Word_SMS(nome_costante, "setVisible") && Word_SMS(descrittore_costante, "(Z)V")) { int dati_VALORE = sottraiOperandi(1), oggetto_fonti = sottraiOperandi(2); if (schermata_oggetto(oggetto_fonti)) { int valoreElaborato = spazio_utente.schermata_connessione(3, heap_VALORE[oggetto_fonti + 2], dati_VALORE, 0, 0, 0); if (valoreElaborato < 0) errore_VALORE("Swing requires a standalone interactive command"); else heap_VALORE[oggetto_fonti + 9] = dati_VALORE; } return; }
        if (Word_SMS(nome_costante, "dispose") && Word_SMS(descrittore_costante, "()V")) { int oggetto_fonti = sottraiOperandi(2); if (schermata_oggetto(oggetto_fonti)) { spazio_utente.schermata_connessione(4, heap_VALORE[oggetto_fonti + 2], 0, 0, 0, 0); heap_VALORE[oggetto_fonti + 9] = 0; } return; }
        if (Word_SMS(nome_costante, "repaint") || Word_SMS(nome_costante, "validate")) { int oggetto_fonti = sottraiOperandi(2); if (!schermata_oggetto(oggetto_fonti) || !Word_SMS(descrittore_costante, "()V")) return; spazio_utente.schermata_connessione(1, heap_VALORE[oggetto_fonti + 2], heap_VALORE[oggetto_fonti + 5], heap_VALORE[oggetto_fonti + 6], heap_VALORE[oggetto_fonti + 7], heap_VALORE[oggetto_fonti + 8]); return; }
        if (Word_SMS(nome_costante, "isVisible") && Word_SMS(descrittore_costante, "()Z")) { int oggetto_fonti = sottraiOperandi(2); if (schermata_oggetto(oggetto_fonti)) inserisciValore(heap_VALORE[oggetto_fonti + 9], 1); return; }
        errore_VALORE("unsupported Swing method (native subset)");
    }
    static void approntare_evento(int target_e_mail, int evento_numero, boolean Italiano) {
        if (target_e_mail < 1 || heap_VALORE[target_e_mail] < 32) { errore_VALORE("Java event listener required"); return; }
        int File_INDICE = nome_metodo(heap_VALORE[target_e_mail] - 32, evento_numero == 0 ? (Italiano ? "Esegui" : "run") : (Italiano ? "ricevere_Action" : "actionPerformed"), evento_numero == 0 ? "()V" : (Italiano ? "(LItaliano/nativo/Action_informativa;)V" : "(Ljava/awt/event/ActionEvent;)V"));
        if (File_INDICE < 0) { errore_VALORE("event callback missing"); return; }
        Regolari_thread = 0; Conteggio_dei_thread = 1; frame_INDICE = 0; thread_Stato[0] = 1; frame_Pila[0] = 0; frame_blocco[0] = inizializzare_frame[0] = 0; richiesta_di_modifica = false;
        for (int Loop_INDICE = 0; Loop_INDICE < 128; Loop_INDICE++) { locale_VALORE[Loop_INDICE] = locale_TIPO[Loop_INDICE] = 0; }
        frame_metodo[0] = File_INDICE; frame_funzione[0] = metodo_START[File_INDICE]; locale_VALORE[0] = target_e_mail; locale_TIPO[0] = 2;
        if (evento_numero != 0) { locale_VALORE[1] = evento_numero; locale_TIPO[1] = 2; }
        gestioneEventoInCorso = true; Esegui_comando(); gestioneEventoInCorso = false;
    }
    static void schermata_Eventi() {
        while (!errore) {
            if (conteggioSuccessivo > 0) { int target_e_mail = pianificaPerDopo[0], Italiano = valoreCoreanoSuccessivo[0]; for (int Loop_INDICE = 1; Loop_INDICE < conteggioSuccessivo; Loop_INDICE++) { pianificaPerDopo[Loop_INDICE - 1] = pianificaPerDopo[Loop_INDICE]; valoreCoreanoSuccessivo[Loop_INDICE - 1] = valoreCoreanoSuccessivo[Loop_INDICE]; } pianificaPerDopo[--conteggioSuccessivo] = 0; valoreCoreanoSuccessivo[conteggioSuccessivo] = 0; approntare_evento(target_e_mail, 0, Italiano != 0); continue; }
            if (spazio_utente.schermata_connessione(6, 0, 0, 0, 0, 0) == 0) return;
            int evento_numero = spazio_utente.schermata_connessione(5, 0, 0, 0, 0, 0); if (evento_numero == 0) continue;
            if (evento_numero < 0) { errore_VALORE("GUI event I/O failed"); return; }
            int account_VALORE = evento_numero & 65535; if (account_VALORE < 1 || account_VALORE > 32) continue; int oggetto_fonti = schermata_fonti[account_VALORE - 1]; if (oggetto_fonti == 0) continue;
            if ((evento_numero & 65536) != 0) {
                if (heap_VALORE[oggetto_fonti + 10] != 0) heap_VALORE[oggetto_fonti + 9] = 0;
                if (heap_VALORE[oggetto_fonti + 10] == 3) for (int Loop_INDICE = 0; Loop_INDICE < 32; Loop_INDICE++) if (schermata_fonti[Loop_INDICE] != 0 && heap_VALORE[schermata_fonti[Loop_INDICE]] == 24) spazio_utente.schermata_connessione(4, Loop_INDICE + 1, 0, 0, 0, 0);
            } else if (heap_VALORE[oggetto_fonti + 4] != 0) {
                int README_fonti = allocare_Memoria(29, 2); if (errore) return; heap_VALORE[README_fonti + 2] = oggetto_fonti; heap_VALORE[README_fonti + 3] = heap_VALORE[oggetto_fonti + 12]; heap_fonti[README_fonti + 2] = 1; approntare_evento(heap_VALORE[oggetto_fonti + 4], README_fonti, heap_VALORE[oggetto_fonti + 12] != 0);
            }
        }
    }
    public static int avvia() {
        if (spazio_utente.conteggioDegliArgomenti() == 1 && StrumentiJava.testoDiUguaglianza(spazio_utente.argomenti(0), "-version")) {
            spazio_utente.Scrittura("jkoros JVM 0.4 (class/JAR subset; IPv4 TCP/UDP; not OpenJDK)\n"); return 0;
        }
        if (spazio_utente.conteggioDegliArgomenti() < 1) { spazio_utente.Scrittura("Usage: java CLASS [ARGS]\n"); return 2; }
        voce_Corso_definizione = carico_Corso_definizione(host_carattere(spazio_utente.argomenti(0))); if (errore || voce_Corso_definizione < 0) return 1;
        int punto_di_ingresso_VALORE = nome_metodo(voce_Corso_definizione, "avvia", "()V");
        boolean ingressoCoreano = punto_di_ingresso_VALORE >= 0 && (metodo_accesso[punto_di_ingresso_VALORE] & 9) == 9;
        if (!ingressoCoreano) punto_di_ingresso_VALORE = nome_metodo(voce_Corso_definizione, "main", "([Ljava/lang/String;)V");
        if (punto_di_ingresso_VALORE < 0 || (metodo_accesso[punto_di_ingresso_VALORE] & 9) != 9) errore_VALORE("public static void avvia() or main(String[] args) required");
        if (errore) return 1;
        int argomenti = allocare_Memoria(3, spazio_utente.conteggioDegliArgomenti() - 1); elemento_di_matrice[argomenti] = -1;
        for (int numero = 1; numero < spazio_utente.conteggioDegliArgomenti() && !errore; numero++) heap_VALORE[argomenti + 1 + numero] = host_carattere(spazio_utente.argomenti(numero));
        frame_INDICE = 0; frame_metodo[0] = punto_di_ingresso_VALORE; frame_funzione[0] = metodo_START[punto_di_ingresso_VALORE]; locale_VALORE[0] = ingressoCoreano ? 0 : argomenti; locale_TIPO[0] = ingressoCoreano ? 0 : 2;
        thread_Stato[0] = 1; thread_oggetto[0] = allocare_Memoria(13, 2);
        Esegui_comando(); if (!errore) schermata_Eventi(); return errore ? 1 : 0;
    }
}
