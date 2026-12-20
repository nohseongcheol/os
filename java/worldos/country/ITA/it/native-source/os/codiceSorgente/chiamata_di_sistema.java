// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** int 0x80 게이트가 호출한다. 모든 spazio_utente puntatore/길이는 accesso_voce 전에 검사한다. */
public final class chiamata_di_sistema {
    static int[] areaTemporanea = new int[1024];

    static int array_durata(int e_mail) {
        if (!esecuzione_manager.ritagliare(e_mail, 4)) return -14;
        int durata_VALORE = esecuzione_manager.numero(e_mail);
        if (durata_VALORE < 0 || durata_VALORE > (esecuzione_manager.USER_chiudere - e_mail - 4) / 4) return -14;
        return durata_VALORE;
    }

    public static int Processi_VALORE_voce(int INDICE, int primoOperando, int SECONDO_operando, int terzoOperando, int quartoOperando, int quintoOperando) {
        if (INDICE == 30) return File_descrittore_manager.aperto_File(primoOperando, SECONDO_operando, terzoOperando);
        if (INDICE == 31) return File_descrittore_manager.leggiFile(primoOperando, SECONDO_operando, terzoOperando);
        if (INDICE == 32) return File_descrittore_manager.scrivere_File(primoOperando, SECONDO_operando, terzoOperando);
        if (INDICE == 33) return File_descrittore_manager.Chiudi_File(primoOperando);
        if (INDICE == 34) return File_descrittore_manager.cercare_File(primoOperando, SECONDO_operando, terzoOperando);
        if (INDICE == 35) return File_descrittore_manager.Duplica_descrittore(primoOperando, 0, false, 0);
        if (INDICE == 36) return File_descrittore_manager.Duplica_descrittore(primoOperando, SECONDO_operando, true, 0);
        if (INDICE == 37) return File_descrittore_manager.leggiStatoDelFile(primoOperando, SECONDO_operando);
        if (INDICE == 38) return File_descrittore_manager.rimuovere_File_voce_nome(primoOperando);
        if (INDICE == 39) return File_descrittore_manager.set_File_durata(primoOperando, SECONDO_operando);
        if (INDICE == 40) return File_descrittore_manager.controllo_descrittore(primoOperando, SECONDO_operando, terzoOperando);
        if (INDICE == 41) return File_descrittore_manager.Crea_endpoint(primoOperando, SECONDO_operando, terzoOperando);
        if (INDICE == 42) return File_descrittore_manager.BIND_e_mail(primoOperando, SECONDO_operando, terzoOperando);
        if (INDICE == 43) return File_descrittore_manager.inviare_datagramma_dati(primoOperando, SECONDO_operando, terzoOperando, quartoOperando, quintoOperando);
        if (INDICE == 44) return File_descrittore_manager.ricevere_datagramma_dati(primoOperando, SECONDO_operando, terzoOperando, quartoOperando, quintoOperando);
        if (INDICE == 45) return File_descrittore_manager.leggiIndirizzoDelSocket(primoOperando, SECONDO_operando, terzoOperando);
        if (INDICE == 46) return File_descrittore_manager.set_ricevere_TIMEOUT(primoOperando, SECONDO_operando);
        if (INDICE == 47) {
            int descrittore_VALORE = File_descrittore_manager.TROVA_descrittore(primoOperando);
            if (descrittore_VALORE < 0) return -9;
            if (File_descrittore_manager.Kind_VALORE[descrittore_VALORE] != 2) return -22;
            return conservaFile.sincronizzare();
        }
        if (INDICE == 1) {
            int durata_VALORE = array_durata(primoOperando);
            if (durata_VALORE < 0) return durata_VALORE;
            if (durata_VALORE > 4096) return -90;
            for (int carattere_VALORE = 0; carattere_VALORE < durata_VALORE; carattere_VALORE++) SMS_Terminale.Caratteri(esecuzione_manager.numero(primoOperando + 4 + carattere_VALORE * 4) & 65535);
            return durata_VALORE;
        }
        if (INDICE == 2) return esecuzione_manager.argomento_CONTA_NUMERI;
        if (INDICE == 3) return primoOperando >= 0 && primoOperando < esecuzione_manager.argomento_CONTA_NUMERI ? esecuzione_manager.argomento_e_mail[primoOperando] : 0;
        if (INDICE == 10) return rete_Pila.Apri(primoOperando);
        if (INDICE == 11) {
            int durata_VALORE = array_durata(quartoOperando);
            if (durata_VALORE < 0) return durata_VALORE;
            if (quintoOperando < 0 || quintoOperando > durata_VALORE || quintoOperando > 1024) return -90;
            for (int posizione = 0; posizione < quintoOperando; posizione++) areaTemporanea[posizione] = esecuzione_manager.numero(quartoOperando + 4 + posizione * 4) & 255;
            return rete_Pila.inviare(primoOperando, SECONDO_operando, terzoOperando, areaTemporanea, quintoOperando);
        }
        if (INDICE == 12) {
            int durata_VALORE = array_durata(SECONDO_operando);
            if (durata_VALORE < 0) return durata_VALORE;
            if (terzoOperando < 0 || terzoOperando > 2000) return -22;
            int risultato = rete_Pila.ricevere(primoOperando, areaTemporanea, durata_VALORE < 1024 ? durata_VALORE : 1024, terzoOperando);
            if (risultato >= 0) for (int posizione = 0; posizione < risultato; posizione++) esecuzione_manager.scrivere_numero(SECONDO_operando + 4 + posizione * 4, areaTemporanea[posizione]);
            return risultato;
        }
        if (INDICE == 13) return rete_Pila.Chiudi(primoOperando);
        if (INDICE == 14) return rete_Pila.indirizzoProprio;
        if (INDICE == 15) return rete_Pila.peer_e_mail(primoOperando);
        if (INDICE == 16) return rete_Pila.peer_numero_di_porta(primoOperando);
        if (INDICE == 22) {
            if (primoOperando < 0 || primoOperando > 65535) return -22;
            SMS_Terminale.Caratteri(primoOperando); return 1;
        }
        if (INDICE == 20 || INDICE == 21) {
            int nome_ridimensionare = array_durata(primoOperando), dati_ridimensionare = array_durata(SECONDO_operando);
            if (nome_ridimensionare < 0 || dati_ridimensionare < 0) return -14;
            if (nome_ridimensionare < 1 || nome_ridimensionare > 64) return -22;
            int durata_VALORE = 0;
            while (durata_VALORE < nome_ridimensionare && esecuzione_manager.numero(primoOperando + 4 + durata_VALORE * 4) != 0) {
                Memoria_file_system.Nome[durata_VALORE] = esecuzione_manager.numero(primoOperando + 4 + durata_VALORE * 4);
                durata_VALORE++;
            }
            if (!Memoria_file_system.assegno_nome(Memoria_file_system.Nome, durata_VALORE)) return -22;
            if (INDICE == 20) {
                int file = Memoria_file_system.TROVA_voce(Memoria_file_system.Nome, durata_VALORE);
                if (file < 0) return file;
                int Dimensione = Memoria_file_system.ridimensionare_elenco[file];
                if (Dimensione > dati_ridimensionare) return -90;
                int e_mail = cellulare_VALORE.File_Memoria() + file * Memoria_file_system.dimensioneMassima;
                for (int numero = 0; numero < Dimensione; numero++) esecuzione_manager.scrivere_numero(SECONDO_operando + 4 + numero * 4, cellulare_VALORE.leggiMemoria(e_mail + numero));
                return Dimensione;
            }
            if (terzoOperando < 0 || terzoOperando > dati_ridimensionare) return -22;
            if (terzoOperando > Memoria_file_system.dimensioneMassima) return -90;
            for (int numero = 0; numero < terzoOperando; numero++) Memoria_file_system.Modifica_VALORE[numero] = esecuzione_manager.numero(SECONDO_operando + 4 + numero * 4) & 255;
            return Memoria_file_system.Store_VALORE(Memoria_file_system.Nome, durata_VALORE, Memoria_file_system.Modifica_VALORE, terzoOperando);
        }
        return -38;
    }
}
