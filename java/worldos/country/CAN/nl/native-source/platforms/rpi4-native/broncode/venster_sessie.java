// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 네 터미널의 Shell Status_WAARDE. bestand 저장소는 공유하고 pad/variabele_WAARDE/LOG_RECORD/입력은 분리한다. */
public final class venster_sessie {
    static int[] bewaarWaarde = new int[4 * 30000], Bereid_voor = new int[4];
    static int actueel_item, positie;
    static boolean leesVervolg;
    static void MATRIX_WAARDE(int[] gegevens, boolean Store_WAARDE) {
        for (int lus_INDEX = 0; lus_INDEX < gegevens.length; lus_INDEX++) { if (Store_WAARDE) bewaarWaarde[positie++] = gegevens[lus_INDEX]; else gegevens[lus_INDEX] = bewaarWaarde[positie++]; }
    }
    static int WAARDE(int gegevens_WAARDE, boolean werdOpgeslagen) { if (werdOpgeslagen) { bewaarWaarde[positie++] = gegevens_WAARDE; return gegevens_WAARDE; } return bewaarWaarde[positie++]; }
    static void zoeken_functie(int bewaardeSleuf, boolean werdOpgeslagen) {
        positie = bewaardeSleuf * 30000;
        MATRIX_WAARDE(GeheugenBestanden.actueel_item, werdOpgeslagen); GeheugenBestanden.actueel_tijdsduur = WAARDE(GeheugenBestanden.actueel_tijdsduur, werdOpgeslagen);
        MATRIX_WAARDE(Shell_syntaxis.variabele_naam, werdOpgeslagen); MATRIX_WAARDE(Shell_syntaxis.variabele_gegevens, werdOpgeslagen); MATRIX_WAARDE(Shell_syntaxis.lengteVanNaam, werdOpgeslagen); MATRIX_WAARDE(Shell_syntaxis.WAARDE_tijdsduur, werdOpgeslagen);
        Shell_syntaxis.Status_WAARDE = WAARDE(Shell_syntaxis.Status_WAARDE, werdOpgeslagen);
        MATRIX_WAARDE(regeleditor.LOG_RECORD, werdOpgeslagen); MATRIX_WAARDE(regeleditor.LOG_tijdsduur, werdOpgeslagen); MATRIX_WAARDE(regeleditor.Store_WAARDE, werdOpgeslagen); MATRIX_WAARDE(Opdrachtvertolker.invoerregel, werdOpgeslagen);
        regeleditor.LOG_AANTAL = WAARDE(regeleditor.LOG_AANTAL, werdOpgeslagen); regeleditor.LOG_RECORD_beëindigen = WAARDE(regeleditor.LOG_RECORD_beëindigen, werdOpgeslagen);
        regeleditor.Search_WAARDE = WAARDE(regeleditor.Search_WAARDE, werdOpgeslagen); regeleditor.opgeslagenLengte = WAARDE(regeleditor.opgeslagenLengte, werdOpgeslagen);
        regeleditor.Grootte = WAARDE(regeleditor.Grootte, werdOpgeslagen); regeleditor.cursor_WAARDE = WAARDE(regeleditor.cursor_WAARDE, werdOpgeslagen); regeleditor.START_venster = WAARDE(regeleditor.START_venster, werdOpgeslagen);
        Bereid_voor[bewaardeSleuf] = 1;
    }
    static void Proces_WAARDE_invoer() {
        int gebeurtenis_nummer = Bord.terminal(12); if (gebeurtenis_nummer == 0) return;
        zoeken_functie(actueel_item, true);
        for (int lus_INDEX = 0; lus_INDEX < 4; lus_INDEX++) {
            if ((gebeurtenis_nummer & (1 << (8 + lus_INDEX))) != 0) { Bord.controle_gebruiker_app(32 + lus_INDEX); Bereid_voor[lus_INDEX] = 0; }
            if ((gebeurtenis_nummer & (1 << (4 + lus_INDEX))) != 0 && lus_INDEX != actueel_item) Bereid_voor[lus_INDEX] = 0;
        }
        int Volgende_functie = (gebeurtenis_nummer & 15) - 1; if (Volgende_functie < 0) Volgende_functie = 0;
        if (Bereid_voor[Volgende_functie] == 0) for (int lus_INDEX = 0; lus_INDEX < 30000; lus_INDEX++) bewaarWaarde[Volgende_functie * 30000 + lus_INDEX] = 0;
        actueel_item = Volgende_functie; zoeken_functie(actueel_item, false); Bord.terminal(100 + actueel_item); leesVervolg = true;
        TerminalInEnUitvoer.Schrijven("\nTERMINAL FOCUS "); TerminalInEnUitvoer.nummer(actueel_item + 1); TerminalInEnUitvoer.Tekens(10);
    }
    static boolean cv_uitvoerbewerking() {
        if (Bord.controle_gebruiker_app(16 + actueel_item) == 0) return false;
        ShellInEnUitvoer.Toestaan_interactief = true; ShellInEnUitvoer.starten(false, false); Bord.schakelIO(1);
        int verwerkteWaarde = Bord.controle_gebruiker_app(actueel_item); ShellInEnUitvoer.einde();
        if (verwerkteWaarde != -1005) { leesVervolg = false; Shell_syntaxis.Status_WAARDE = verwerkteWaarde < 0 ? 126 : verwerkteWaarde; TerminalInEnUitvoer.Schrijven("exit "); TerminalInEnUitvoer.nummer(verwerkteWaarde); TerminalInEnUitvoer.Tekens(10); Bord.terminal(3); }
        return true;
    }
}
