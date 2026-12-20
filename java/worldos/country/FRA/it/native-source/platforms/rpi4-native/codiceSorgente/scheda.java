// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 computer limite_VALORE. 포인터를 Java int로 잘라 넘기지 않는다. */
public final class scheda {
    public static native int leggiPixelVisualizzato(int posizioneOrizzontale, int Verticale_funzione);
    public static native void scrivere_display_pixel(int posizioneOrizzontale, int Verticale_funzione, int colore);
    public static native int shadowing(int Kind_VALORE, int Azione);
    public static native void chiudere_remoto_comando(int Stato_VALORE);
    public static native void remoto_aspetta(int Stato_VALORE);
    public static native void scrivere_seriale(int VALORE);
    public static native int leggiDallaPortaSeriale();
    public static native int millisecondo();
    public static native int CPU_privilegio_livello();
    public static native int Prepara_schermata();
    public static native int larghezzaDelloSchermo();
    public static native int schermata_altezza();
    public static native void scriviPixelSulloSchermo(int posizioneOrizzontale, int Verticale_funzione, int colore);
    public static native void REND_CPU();
    public static native int Crea_task(int INDICE);
    public static native int task_Stato(int INDICE);
    public static native void Ferma(int Stato_VALORE);
    public static native int verificaCpp();
    public static native int eseguire_USER_app(int INDICE);
    public static native int assegno_USER_app();
    public static native int preparaArgomenti(int articolo_CONTA_NUMERI);
    public static native int Esegui_USER_File();
    public static native int eseguiFileLinux();
    public static native int argomento_byte(int INDICE, int posizione, int VALORE);
    public static native int terminale(int Azione);
    public static native int controllo_USER_app(int Azione);
    public static native void commutaIO(int Azione);
    public static native int trasferimento_di_file_servizio(int Azione);
    public static native int rete_stato(int voce_VALORE, int INDICE);
    public static native int rete_Impostazioni(int Azione, int e_mail, int maschera_VALORE, int gateway_VALORE);
    public static native int inviare_risposta(int e_mail, int ordine_VALORE);
    public static native int leggiRisposta(int voce_VALORE);
    public static native int query_Sistema(int voce_VALORE, int INDICE);
    public static native void spegniAlimentazione();
}
