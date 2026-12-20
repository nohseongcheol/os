// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** UART UTF-8 riga_di_comando. offerta, Backspace, Ctrl-U, Ctrl-C와 RAM 편집기를 제공한다. */
public final class InterpreteComandi {
    static int[] riga_di_ingresso = new int[4096], token_VALORE = new int[4096], puntoIniziale = new int[32], durata_VALORE = new int[32];
    static int[] Modificati_Sommario = new int[16384], Modifica_nome = new int[63];
    static int token_CONTA_NUMERI, Modifica_nome_durata, risultato;
    static boolean Indietro_riga;
    static void byteDiOrigine(int VALORE) { scheda.scrivere_seriale(VALORE); }
    static int leggi_riga_di_ingresso() { return editor_di_righe.Lettura(); }
    static boolean dividiOperandi(int Dimensione) {
        int posizione = 0, estremoFinale = 0; token_CONTA_NUMERI = 0;
        while (posizione < Dimensione) {
            while (posizione < Dimensione && (riga_di_ingresso[posizione] == 32 || riga_di_ingresso[posizione] == 9)) posizione++;
            if (posizione == Dimensione) break;
            if (token_CONTA_NUMERI == 16) { IngressoUscitaTerminale.Scrittura("comando analizzare_VALORE: 인수가 너무 많습니다\n"); return false; }
            puntoIniziale[token_CONTA_NUMERI] = estremoFinale; int offerta_VALORE = 0;
            while (posizione < Dimensione) {
                int VALORE = riga_di_ingresso[posizione++];
                if (offerta_VALORE == 0 && (VALORE == 32 || VALORE == 9)) break;
                if (VALORE == offerta_VALORE) { offerta_VALORE = 0; continue; }
                if (offerta_VALORE == 0 && (VALORE == 39 || VALORE == 34)) { offerta_VALORE = VALORE; continue; }
                token_VALORE[estremoFinale++] = VALORE;
            }
            if (offerta_VALORE != 0) { IngressoUscitaTerminale.Scrittura("comando analizzare_VALORE: 따옴표가 닫히지 않았습니다\n"); return false; }
            durata_VALORE[token_CONTA_NUMERI] = estremoFinale - puntoIniziale[token_CONTA_NUMERI]; token_CONTA_NUMERI++;
        }
        return true;
    }
    static boolean testoDiUguaglianza(int INDICE, String Word_SMS) {
        if (INDICE >= token_CONTA_NUMERI) return false;
        int funzione_INDICE=0;
        for (int indiceOrdinale=0; indiceOrdinale<Word_SMS.length(); indiceOrdinale++) {
            int punto_di_codice=Word_SMS.charAt(indiceOrdinale);
            if (punto_di_codice>=0xd800 && punto_di_codice<=0xdbff && indiceOrdinale+1<Word_SMS.length()) punto_di_codice=0x10000+((punto_di_codice-0xd800)<<10)+Word_SMS.charAt(++indiceOrdinale)-0xdc00;
            int byte_CONTA_NUMERI=punto_di_codice<128?1:punto_di_codice<2048?2:punto_di_codice<65536?3:4;
            for (int SEQUENZA_VALORE=byte_CONTA_NUMERI-1; SEQUENZA_VALORE>=0; SEQUENZA_VALORE--) {
                int VALORE=byte_CONTA_NUMERI==1?punto_di_codice:SEQUENZA_VALORE==byte_CONTA_NUMERI-1?(byte_CONTA_NUMERI==2?0xc0:byte_CONTA_NUMERI==3?0xe0:0xf0)|(punto_di_codice>>(6*SEQUENZA_VALORE)):0x80|((punto_di_codice>>(6*SEQUENZA_VALORE))&63);
                if (funzione_INDICE>=durata_VALORE[INDICE] || token_VALORE[puntoIniziale[INDICE]+funzione_INDICE++]!=VALORE) return false;
            }
        }
        return funzione_INDICE==durata_VALORE[INDICE];
    }
    static int percorso(int INDICE) {
        if (INDICE >= token_CONTA_NUMERI) return -22;
        int risultato = FileMemoria.percorso_START(durata_VALORE[INDICE]); if (risultato < 0) return risultato;
        for (int Loop_INDICE = 0; Loop_INDICE < durata_VALORE[INDICE]; Loop_INDICE++) {
            risultato = FileMemoria.percorso_byte(Loop_INDICE, token_VALORE[puntoIniziale[INDICE] + Loop_INDICE]); if (risultato < 0) return risultato;
        }
        return 0;
    }
    static void errore(int INDICE) { risultato = 1; IngressoUscitaTerminale.Scrittura("errore "); IngressoUscitaTerminale.numero(INDICE); IngressoUscitaTerminale.Caratteri(10); }
    static void Vista_VALORE() {
        if (token_CONTA_NUMERI != 2) { IngressoUscitaTerminale.Scrittura("사용법: cat file\n"); return; }
        int risultato = percorso(1); if (risultato < 0) { errore(risultato); return; }
        int file = FileMemoria.Apri(0); if (file < 0) { errore(file); return; }
        while (true) { int VALORE = FileMemoria.Lettura(file); if (VALORE == 256) break; if (VALORE < 0) { errore(VALORE); break; } byteDiOrigine(VALORE); }
        FileMemoria.Chiudi(file); IngressoUscitaTerminale.Caratteri(10);
    }
    static void Modifica_VALORE() {
        if (token_CONTA_NUMERI != 2) { IngressoUscitaTerminale.Scrittura("사용법: edit file\n"); return; }
        int risultato = percorso(1); if (risultato < 0) { errore(risultato); return; }
        Modifica_nome_durata = durata_VALORE[1];
        for (int Loop_INDICE = 0; Loop_INDICE < Modifica_nome_durata; Loop_INDICE++) Modifica_nome[Loop_INDICE] = token_VALORE[puntoIniziale[1] + Loop_INDICE];
        IngressoUscitaTerminale.Scrittura("EDIT: file 내용을 바꿉니다. .은 보존, Ctrl-C는 취소합니다(massimo 16384바이트)\n");
        int Dimensione = 0;
        while (true) {
            IngressoUscitaTerminale.Scrittura("edit> "); int input_VALORE = leggi_riga_di_ingresso();
            if (input_VALORE < 0) { IngressoUscitaTerminale.Scrittura("EDIT CANCELLED\n"); return; }
            if (input_VALORE == 1 && riga_di_ingresso[0] == '.') break;
            if (input_VALORE + 1 > Modificati_Sommario.length - Dimensione) { IngressoUscitaTerminale.Scrittura("EDIT CANCELLED: file too large\n"); return; }
            for (int Loop_INDICE = 0; Loop_INDICE < input_VALORE; Loop_INDICE++) Modificati_Sommario[Dimensione++] = riga_di_ingresso[Loop_INDICE];
            Modificati_Sommario[Dimensione++] = 10;
        }
        FileMemoria.percorso_START(Modifica_nome_durata);
        for (int Loop_INDICE = 0; Loop_INDICE < Modifica_nome_durata; Loop_INDICE++) FileMemoria.percorso_byte(Loop_INDICE, Modifica_nome[Loop_INDICE]);
        int file = FileMemoria.Apri(577); if (file < 0) { errore(file); return; }
        for (int Loop_INDICE = 0; Loop_INDICE < Dimensione; Loop_INDICE++) FileMemoria.Scrittura(file, Modificati_Sommario[Loop_INDICE]);
        FileMemoria.Chiudi(file); IngressoUscitaTerminale.Scrittura("SAVED "); IngressoUscitaTerminale.numero(Dimensione); IngressoUscitaTerminale.Scrittura("byte_VALORE(주기억 file)\n");
    }
    static int valore_esadecimale(int VALORE) {
        if (VALORE >= '0' && VALORE <= '9') return VALORE - '0';
        if (VALORE >= 'a' && VALORE <= 'f') return VALORE - 'a' + 10;
        if (VALORE >= 'A' && VALORE <= 'F') return VALORE - 'A' + 10;
        return -1;
    }
    static void ingressoUscitaBinario(boolean inserisciValore) {
        if (token_CONTA_NUMERI != 2) { IngressoUscitaTerminale.Scrittura("사용법: load file | hex file\n"); return; }
        int risultato = percorso(1); if (risultato < 0) { errore(risultato); return; }
        if (!inserisciValore) {
            int file = FileMemoria.Apri(0); if (file < 0) { errore(file); return; }
            IngressoUscitaTerminale.Scrittura("HEX BEGIN "); IngressoUscitaTerminale.numero(FileMemoria.Dimensione(file)); IngressoUscitaTerminale.Caratteri(10);
            int voce_CONTA_NUMERI = 0;
            while (true) {
                int VALORE = FileMemoria.Lettura(file); if (VALORE < 0 || VALORE == 256) break;
                IngressoUscitaTerminale.Caratteri("0123456789abcdef".charAt(VALORE >> 4)); IngressoUscitaTerminale.Caratteri("0123456789abcdef".charAt(VALORE & 15));
                if (++voce_CONTA_NUMERI % 32 == 0) IngressoUscitaTerminale.Caratteri(10);
            }
            if (voce_CONTA_NUMERI % 32 != 0) IngressoUscitaTerminale.Caratteri(10);
            FileMemoria.Chiudi(file); IngressoUscitaTerminale.Scrittura("HEX END\n"); return;
        }
        Modifica_nome_durata = durata_VALORE[1];
        for (int Loop_INDICE = 0; Loop_INDICE < Modifica_nome_durata; Loop_INDICE++) Modifica_nome[Loop_INDICE] = token_VALORE[puntoIniziale[1] + Loop_INDICE];
        IngressoUscitaTerminale.Scrittura("LOAD: 두 자리씩 십육진수를 입력하세요. .은 보존, Ctrl-C는 취소합니다\n");
        int Dimensione = 0;
        while (true) {
            IngressoUscitaTerminale.Scrittura("hex> "); int input_VALORE = leggi_riga_di_ingresso();
            if (input_VALORE < 0) { IngressoUscitaTerminale.Scrittura("LOAD CANCELLED\n"); return; }
            if (input_VALORE == 1 && riga_di_ingresso[0] == '.') break;
            int frontale_VALORE = -1;
            for (int Loop_INDICE = 0; Loop_INDICE < input_VALORE; Loop_INDICE++) {
                if (riga_di_ingresso[Loop_INDICE] == 32 || riga_di_ingresso[Loop_INDICE] == 9) continue;
                int VALORE = valore_esadecimale(riga_di_ingresso[Loop_INDICE]);
                if (VALORE < 0 || Dimensione >= Modificati_Sommario.length) { IngressoUscitaTerminale.Scrittura("LOAD CANCELLED: 십육진수가 잘못되었거나 파일이 너무 큽니다\n"); return; }
                if (frontale_VALORE < 0) frontale_VALORE = VALORE; else { Modificati_Sommario[Dimensione++] = frontale_VALORE * 16 + VALORE; frontale_VALORE = -1; }
            }
            if (frontale_VALORE >= 0) { IngressoUscitaTerminale.Scrittura("LOAD CANCELLED: 한 바이트를 이루는 두 자리가 필요합니다\n"); return; }
        }
        FileMemoria.percorso_START(Modifica_nome_durata);
        for (int Loop_INDICE = 0; Loop_INDICE < Modifica_nome_durata; Loop_INDICE++) FileMemoria.percorso_byte(Loop_INDICE, Modifica_nome[Loop_INDICE]);
        int file = FileMemoria.Apri(577); if (file < 0) { errore(file); return; }
        for (int Loop_INDICE = 0; Loop_INDICE < Dimensione; Loop_INDICE++) FileMemoria.Scrittura(file, Modificati_Sommario[Loop_INDICE]);
        FileMemoria.Chiudi(file); IngressoUscitaTerminale.Scrittura("LOADED "); IngressoUscitaTerminale.numero(Dimensione); IngressoUscitaTerminale.Scrittura("byte_VALORE(주기억 file)\n");
    }
    static int strumenti(int INDICE) {
        return strumento_voce(INDICE, 1);
    }
    static int strumento_voce(int INDICE, int avvia) {
        if (token_CONTA_NUMERI - avvia > 8) return -22;
        scheda.preparaArgomenti(token_CONTA_NUMERI - avvia);
        for (int primiDati = avvia; primiDati < token_CONTA_NUMERI; primiDati++) {
            if (durata_VALORE[primiDati] > 255) return -36;
            for (int Loop_INDICE = 0; Loop_INDICE < durata_VALORE[primiDati]; Loop_INDICE++) scheda.argomento_byte(primiDati - avvia, Loop_INDICE, token_VALORE[puntoIniziale[primiDati] + Loop_INDICE]);
        }
        return INDICE == -2 ? scheda.eseguiFileLinux() : INDICE < 0 ? scheda.Esegui_USER_File() : scheda.eseguire_USER_app(INDICE);
    }
    static int PYTHON_aggregare() {
        if (token_CONTA_NUMERI > 8) return -22;
        scheda.preparaArgomenti(token_CONTA_NUMERI);
        String percorso = "/lib/aggregare.py";
        // Java 문자열을 셸의 UTF-8 argomenti 버퍼에 기록한다.
        int funzione_INDICE = 0;
        for (int indiceOrdinale = 0; indiceOrdinale < percorso.length(); indiceOrdinale++) {
            int carattere_VALORE = percorso.charAt(indiceOrdinale);
            if (carattere_VALORE < 128) scheda.argomento_byte(0, funzione_INDICE++, carattere_VALORE);
            else { scheda.argomento_byte(0, funzione_INDICE++, 0xe0 | (carattere_VALORE >> 12)); scheda.argomento_byte(0, funzione_INDICE++, 0x80 | ((carattere_VALORE >> 6) & 63)); scheda.argomento_byte(0, funzione_INDICE++, 0x80 | (carattere_VALORE & 63)); }
        }
        for (int indiceOrdinale = 1; indiceOrdinale < token_CONTA_NUMERI; indiceOrdinale++) {
            if (durata_VALORE[indiceOrdinale] > 255) return -36;
            for (int carattere_VALORE = 0; carattere_VALORE < durata_VALORE[indiceOrdinale]; carattere_VALORE++) scheda.argomento_byte(indiceOrdinale, carattere_VALORE, token_VALORE[puntoIniziale[indiceOrdinale] + carattere_VALORE]);
        }
        return scheda.eseguire_USER_app(12);
    }
    static int esecuzione_formato() {
        int valoreElaborato = percorso(0); if (valoreElaborato < 0) return valoreElaborato;
        int file = FileMemoria.Apri(0); if (file < 0) return file;
        int primiDati = FileMemoria.Lettura(file), byte_dati = FileMemoria.Lettura(file), punto_di_codice = FileMemoria.Lettura(file), finale_VALORE = FileMemoria.Lettura(file);
        FileMemoria.Chiudi(file);
        if (primiDati == 127 && byte_dati == 'E' && punto_di_codice == 'L' && finale_VALORE == 'F') return 1;
        if (primiDati == 'P' && byte_dati == 'K' && punto_di_codice == 3 && finale_VALORE == 4) return 2;
        return 0;
    }
    static int eseguiEsempio(int INDICE, String argomenti) {
        scheda.preparaArgomenti(1);
        for (int Loop_INDICE = 0; Loop_INDICE < argomenti.length(); Loop_INDICE++) scheda.argomento_byte(0, Loop_INDICE, argomenti.charAt(Loop_INDICE));
        return scheda.eseguire_USER_app(INDICE);
    }
    static void SMS_byte(int file, int VALORE) { FileMemoria.Scrittura(file, VALORE); }
    static void statico_File(String Nome, String Contenuto_VALORE) {
        // aggregare 파일명은 ASCII. file 내용은 UTF-8로 저장한다.
        FileMemoria.percorso_START(Nome.length());
        for (int Loop_INDICE = 0; Loop_INDICE < Nome.length(); Loop_INDICE++) FileMemoria.percorso_byte(Loop_INDICE, Nome.charAt(Loop_INDICE));
        int file = FileMemoria.Apri(193); if (file < 0) return;
        for (int Loop_INDICE = 0; Loop_INDICE < Contenuto_VALORE.length(); Loop_INDICE++) {
            int punto_di_codice = Contenuto_VALORE.charAt(Loop_INDICE);
            if (punto_di_codice >= 0xd800 && punto_di_codice <= 0xdbff && Loop_INDICE + 1 < Contenuto_VALORE.length()) punto_di_codice = 0x10000 + ((punto_di_codice - 0xd800) << 10) + Contenuto_VALORE.charAt(++Loop_INDICE) - 0xdc00;
            if (punto_di_codice < 128) SMS_byte(file, punto_di_codice);
            else {
                int numero = punto_di_codice < 2048 ? 2 : punto_di_codice < 65536 ? 3 : 4;
                SMS_byte(file, (numero == 2 ? 0xc0 : numero == 3 ? 0xe0 : 0xf0) | (punto_di_codice >> (6 * (numero - 1))));
                for (int voce_CONTA_NUMERI = numero - 1; voce_CONTA_NUMERI > 0; voce_CONTA_NUMERI--) SMS_byte(file, 0x80 | ((punto_di_codice >> (6 * (voce_CONTA_NUMERI - 1))) & 63));
            }
        }
        FileMemoria.Chiudi(file);
    }
    static void guidaAllHangul() {
        IngressoUscitaTerminale.Scrittura("F9 o Shift+Space attiva la scrittura in italiano.\n");
        IngressoUscitaTerminale.Scrittura("  [IT] keyboard; [EN] ASCII\n");
        IngressoUscitaTerminale.Scrittura("  # → £\n");
        IngressoUscitaTerminale.Scrittura("  F9: EN ↔ Italiano | Ctrl+Shift+V: UTF-8\n");
        IngressoUscitaTerminale.Scrittura("  Ctrl+Shift+U: Unicode hex → Enter | Right Alt: AltGr\n");
        IngressoUscitaTerminale.Scrittura("  help input | vi: i ... Esc :wq | Ctrl+Shift+T: + terminal\n");
    }
    static int percorsoDellEsempio(String Nome) {
        int byte_CONTA_NUMERI = 0;
        for (int Loop_INDICE = 0; Loop_INDICE < Nome.length(); Loop_INDICE++) { int punto_di_codice = Nome.charAt(Loop_INDICE); if (punto_di_codice >= 0xd800 && punto_di_codice <= 0xdfff) return -22; byte_CONTA_NUMERI += punto_di_codice < 128 ? 1 : punto_di_codice < 2048 ? 2 : 3; }
        int valoreElaborato = FileMemoria.percorso_START(byte_CONTA_NUMERI); if (valoreElaborato < 0) return valoreElaborato;
        int funzione_INDICE = 0;
        for (int Loop_INDICE = 0; Loop_INDICE < Nome.length(); Loop_INDICE++) {
            int punto_di_codice = Nome.charAt(Loop_INDICE);
            if (punto_di_codice < 128) FileMemoria.percorso_byte(funzione_INDICE++, punto_di_codice);
            else if (punto_di_codice < 2048) { FileMemoria.percorso_byte(funzione_INDICE++, 0xc0 | (punto_di_codice >> 6)); FileMemoria.percorso_byte(funzione_INDICE++, 0x80 | (punto_di_codice & 63)); }
            else { FileMemoria.percorso_byte(funzione_INDICE++, 0xe0 | (punto_di_codice >> 12)); FileMemoria.percorso_byte(funzione_INDICE++, 0x80 | ((punto_di_codice >> 6) & 63)); FileMemoria.percorso_byte(funzione_INDICE++, 0x80 | (punto_di_codice & 63)); }
        }
        return 0;
    }
    static int directoryDegliEsempi(String Nome) {
        int valoreElaborato = percorsoDellEsempio(Nome); if (valoreElaborato < 0) return valoreElaborato;
        valoreElaborato = FileMemoria.Crea_elenco(); return valoreElaborato == -17 ? 0 : valoreElaborato;
    }
    static int fileDiEsempio(String Nome, String dati) {
        int valoreElaborato = percorsoDellEsempio(Nome); if (valoreElaborato < 0) return valoreElaborato;
        int file = FileMemoria.Apri(193); if (file == -17) return 0; if (file < 0) return file;
        for (int Loop_INDICE = 0; Loop_INDICE < dati.length(); Loop_INDICE += 2) {
            valoreElaborato = FileMemoria.Scrittura(file, valore_esadecimale(dati.charAt(Loop_INDICE)) * 16 + valore_esadecimale(dati.charAt(Loop_INDICE + 1)));
            if (valoreElaborato < 0) { FileMemoria.Chiudi(file); return valoreElaborato; }
        }
        return FileMemoria.Chiudi(file);
    }
    static void mostra_aiuto() {
        Sistema_strumento.mostra_aiuto();
        IngressoUscitaTerminale.Scrittura("sshd / SSH start|stop|status: SSH :22 (user, 장치별 password_VALORE)\n");
        IngressoUscitaTerminale.Scrittura("vncd / remoto_display start|stop|status: VNC :5900 (장치별 password_VALORE)\n");
        IngressoUscitaTerminale.Scrittura("SSH는 기존 콘솔 공유. RDP 서버는 아직 지원하지 않습니다.\n");
        IngressoUscitaTerminale.Scrittura("help info pwd cd ls mkdir rmdir touch cp mv rm cat edit vi echo clear\n");
        IngressoUscitaTerminale.Scrittura("wc grep head tail tee env export unset history sh source true false exit\n");
        IngressoUscitaTerminale.Scrittura("Syntax: quotes, backslash, $NAME ${NAME} $? ; && || | < > >>\n");
        IngressoUscitaTerminale.Scrittura("terminal / F12: GUI terminal; arrows/history/Tab; pipes <= 16384 bytes\n");
        IngressoUscitaTerminale.Scrittura("valoreDellAngolo + sinistro 버튼 trascinare_VALORE: terminale Dimensione cambiare_VALORE; terminal size: colonna_VALORE/riga_VALORE\n");
        IngressoUscitaTerminale.Scrittura("Ctrl+Shift+T: new terminal (max 4); F6: switch; drag title / X: close\n");
        IngressoUscitaTerminale.Scrittura("vi FILE: i to insert; Esc then :wq to save and quit\n");
        IngressoUscitaTerminale.Scrittura("load FILE | hex FILE | run FILE [ARGS] | ./FILE [ARGS] (ELF header, no suffix needed)\n");
        IngressoUscitaTerminale.Scrittura("run --linux FILE [ARGS]: limited static ARM64 Linux syscall ABI\n");
        IngressoUscitaTerminale.Scrittura("javac FILE.java | java CLASS [ARGS] (jkoros Java subset, not OpenJDK)\n");
        IngressoUscitaTerminale.Scrittura("java -jar FILE.jar | ./FILE.jar [ARGS] (JVM subset)\n");
        IngressoUscitaTerminale.Scrittura("jaot FILE.class|FILE.jar -o FILE.elf (static Java subset to native ARM64)\n");
        IngressoUscitaTerminale.Scrittura("cc FILE.c -o FILE.elf | ftpd start|stop|status (TCP/SLIP)\n");
        IngressoUscitaTerminale.Scrittura("python FILE.py | python -c 'CODE' (MicroPython)\n");
        IngressoUscitaTerminale.Scrittura("pip install NAME[==VERSION] | pip list | pip uninstall NAME\n");
        IngressoUscitaTerminale.Scrittura("pip: MicroPython fonte_albero installare_VALORE; host --network --pip valoreNecessario; /lib는 RAM\n");
        IngressoUscitaTerminale.Scrittura("gui | run cpp | net test | tasks | selftest | samples\n");
        IngressoUscitaTerminale.Scrittura("C: guest TinyCC; C++: host SDK. RAM files disappear on reboot.\n");
        IngressoUscitaTerminale.Scrittura("/example/java /example/c /example/python: examples ready at boot\n");
        IngressoUscitaTerminale.Scrittura("example java|c|python: restore missing examples (keeps existing files)\n");
        guidaAllHangul();
    }
    static void terminale(boolean commutazioneAvvenuta) {
        if (commutazioneAvvenuta && scheda.terminale(2) != 0) { scheda.terminale(0); IngressoUscitaTerminale.Scrittura("TERMINAL CLOSED\n"); }
        else if (scheda.terminale(1) < 0) errore(-19);
        else IngressoUscitaTerminale.Scrittura("TERMINAL READY — Italiano terminal\nhelp: commands; F12: close; PgUp/PgDn: scroll\n");
    }
    static void comando() {
        if (token_CONTA_NUMERI == 0) return;
        if (Sistema_strumento.Esegui_comando()) return;
        if (testoDiUguaglianza(0,"sshd") || testoDiUguaglianza(0,"SSH") || testoDiUguaglianza(0,"vncd") || testoDiUguaglianza(0,"remoto_display")) {
            int Kind_VALORE=testoDiUguaglianza(0,"vncd")||testoDiUguaglianza(0,"remoto_display")?1:0;
            int Azione=testoDiUguaglianza(1,"start")||testoDiUguaglianza(1,"avvia")?1:testoDiUguaglianza(1,"stop")||testoDiUguaglianza(1,"Ferma")?0:2;
            int Stato_VALORE=scheda.shadowing(Kind_VALORE,Azione);
            if(Stato_VALORE<0)errore(Stato_VALORE);else IngressoUscitaTerminale.Scrittura(scheda.shadowing(Kind_VALORE,2)>0?"RUNNING\n":"STOPPED\n");return;
        }
        if (testoDiUguaglianza(0, "help") || testoDiUguaglianza(0, "h")) { if (testoDiUguaglianza(1, "ko") || testoDiUguaglianza(1, "input")) guidaAllHangul(); else mostra_aiuto(); }
        else if (testoDiUguaglianza(0, "info") || testoDiUguaglianza(0, "i")) Nucleo.msinfo32_exe();
        else if (testoDiUguaglianza(0, "pwd")) { FileMemoria.Regolari_scrivere(); IngressoUscitaTerminale.Caratteri(10); }
        else if (testoDiUguaglianza(0, "cd")) {
            int valoreElaborato;
            if (token_CONTA_NUMERI == 1) { FileMemoria.percorso_START(1); valoreElaborato = FileMemoria.percorso_byte(0, '/'); } else valoreElaborato = token_CONTA_NUMERI == 2 ? percorso(1) : -22;
            if (valoreElaborato >= 0) valoreElaborato = FileMemoria.cambiare_elenco(); if (valoreElaborato < 0) errore(valoreElaborato);
        }
        else if (testoDiUguaglianza(0, "ls") || testoDiUguaglianza(0, "f")) {
            int argomento_INDICE = testoDiUguaglianza(1, "-l") ? 2 : 1, valoreElaborato;
            if (token_CONTA_NUMERI == argomento_INDICE) { FileMemoria.percorso_START(1); valoreElaborato = FileMemoria.percorso_byte(0, '.'); } else valoreElaborato = token_CONTA_NUMERI == argomento_INDICE + 1 ? percorso(argomento_INDICE) : -22;
            if (valoreElaborato >= 0) valoreElaborato = FileMemoria.vociDelPercorso(); if (valoreElaborato < 0) errore(valoreElaborato);
        }
        else if (testoDiUguaglianza(0, "mkdir") || testoDiUguaglianza(0, "rmdir") || testoDiUguaglianza(0, "touch")) Shell_Strumenti.File_caso(testoDiUguaglianza(0, "mkdir") ? "mkdir" : testoDiUguaglianza(0, "rmdir") ? "rmdir" : "touch");
        else if (testoDiUguaglianza(0, "cp") || testoDiUguaglianza(0, "mv")) Shell_Strumenti.copiare_VALORE(testoDiUguaglianza(0, "mv"));
        else if (testoDiUguaglianza(0, "cat")) Shell_Strumenti.Vista_VALORE();
        else if (testoDiUguaglianza(0, "wc")) Shell_Strumenti.valoreDelConteggio();
        else if (testoDiUguaglianza(0, "grep")) Shell_Strumenti.TROVA_voce();
        else if (testoDiUguaglianza(0, "head") || testoDiUguaglianza(0, "tail")) Shell_Strumenti.intestazione_VALORE(testoDiUguaglianza(0, "tail"));
        else if (testoDiUguaglianza(0, "tee")) Shell_Strumenti.scrivere_Insieme();
        else if (testoDiUguaglianza(0, "env")) Shell_sintassi.mostrare_ambiente();
        else if (testoDiUguaglianza(0, "export") || testoDiUguaglianza(0, "unset")) {
            if (token_CONTA_NUMERI == 1) Shell_sintassi.mostrare_ambiente();
            for (int Loop_INDICE = 1; Loop_INDICE < token_CONTA_NUMERI; Loop_INDICE++) { int valoreElaborato = Shell_sintassi.ambiente_Impostazioni(Loop_INDICE, testoDiUguaglianza(0, "unset")); if (valoreElaborato != 0) { risultato = valoreElaborato; IngressoUscitaTerminale.Scrittura("comando analizzare_VALORE: variabile_VALORE 이름이 잘못되었거나 예약된 이름이거나 ambiente 공간이 가득 찼습니다\n"); } }
        }
        else if (testoDiUguaglianza(0, "sh") || testoDiUguaglianza(0, "source")) Shell_sintassi.Esegui_File();
        else if (testoDiUguaglianza(0, "true")) risultato = 0;
        else if (testoDiUguaglianza(0, "false")) risultato = 1;
        else if (testoDiUguaglianza(0, "history")) editor_di_righe.mostrare_LOG();
        else if (testoDiUguaglianza(0, "exit")) {
            if (Shell_sintassi.valoreDellaProfondità > 0) { risultato = token_CONTA_NUMERI == 1 ? Shell_sintassi.Stato_VALORE : Shell_Strumenti.cifra_VALORE(1); if (risultato < 0 || risultato > 255) risultato = 2; Shell_sintassi.script_chiudere = true; }
            else if (scheda.terminale(2) != 0) terminale(true);
            else IngressoUscitaTerminale.Scrittura("Use Ctrl+A then X to stop QEMU.\n");
        }
        else if (testoDiUguaglianza(0, "edit")) Modifica_VALORE();
        else if (testoDiUguaglianza(0, "load") || testoDiUguaglianza(0, "hex")) ingressoUscitaBinario(testoDiUguaglianza(0, "load"));
        else if (testoDiUguaglianza(0, "rm")) {
            if (token_CONTA_NUMERI < 2) { risultato = 2; IngressoUscitaTerminale.Scrittura("사용법: rm file...\n"); }
            for (int Loop_INDICE = 1; Loop_INDICE < token_CONTA_NUMERI; Loop_INDICE++) { int valoreElaborato = percorso(Loop_INDICE); if (valoreElaborato == 0) valoreElaborato = FileMemoria.cancellare_voce(); if (valoreElaborato < 0) errore(valoreElaborato); }
        }
        else if (testoDiUguaglianza(0, "echo")) {
            int START_funzione = testoDiUguaglianza(1, "-n") ? 2 : 1;
            for (int primiDati = START_funzione; primiDati < token_CONTA_NUMERI; primiDati++) { if (primiDati > START_funzione) IngressoUscitaTerminale.Caratteri(32); for (int Loop_INDICE = 0; Loop_INDICE < durata_VALORE[primiDati]; Loop_INDICE++) scheda.scrivere_seriale(token_VALORE[puntoIniziale[primiDati] + Loop_INDICE]); }
            if (START_funzione == 1) IngressoUscitaTerminale.Caratteri(10);
        }
        else if (testoDiUguaglianza(0, "clear")) IngressoUscitaTerminale.Scrittura("\u001b[2J\u001b[H");
        else if (testoDiUguaglianza(0, "javac") || testoDiUguaglianza(0, "java") || testoDiUguaglianza(0, "python") || testoDiUguaglianza(0, "pip")) {
            int valoreElaborato = testoDiUguaglianza(0, "pip") ? PYTHON_aggregare() : strumenti(testoDiUguaglianza(0, "javac") ? 10 : testoDiUguaglianza(0, "java") ? 11 : 12); risultato = valoreElaborato == -1005 ? -1005 : valoreElaborato < 0 ? 126 : valoreElaborato;
            if (valoreElaborato != -1005 && !Shell_sintassi.connessioneInCorso) { IngressoUscitaTerminale.Scrittura("exit "); IngressoUscitaTerminale.numero(valoreElaborato); IngressoUscitaTerminale.Caratteri(10); }
        }
        else if (testoDiUguaglianza(0, "vi")) { int valoreElaborato = strumenti(13); risultato = valoreElaborato == -1005 ? -1005 : valoreElaborato < 0 ? 126 : valoreElaborato; }
        else if (testoDiUguaglianza(0, "cc") || testoDiUguaglianza(0, "tcc")) { int valoreElaborato = strumenti(15); risultato = valoreElaborato < 0 ? 126 : valoreElaborato; if (!Shell_sintassi.connessioneInCorso) { IngressoUscitaTerminale.Scrittura("exit "); IngressoUscitaTerminale.numero(valoreElaborato); IngressoUscitaTerminale.Caratteri(10); } }
        else if (testoDiUguaglianza(0, "jaot")) { int valoreElaborato = strumenti(16); risultato = valoreElaborato < 0 ? 126 : valoreElaborato; if (!Shell_sintassi.connessioneInCorso) { IngressoUscitaTerminale.Scrittura("exit "); IngressoUscitaTerminale.numero(valoreElaborato); IngressoUscitaTerminale.Caratteri(10); } }
        else if (testoDiUguaglianza(0, "terminal")) {
            if (testoDiUguaglianza(1, "size")) { int Dimensione = scheda.terminale(13); IngressoUscitaTerminale.Scrittura("TERMINAL SIZE "); IngressoUscitaTerminale.numero(Dimensione & 65535); IngressoUscitaTerminale.Caratteri('x'); IngressoUscitaTerminale.numero(Dimensione >>> 16); IngressoUscitaTerminale.Caratteri(10); }
            else terminale(false);
        }
        else if (testoDiUguaglianza(0, "gui") || testoDiUguaglianza(0, "v")) { scheda.terminale(9); PC.Esegui_comando(); }
        else if (testoDiUguaglianza(0, "c")) Nucleo.test_C();
        else if (testoDiUguaglianza(0, "tasks") || testoDiUguaglianza(0, "t")) Nucleo.test_Tasks();
        else if (testoDiUguaglianza(0, "g")) Nucleo.schermata();
        else if (testoDiUguaglianza(0, "selftest") || testoDiUguaglianza(0, "u")) Nucleo.verificaProgrammiUtente();
        else if (testoDiUguaglianza(0, "e") || (testoDiUguaglianza(0, "run") && testoDiUguaglianza(1, "cpp"))) {
            int valoreElaborato = scheda.eseguire_USER_app(0); if (valoreElaborato == 0) IngressoUscitaTerminale.Scrittura("ELF DEMO PASS\n"); else errore(valoreElaborato);
        }
        else if (testoDiUguaglianza(0, "run")) { int valoreElaborato = testoDiUguaglianza(1, "--linux") ? strumento_voce(-2, 2) : strumenti(-1); risultato = valoreElaborato == -1005 ? -1005 : valoreElaborato < 0 ? 126 : valoreElaborato; if (valoreElaborato != -1005 && !Shell_sintassi.connessioneInCorso) { IngressoUscitaTerminale.Scrittura("exit "); IngressoUscitaTerminale.numero(valoreElaborato); IngressoUscitaTerminale.Caratteri(10); } }
        else if (testoDiUguaglianza(0, "n") || (testoDiUguaglianza(0, "net") && testoDiUguaglianza(1, "test"))) Nucleo.test_Rete();
        else if (testoDiUguaglianza(0, "ftpd")) {
            if (testoDiUguaglianza(1, "start")) { int valoreElaborato = scheda.trasferimento_di_file_servizio(1); if (valoreElaborato < 0) errore(valoreElaborato); else { IngressoUscitaTerminale.Scrittura("FTP listening "); Sistema_strumento.scrivere_e_mail(scheda.rete_stato(0,0)); IngressoUscitaTerminale.Scrittura(":21 (SLIP / anonymous / RAM)\n"); } }
            else if (testoDiUguaglianza(1, "stop")) { scheda.trasferimento_di_file_servizio(0); IngressoUscitaTerminale.Scrittura("FTP stopped\n"); }
            else IngressoUscitaTerminale.Scrittura(scheda.trasferimento_di_file_servizio(2) != 0 ? "FTP running\n" : "FTP stopped; ftpd start | stop | status\n");
        }
        else if (testoDiUguaglianza(0, "samples")) { aggregare.Prepara(); IngressoUscitaTerminale.Scrittura("SAMPLES READY (existing files kept)\n"); }
        else if (testoDiUguaglianza(0, "example")) {
            int Lingua = testoDiUguaglianza(1, "java") ? 0 : testoDiUguaglianza(1, "c") ? 1 : testoDiUguaglianza(1, "python") ? 2 : -1;
            if (token_CONTA_NUMERI != 2 || Lingua < 0) IngressoUscitaTerminale.Scrittura("example java|c|python: uscitaTesto, file, rete_informatica, 그래픽, Java Swing Finestra Esempi\n");
            else { int valoreElaborato = PacchettoDiEsempi.installare_VALORE(Lingua); if (valoreElaborato < 0) { errore(valoreElaborato); if (valoreElaborato == -28) IngressoUscitaTerminale.Scrittura("RAM full: remove unused files, then retry example\n"); } else IngressoUscitaTerminale.Scrittura("EXAMPLES READY /example (existing files kept)\n"); }
        }
        else {
            int formato_VALORE = esecuzione_formato();
            if (formato_VALORE == 1 || formato_VALORE == 2) {
                int valoreElaborato = strumento_voce(formato_VALORE == 1 ? -1 : 14, 0); risultato = valoreElaborato == -1005 ? -1005 : valoreElaborato < 0 ? 126 : valoreElaborato;
                if (valoreElaborato != -1005 && !Shell_sintassi.connessioneInCorso) { IngressoUscitaTerminale.Scrittura("exit "); IngressoUscitaTerminale.numero(valoreElaborato); IngressoUscitaTerminale.Caratteri(10); }
            } else if (formato_VALORE == 0) { risultato = 126; IngressoUscitaTerminale.Scrittura("실행할 numero 없습니다: ELF 또는 JAR 머리부가 필요합니다\n"); }
            else { risultato = 127; IngressoUscitaTerminale.Scrittura("Unknown command. help: commands\n"); }
        }
    }
    public static void Esegui_comando() {
        aggregare.Prepara();
        for (int Lingua = 0; Lingua < 3; Lingua++) { int valoreElaborato = PacchettoDiEsempi.installare_VALORE(Lingua); if (valoreElaborato < 0) errore(valoreElaborato); }
        mostra_aiuto();
        while (true) {
            finestra_sessione.Processi_VALORE_voce(); if (finestra_sessione.CV_esecuzione()) continue;
            if (!finestra_sessione.leggiContinuazione) IngressoUscitaTerminale.Scrittura("jkoros-native> "); editor_di_righe.riga_di_comando = true; scheda.remoto_aspetta(1); int Dimensione = leggi_riga_di_ingresso(); scheda.remoto_aspetta(0); editor_di_righe.riga_di_comando = false;
            if (Dimensione == -3) continue;
            if (Dimensione == -2) IngressoUscitaTerminale.Scrittura("comando analizzare_VALORE: 명령줄이 너무 깁니다\n");
            if (Dimensione >= 0) { Shell_sintassi.script_chiudere = false; Shell_sintassi.Esegui_comando(riga_di_ingresso, 0, Dimensione, 0); } else Shell_sintassi.Stato_VALORE = 130;
            scheda.chiudere_remoto_comando(Shell_sintassi.Stato_VALORE);
            editor_di_righe.Dimensione = editor_di_righe.cursore_VALORE = editor_di_righe.START_finestra = 0;
        }
    }
}
