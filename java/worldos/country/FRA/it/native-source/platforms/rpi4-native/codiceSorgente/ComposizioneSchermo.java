// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** schermata tagliare_VALORE·띠 합성·puntatore 밑그림을 관리한다. effettivo_dati schermata Memoria_dati 접근은 보드가 담당한다. */
public final class ComposizioneSchermo {
    static int larghezza, altezza_VALORE, composizioneInCorso, SINISTRA_limite_VALORE, MAIUSC_limite, DESTRA_limite_VALORE, MINUSC_limite_VALORE;
    static int puntatore_X, puntatore_Y, puntatore_forma;
    static int metàBassaDelContatore, metàAltaDelContatore;
    static int[] pixelComposti = new int[32 * 1920];
    static int[] puntatore_sfondo = new int[21 * 21];
    static int[] limitiRitagliati = new int[4];
    public static void Prepara(int estensioneInLarghezza, int durata_VALORE) {
        larghezza = estensioneInLarghezza; altezza_VALORE = durata_VALORE; composizioneInCorso = 0; puntatore_forma = 0;
        metàBassaDelContatore = 0; metàAltaDelContatore = 0;
    }
    public static int ottieniLarghezza() { return larghezza; }
    public static int get_altezza() { return altezza_VALORE; }
    public static int leggiMetàBassaDelContatore() { return metàBassaDelContatore; }
    public static int leggiMetàAltaDelContatore() { return metàAltaDelContatore; }
    public static int ritagliare_VALORE(int indiceOrdinale) { return limitiRitagliati[indiceOrdinale]; }
    static int sommaLunghezzaPositiva(int START_VALORE, int durata_VALORE) {
        if (START_VALORE > 2147483647 - durata_VALORE) return 2147483647;
        return START_VALORE + durata_VALORE;
    }
    public static int ritagliare(int posizioneOrizzontale, int Verticale_funzione, int estensioneInLarghezza, int durata_VALORE) {
        if (larghezza == 0 || estensioneInLarghezza <= 0 || durata_VALORE <= 0) return 0;
        int DESTRA = sommaLunghezzaPositiva(posizioneOrizzontale, estensioneInLarghezza), latoInferiore = sommaLunghezzaPositiva(Verticale_funzione, durata_VALORE);
        int sinistro = composizioneInCorso != 0 ? SINISTRA_limite_VALORE : 0, latoSuperiore = composizioneInCorso != 0 ? MAIUSC_limite : 0;
        int posizioneOrizzontaleMassima = composizioneInCorso != 0 ? DESTRA_limite_VALORE : larghezza, posizioneVerticaleMassima = composizioneInCorso != 0 ? MINUSC_limite_VALORE : altezza_VALORE;
        if (posizioneOrizzontale < sinistro) posizioneOrizzontale = sinistro;
        if (Verticale_funzione < latoSuperiore) Verticale_funzione = latoSuperiore;
        if (DESTRA > posizioneOrizzontaleMassima) DESTRA = posizioneOrizzontaleMassima;
        if (latoInferiore > posizioneVerticaleMassima) latoInferiore = posizioneVerticaleMassima;
        if (DESTRA <= posizioneOrizzontale || latoInferiore <= Verticale_funzione) return 0;
        limitiRitagliati[0] = posizioneOrizzontale; limitiRitagliati[1] = Verticale_funzione;
        limitiRitagliati[2] = DESTRA - posizioneOrizzontale; limitiRitagliati[3] = latoInferiore - Verticale_funzione;
        return 1;
    }
    public static int avvia(int posizioneOrizzontale, int Verticale_funzione, int estensioneInLarghezza, int durata_VALORE) {
        if (composizioneInCorso != 0 || durata_VALORE > 32 || ritagliare(posizioneOrizzontale, Verticale_funzione, estensioneInLarghezza, durata_VALORE) == 0) return 0;
        SINISTRA_limite_VALORE = limitiRitagliati[0]; MAIUSC_limite = limitiRitagliati[1];
        DESTRA_limite_VALORE = SINISTRA_limite_VALORE + limitiRitagliati[2]; MINUSC_limite_VALORE = MAIUSC_limite + limitiRitagliati[3];
        composizioneInCorso = 1; return 1;
    }
    static boolean puntatore_bit(int posizioneOrizzontale, int Verticale_funzione, int forma_VALORE) {
        if (forma_VALORE == 1) return posizioneOrizzontale >= 0 && posizioneOrizzontale <= Verticale_funzione / 2 && Verticale_funzione < 16;
        if (forma_VALORE == 3) posizioneOrizzontale = 20 - posizioneOrizzontale;
        int differenza = posizioneOrizzontale - Verticale_funzione; if (differenza < 0) differenza = -differenza;
        return (differenza <= 1 && posizioneOrizzontale >= 3 && posizioneOrizzontale <= 17) ||
            (posizioneOrizzontale >= 2 && posizioneOrizzontale <= 8 && Verticale_funzione >= 2 && Verticale_funzione <= 8 && (posizioneOrizzontale <= 3 || Verticale_funzione <= 3)) ||
            (posizioneOrizzontale >= 12 && posizioneOrizzontale <= 18 && Verticale_funzione >= 12 && Verticale_funzione <= 18 && (posizioneOrizzontale >= 17 || Verticale_funzione >= 17));
    }
    static int puntatore_pixel(int posizioneOrizzontale, int Verticale_funzione) {
        if (puntatore_bit(posizioneOrizzontale, Verticale_funzione, puntatore_forma)) return 2;
        for (int riga_di_ingresso = -1; riga_di_ingresso <= 1; riga_di_ingresso++) for (int slot_voce = -1; slot_voce <= 1; slot_voce++)
            if (puntatore_bit(posizioneOrizzontale + slot_voce, Verticale_funzione + riga_di_ingresso, puntatore_forma)) return 1;
        return 0;
    }
    static void display_pixel(int posizioneOrizzontale, int Verticale_funzione, int colore) {
        int slot_voce = posizioneOrizzontale - puntatore_X, riga_di_ingresso = Verticale_funzione - puntatore_Y;
        if (puntatore_forma != 0 && slot_voce >= 0 && riga_di_ingresso >= 0 && slot_voce < 21 && riga_di_ingresso < 21) {
            puntatore_sfondo[riga_di_ingresso * 21 + slot_voce] = colore;
            int p_VALORE = puntatore_pixel(slot_voce, riga_di_ingresso); if (p_VALORE != 0) colore = p_VALORE == 2 ? 0xffffff : 0x101010;
        }
        if (scheda.leggiPixelVisualizzato(posizioneOrizzontale, Verticale_funzione) != colore) {
            scheda.scrivere_display_pixel(posizioneOrizzontale, Verticale_funzione, colore);
            metàBassaDelContatore++; if (metàBassaDelContatore == 0) metàAltaDelContatore++;
        }
    }
    public static void Fine() {
        if (composizioneInCorso == 0) return;
        for (int riga_di_ingresso = MAIUSC_limite; riga_di_ingresso < MINUSC_limite_VALORE; riga_di_ingresso++) for (int slot_voce = SINISTRA_limite_VALORE; slot_voce < DESTRA_limite_VALORE; slot_voce++)
            display_pixel(slot_voce, riga_di_ingresso, pixelComposti[(riga_di_ingresso - MAIUSC_limite) * 1920 + slot_voce]);
        composizioneInCorso = 0;
    }
    public static int pixel(int posizioneOrizzontale, int Verticale_funzione, int colore) {
        if (posizioneOrizzontale < 0 || Verticale_funzione < 0 || posizioneOrizzontale >= larghezza || Verticale_funzione >= altezza_VALORE) return 0;
        if (composizioneInCorso != 0) {
            if (posizioneOrizzontale >= SINISTRA_limite_VALORE && posizioneOrizzontale < DESTRA_limite_VALORE && Verticale_funzione >= MAIUSC_limite && Verticale_funzione < MINUSC_limite_VALORE)
                pixelComposti[(Verticale_funzione - MAIUSC_limite) * 1920 + posizioneOrizzontale] = colore;
        } else display_pixel(posizioneOrizzontale, Verticale_funzione, colore);
        return 0;
    }
    public static void rettangolo_Riempi(int posizioneOrizzontale, int Verticale_funzione, int estensioneInLarghezza, int durata_VALORE, int colore) {
        if (ritagliare(posizioneOrizzontale, Verticale_funzione, estensioneInLarghezza, durata_VALORE) == 0) return;
        posizioneOrizzontale = limitiRitagliati[0]; Verticale_funzione = limitiRitagliati[1]; estensioneInLarghezza = limitiRitagliati[2]; durata_VALORE = limitiRitagliati[3];
        for (int riga_di_ingresso = Verticale_funzione; riga_di_ingresso < Verticale_funzione + durata_VALORE; riga_di_ingresso++) for (int slot_voce = posizioneOrizzontale; slot_voce < posizioneOrizzontale + estensioneInLarghezza; slot_voce++) {
            if (composizioneInCorso != 0) pixelComposti[(riga_di_ingresso - MAIUSC_limite) * 1920 + slot_voce] = colore;
            else display_pixel(slot_voce, riga_di_ingresso, colore);
        }
    }
    public static void puntatore(int posizioneOrizzontale, int Verticale_funzione, int forma_VALORE) {
        if (larghezza == 0) return;
        int nuovaPosizioneOrizzontale = posizioneOrizzontale - (forma_VALORE >= 2 ? 10 : 0), nuovaPosizioneVerticale = Verticale_funzione - (forma_VALORE >= 2 ? 10 : 0);
        if (puntatore_forma == forma_VALORE && puntatore_X == nuovaPosizioneOrizzontale && puntatore_Y == nuovaPosizioneVerticale) return;
        if (puntatore_forma != 0) for (int riga_di_ingresso = 0; riga_di_ingresso < 21; riga_di_ingresso++) for (int slot_voce = 0; slot_voce < 21; slot_voce++) {
            int primoOperando = puntatore_X + slot_voce, valoreTre = puntatore_Y + riga_di_ingresso;
            if (primoOperando >= 0 && valoreTre >= 0 && primoOperando < larghezza && valoreTre < altezza_VALORE) scheda.scrivere_display_pixel(primoOperando, valoreTre, puntatore_sfondo[riga_di_ingresso * 21 + slot_voce]);
        }
        puntatore_forma = forma_VALORE; puntatore_X = nuovaPosizioneOrizzontale; puntatore_Y = nuovaPosizioneVerticale;
        if (forma_VALORE != 0) for (int riga_di_ingresso = 0; riga_di_ingresso < 21; riga_di_ingresso++) for (int slot_voce = 0; slot_voce < 21; slot_voce++) {
            int primoOperando = puntatore_X + slot_voce, valoreTre = puntatore_Y + riga_di_ingresso;
            if (primoOperando >= 0 && valoreTre >= 0 && primoOperando < larghezza && valoreTre < altezza_VALORE) {
                puntatore_sfondo[riga_di_ingresso * 21 + slot_voce] = scheda.leggiPixelVisualizzato(primoOperando, valoreTre);
                int p_VALORE = puntatore_pixel(slot_voce, riga_di_ingresso); if (p_VALORE != 0) scheda.scrivere_display_pixel(primoOperando, valoreTre, p_VALORE == 2 ? 0xffffff : 0x101010);
            }
        }
    }
}
