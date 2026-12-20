// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** primoElemento IDE 장치의 512바이트 논리 sezione_VALORE. 이 계층은 포맷을 만들거나 임의 장치를 지우지 않는다. */
public final class dispositivo_di_archiviazione_connessione {
    static boolean reparto_IT_Disponibile = false;
    static int[] sezione_dati = new int[512];
    static void attendiBrevemente() {
        for (int INDICE = 0; INDICE < 4; INDICE++) cellulare_VALORE.leggiByteDiIO(0x3f6);
    }
    static int attendiCheSiaPronto(boolean datiNecessari) {
        int avvia = cellulare_VALORE.millisecondo();
        while (cellulare_VALORE.millisecondo() - avvia < 500) {
            int Stato_VALORE = cellulare_VALORE.leggiByteDiIO(0x1f7);
            if (Stato_VALORE == 0 || Stato_VALORE == 255) return -19;
            if ((Stato_VALORE & 128) == 0) {
                if ((Stato_VALORE & 33) != 0) return -5;
                if (!datiNecessari || (Stato_VALORE & 8) != 0) return 0;
            }
            cellulare_VALORE.cediBrevemente();
        }
        return -110;
    }
    static int richiesta(int sezione_VALORE, int comando) {
        if (sezione_VALORE < 0 || sezione_VALORE >= 2048) return -22;
        cellulare_VALORE.scriviByteDiIO(0x3f6, 2); // polling; IDE IRQ usare_VALORE 안 함
        cellulare_VALORE.scriviByteDiIO(0x1f6, 0xe0); attendiBrevemente();
        int risultato = attendiCheSiaPronto(false);
        if (risultato < 0) return risultato;
        cellulare_VALORE.scriviByteDiIO(0x1f2, 1);
        cellulare_VALORE.scriviByteDiIO(0x1f3, sezione_VALORE & 255);
        cellulare_VALORE.scriviByteDiIO(0x1f4, (sezione_VALORE >>> 8) & 255);
        cellulare_VALORE.scriviByteDiIO(0x1f5, 0);
        cellulare_VALORE.scriviByteDiIO(0x1f7, comando); attendiBrevemente();
        return attendiCheSiaPronto(true);
    }
    static int Lettura(int sezione_VALORE) {
        int risultato = richiesta(sezione_VALORE, 0x20);
        if (risultato < 0) return risultato;
        for (int INDICE = 0; INDICE < 256; INDICE++) {
            int VALORE = cellulare_VALORE.leggiInteroCortoDiIO(0x1f0);
            sezione_dati[INDICE * 2] = VALORE & 255; sezione_dati[INDICE * 2 + 1] = VALORE >>> 8;
        }
        attendiBrevemente(); return attendiCheSiaPronto(false);
    }
    static int Scrittura(int sezione_VALORE) {
        if (!reparto_IT_Disponibile || sezione_VALORE < 1 || sezione_VALORE > 518) return -19;
        int risultato = richiesta(sezione_VALORE, 0x30);
        if (risultato < 0) return risultato;
        for (int INDICE = 0; INDICE < 256; INDICE++)
            cellulare_VALORE.scriviInteroCortoDiIO(0x1f0, sezione_dati[INDICE * 2] | sezione_dati[INDICE * 2 + 1] << 8);
        attendiBrevemente(); return attendiCheSiaPronto(false);
    }
    static int allineato_output() {
        if (!reparto_IT_Disponibile) return -19;
        cellulare_VALORE.scriviByteDiIO(0x1f7, 0xe7); attendiBrevemente();
        return attendiCheSiaPronto(false);
    }
    static int analizzare_intero(int posizione) {
        return sezione_dati[posizione] | sezione_dati[posizione + 1] << 8 | sezione_dati[posizione + 2] << 16 | sezione_dati[posizione + 3] << 24;
    }
    static void scrivere_intero_VALORE(int posizione, int VALORE) {
        for (int INDICE = 0; INDICE < 4; INDICE++) sezione_dati[posizione + INDICE] = (VALORE >>> (INDICE * 8)) & 255;
    }
}
