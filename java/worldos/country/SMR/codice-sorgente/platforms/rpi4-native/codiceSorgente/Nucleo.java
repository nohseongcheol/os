// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** nativo Java 커널의 Pi4 stato_iniziale 이식판. Linux/JVM 위에서 실행하지 않는다. */
public final class Nucleo {
    static int[] iterazioniDellAttività = new int[3];
    static int[] task_SUM = new int[3];
    static int task_ordine;
    static int task_errore;
    static int casuale_seme = 17;

    static void verificare(boolean condizione, int INDICE) {
        if (!condizione) { IngressoUscitaTerminale.Scrittura("FAIL "); IngressoUscitaTerminale.numero(INDICE); scheda.Ferma(INDICE); }
    }
    static int ramo(int VALORE) {
        switch (VALORE) { case -100: return 7; case 2: return 9; case 1000: return 11; default: return 3; }
    }
    static int selezioneDensa(int VALORE) {
        switch (VALORE) { case 0: return 9; case 1: return 12; case 2: return 17; case 3: return 20; default: return -1; }
    }
    static int[] Reso_array(int[] array_VALORE) { return array_VALORE; }
    static void test_aritmetico() {
        int VALORE = casuale_seme;
        verificare(VALORE * 7 - VALORE == 102 && VALORE / 3 == 5 && VALORE % 3 == 2, 1);
        int minimoIntero = 0x80000000, menoUno = -1;
        verificare(minimoIntero / menoUno == minimoIntero && minimoIntero % menoUno == 0, 2);
        verificare(minimoIntero + minimoIntero == 0 && -minimoIntero == minimoIntero, 3);
        verificare((-VALORE >> 2) == -5 && (-VALORE >>> 2) == 1073741819 && (VALORE << 33) == 34, 4);
        verificare((byte)(VALORE * 16) == 16 && (short)65535 == -1 && (char)menoUno == 65535, 5);
        int[] array_VALORE = new int[5];
        for (int Loop_INDICE = 0; Loop_INDICE < array_VALORE.length; Loop_INDICE++) array_VALORE[Loop_INDICE] = Loop_INDICE * VALORE;
        array_VALORE[2]++;
        verificare(Reso_array(array_VALORE) == array_VALORE && array_VALORE[2] == 35 && array_VALORE[4] == 68, 6);
        verificare(ramo(VALORE - 117) == 7 && ramo(VALORE - 15) == 9 && ramo(VALORE) == 3 && selezioneDensa(VALORE - 15) == 17, 7);
        String testo = "한글 😀";
        verificare(testo.length() == 5 && testo.charAt(0) == '한' && testo.charAt(3) == 0xd83d, 8);
        verificare(scheda.CPU_privilegio_livello() == 1, 9);
        IngressoUscitaTerminale.Scrittura("JAVA AOT PASS int32/ref64/array/string/switch EL1\n");
    }
    public static void Attività(int INDICE) {
        // REND_CPU 전후 locale_Scope 변수가 보존되는지 Verifiche: 각 작업은 독립된 computer 스택을 쓴다.
        int locale_VALORE = INDICE * 100;
        for (int Loop_INDICE = 0; Loop_INDICE < 10; Loop_INDICE++) {
            if (task_ordine % 2 + 1 != INDICE) task_errore++;
            task_ordine++;
            locale_VALORE += Loop_INDICE + INDICE;
            task_SUM[INDICE] = locale_VALORE;
            iterazioniDellAttività[INDICE]++;
            scheda.REND_CPU();
            if (locale_VALORE != task_SUM[INDICE]) task_errore++;
        }
    }
    static void test_Tasks() {
        task_ordine = 0; task_errore = 0;
        iterazioniDellAttività[1] = 0; iterazioniDellAttività[2] = 0;
        verificare(scheda.Crea_task(1) == 0 && scheda.Crea_task(2) == 0, 20);
        int rotazione_CONTA_NUMERI = 0;
        while (scheda.task_Stato(1) != 0 || scheda.task_Stato(2) != 0) {
            scheda.REND_CPU();
            verificare(++rotazione_CONTA_NUMERI < 100, 21);
        }
        verificare(iterazioniDellAttività[1] == 10 && iterazioniDellAttività[2] == 10 && task_ordine == 20 && task_errore == 0, 22);
        verificare(task_SUM[1] == 155 && task_SUM[2] == 265, 23);
        IngressoUscitaTerminale.Scrittura("TASK PASS two stacks / 20 alternating steps (cooperative)\n");
    }
    static void rettangolo(int posizioneOrizzontale, int Verticale_funzione, int larghezza, int altezza_VALORE, int colore) {
        for (int Y_coordinata = Verticale_funzione; Y_coordinata < Verticale_funzione + altezza_VALORE; Y_coordinata++)
            for (int coordinata_x = posizioneOrizzontale; coordinata_x < posizioneOrizzontale + larghezza; coordinata_x++) scheda.scriviPixelSulloSchermo(coordinata_x, Y_coordinata, colore);
    }
    static void schermata() {
        if (scheda.Prepara_schermata() == 0) { IngressoUscitaTerminale.Scrittura("FRAMEBUFFER unavailable\n"); return; }
        rettangolo(0, 0, scheda.larghezzaDelloSchermo(), scheda.schermata_altezza(), 0x302018);
        rettangolo(40, 40, 560, 400, 0xefe8e2);
        rettangolo(40, 40, 560, 40, 0x905020);
        rettangolo(60, 110, 240, 140, 0x90b050);
        rettangolo(320, 110, 260, 140, 0xd0a040);
        rettangolo(60, 290, 520, 120, 0xd8d0c8);
        IngressoUscitaTerminale.Scrittura("FRAMEBUFFER PASS "); IngressoUscitaTerminale.numero(scheda.larghezzaDelloSchermo()); IngressoUscitaTerminale.Caratteri('x');
        IngressoUscitaTerminale.numero(scheda.schermata_altezza()); IngressoUscitaTerminale.Scrittura(" RGB32 (drawing only)\n");
    }
    static void test_C() {
        int risultato = scheda.verificaCpp();
        verificare(risultato == 0, 100 + risultato);
        IngressoUscitaTerminale.Scrittura("C++ POSIX-KOR PASS direct Java RAM file API\n");
    }
    static void verificaProgrammiUtente() {
        verificare(scheda.assegno_USER_app() == 0, 200);
        IngressoUscitaTerminale.Scrittura("ELF64 REJECT PASS malformed / ABI / bounds / W^X\n");
        int risultatoIniziale = scheda.eseguire_USER_app(0);
        if (risultatoIniziale != 0) { IngressoUscitaTerminale.Scrittura("USER DEMO RESULT "); IngressoUscitaTerminale.numero(risultatoIniziale); IngressoUscitaTerminale.Caratteri(10); }
        verificare(risultatoIniziale == 0, 201);
        IngressoUscitaTerminale.Scrittura("EL0 C++ PASS constructors / RAII / file / heap / syscall pointers\n");
        int[] valoriAttesi = new int[]{-1001, -1001, -1002, -1001, -1003, -1004, -1001, -1002};
        for (int INDICE = 0; INDICE < valoriAttesi.length; INDICE++) {
            IngressoUscitaTerminale.Scrittura("USER CHECK "); IngressoUscitaTerminale.numero(INDICE); IngressoUscitaTerminale.Caratteri(10);
            int risultato = scheda.eseguire_USER_app(INDICE + 1);
            if (risultato != valoriAttesi[INDICE]) { IngressoUscitaTerminale.Scrittura("USER RESULT "); IngressoUscitaTerminale.numero(risultato); IngressoUscitaTerminale.Caratteri(10); }
            verificare(risultato == valoriAttesi[INDICE], 210 + INDICE);
        }
        verificare(scheda.eseguire_USER_app(0) == 0, 220);
        IngressoUscitaTerminale.Scrittura("USER PROTECTION PASS kernel/text/MMIO/stack/NX/privilege/timer; kernel recovered\n");
    }
    static void test_Rete() {
        int risultato = scheda.eseguire_USER_app(9);
        if (risultato != 0) { IngressoUscitaTerminale.Scrittura("UDP RESULT "); IngressoUscitaTerminale.numero(risultato); IngressoUscitaTerminale.Caratteri(10); }
        verificare(risultato == 0, 230);
    }
    static void msinfo32_exe() {
        IngressoUscitaTerminale.Scrittura("Own Java AOT kernel / AArch64 EL1 / Raspberry Pi 4\n");
        IngressoUscitaTerminale.Scrittura("No Linux kernel. Java subset + MicroPython; no full OpenJDK/CPython/Swing.\n");
        IngressoUscitaTerminale.Scrittura("EL0 ELF64 / MMU / W^X / SVC ABI v1 / 2-second user deadline\n");
        IngressoUscitaTerminale.Scrittura("IPv4 TCP/UDP: lwIP over auxiliary UART SLIP; guest FTP. No GENET/Wi-Fi/DNS/TLS yet.\n");
        IngressoUscitaTerminale.Scrittura("Guest TinyCC and static-subset jaot. No SD filesystem or full OpenJDK/pthread.\n");
    }
    public static void avvia() {
        IngressoUscitaTerminale.Scrittura("WorldOS it · Ciao · 😀\n");
        test_aritmetico();
        test_C();
        test_Tasks();
        schermata();
        verificaProgrammiUtente();
        test_Rete();
        IngressoUscitaTerminale.Scrittura("NATIVE READY\n");
        InterpreteComandi.Esegui_comando();
    }
}
