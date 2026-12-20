// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** effettivo_dati avvio_macchina statoSuccessivo 호출되는 Java punto_di_ingresso. JVM과 host 운영체제에 의존하지 않는다. */
public final class Nucleo {
    static int totale_VALORE(int estremoFinale) {
        int SUM_VALORE = 0;
        for (int INDICE = 1; INDICE <= estremoFinale; INDICE++) SUM_VALORE += INDICE;
        return SUM_VALORE;
    }

    static boolean prove() {
        int[] insiemeDiValori = new int[4];
        insiemeDiValori[2] = totale_VALORE(10);
        int negativo_VALORE = -7;
        int minimo = 0x80000000;
        int Divisione_KR = -1;
        int INDICE = Memoria_area.allocare_Memoria();
        boolean passare_VALORE = insiemeDiValori[0] == 0 && insiemeDiValori[2] == 55 && insiemeDiValori.length == 4
            && negativo_VALORE / 3 == -2 && negativo_VALORE % 3 == -1 && minimo / Divisione_KR == minimo
            && minimo % Divisione_KR == 0 && "한글".length() == 2 && "한글".charAt(1) == '글'
            && INDICE >= 0 && Memoria_area.Reso_KR(INDICE) && !Memoria_area.Reso_KR(INDICE);
        SMS_Terminale.Scrittura(passare_VALORE ? "JAVA SELFTEST PASS\n" : "JAVA SELFTEST FAIL\n");
        return passare_VALORE;
    }

    public static void avvia() {
        SMS_Terminale.Prepara();
        SMS_Terminale.Scrittura("JKOROS NATIVE JAVA\n");
        SMS_Terminale.Scrittura("Java 기계어 kernel_VALORE avvia\n");
        if (cellulare_VALORE.contrassegnoDiAvvio() != 0x2badb002) {
            SMS_Terminale.Scrittura("BAD MULTIBOOT MAGIC\n");
            cellulare_VALORE.arrestaEsecuzione();
        }
        if (!prove()) cellulare_VALORE.arrestaEsecuzione();
        if (Memoria_area.MAIUSC_Memoria_ridimensionare() < 15360) {
            SMS_Terminale.Scrittura("At least 16 MiB RAM required\n");
            cellulare_VALORE.arrestaEsecuzione();
        }
        cellulare_VALORE.Prepara_USER_app();
        SMS_Terminale.Scrittura("USER ELF: ring 3 / paging / int 0x80\n");
        rete_driver.Prepara();
        rete_Pila.LIBERA_Processi();
        Memoria_file_system.Prepara();
        conservaFile.Prepara();
        InterpreteComandi.avvia();
    }
}
