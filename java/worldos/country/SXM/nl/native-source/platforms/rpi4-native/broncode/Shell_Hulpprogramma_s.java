// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 같은 RAM VFS와 표준 입출력을 쓰는 Shell 내장 hulpmiddelen. */
public final class Shell_Hulpprogramma_s {
    static int[] gegevens = new int[16384];
    static int invoerbestand = -1;
    static int open_Bestand(int argument_INDEX, int Proces_MODUS) {
        int verwerkteWaarde = Opdrachtvertolker.pad(argument_INDEX); return verwerkteWaarde < 0 ? verwerkteWaarde : GeheugenBestanden.Openen(Proces_MODUS);
    }
    static boolean Bereid_voor_invoer(int argument_INDEX) {
        invoerbestand = -1;
        if (argument_INDEX < Opdrachtvertolker.token_AANTAL) {
            invoerbestand = open_Bestand(argument_INDEX, 0);
            if (invoerbestand < 0) { Opdrachtvertolker.fout(invoerbestand); return false; }
        }
        return true;
    }
    static int Lezen() {
        if (invoerbestand >= 3) return GeheugenBestanden.Lezen(invoerbestand);
        while (true) {
            int byte_gegevens = Bord.leesSerieel(); if (byte_gegevens == -2 || byte_gegevens == 4) return 256;
            if (byte_gegevens == 3) { Opdrachtvertolker.resultaat = 130; return 256; }
            if (byte_gegevens >= 0) return byte_gegevens; Bord.RENDEMENT_CPU();
        }
    }
    static void Sluiten() { if (invoerbestand >= 3) GeheugenBestanden.Sluiten(invoerbestand); invoerbestand = -1; }
    static void Weergave_WAARDE() {
        int laatstePositie = Opdrachtvertolker.token_AANTAL == 1 ? 2 : Opdrachtvertolker.token_AANTAL;
        for (int argument_INDEX = 1; argument_INDEX < laatstePositie; argument_INDEX++) {
            if (!Bereid_voor_invoer(argument_INDEX)) continue;
            int byte_gegevens; while ((byte_gegevens = Lezen()) != 256 && byte_gegevens >= 0) Bord.schrijfSerieel(byte_gegevens);
            if (byte_gegevens < 0) Opdrachtvertolker.fout(byte_gegevens); Sluiten();
        }
    }
    static void Bestand_Taak(String Actie_nummer) {
        if (Opdrachtvertolker.token_AANTAL != 2) { Opdrachtvertolker.resultaat = 2; TerminalInEnUitvoer.Schrijven("사용법: mkdir/rmdir/touch bestand\n"); return; }
        int verwerkteWaarde = Opdrachtvertolker.pad(1);
        if (verwerkteWaarde >= 0) {
            if (Actie_nummer.charAt(0) == 'm') verwerkteWaarde = GeheugenBestanden.maken_map();
            else if (Actie_nummer.charAt(0) == 'r') verwerkteWaarde = GeheugenBestanden.verwijderen_map();
            else { verwerkteWaarde = GeheugenBestanden.Openen(65); if (verwerkteWaarde >= 3) verwerkteWaarde = GeheugenBestanden.Sluiten(verwerkteWaarde); }
        }
        if (verwerkteWaarde < 0) Opdrachtvertolker.fout(verwerkteWaarde);
    }
    static void kopiëren_WAARDE(boolean isVerplaatst) {
        if (Opdrachtvertolker.token_AANTAL != 3) { Opdrachtvertolker.resultaat = 2; TerminalInEnUitvoer.Schrijven("사용법: cp/mv origineel doel_eindpunt (bestand)\n"); return; }
        int verwerkteWaarde = Opdrachtvertolker.pad(1); if (verwerkteWaarde >= 0) verwerkteWaarde = GeheugenBestanden.normaliseren_WAARDE();
        if (verwerkteWaarde < 0) { Opdrachtvertolker.fout(verwerkteWaarde); return; }
        int oorspronkelijkNummer = GeheugenBestanden.Zoeken_invoer(); if (oorspronkelijkNummer < 0) { Opdrachtvertolker.fout(-2); return; }
        int invoer_AANTAL_8f7753a1 = GeheugenBestanden.tijdsduur_WAARDE[oorspronkelijkNummer]; for (int lus_INDEX = 0; lus_INDEX < invoer_AANTAL_8f7753a1; lus_INDEX++) gegevens[lus_INDEX] = GeheugenBestanden.leesGegevens(oorspronkelijkNummer, lus_INDEX);
        verwerkteWaarde = Opdrachtvertolker.pad(2); if (verwerkteWaarde >= 0) verwerkteWaarde = GeheugenBestanden.normaliseren_WAARDE();
        if (verwerkteWaarde < 0) { Opdrachtvertolker.fout(verwerkteWaarde); return; }
        if (GeheugenBestanden.Zoeken_invoer() == oorspronkelijkNummer) { if (!isVerplaatst) Opdrachtvertolker.fout(-22); return; }
        if (isVerplaatst) { verwerkteWaarde = GeheugenBestanden.Naam_wijzigen_invoer(oorspronkelijkNummer); if (verwerkteWaarde < 0) Opdrachtvertolker.fout(verwerkteWaarde); return; }
        int nummerVanGeopendBestand = GeheugenBestanden.Openen(577); if (nummerVanGeopendBestand < 0) { Opdrachtvertolker.fout(nummerVanGeopendBestand); return; }
        for (int lus_INDEX = 0; lus_INDEX < invoer_AANTAL_8f7753a1; lus_INDEX++) { verwerkteWaarde = GeheugenBestanden.Schrijven(nummerVanGeopendBestand, gegevens[lus_INDEX]); if (verwerkteWaarde < 0) { Opdrachtvertolker.fout(verwerkteWaarde); break; } }
        GeheugenBestanden.Sluiten(nummerVanGeopendBestand);
    }
    static int cijfer_WAARDE(int argument_INDEX) {
        if (argument_INDEX >= Opdrachtvertolker.token_AANTAL) return -1;
        int invoer_AANTAL_8f7753a1 = 0; for (int lus_INDEX = 0; lus_INDEX < Opdrachtvertolker.tijdsduur_WAARDE[argument_INDEX]; lus_INDEX++) { int codepoint = Opdrachtvertolker.token_WAARDE[Opdrachtvertolker.vertrekpunt[argument_INDEX] + lus_INDEX]; if (codepoint < '0' || codepoint > '9' || invoer_AANTAL_8f7753a1 > 10000) return -1; invoer_AANTAL_8f7753a1 = invoer_AANTAL_8f7753a1 * 10 + codepoint - '0'; } return invoer_AANTAL_8f7753a1;
    }
    static void telwaarde() {
        int argument_INDEX = 1, optie = 0;
        if (Opdrachtvertolker.gelijkeTekst(1, "-c") || Opdrachtvertolker.gelijkeTekst(1, "-l") || Opdrachtvertolker.gelijkeTekst(1, "-w")) { optie = Opdrachtvertolker.gelijkeTekst(1, "-c") ? 1 : Opdrachtvertolker.gelijkeTekst(1, "-l") ? 2 : 3; argument_INDEX++; }
        if (Opdrachtvertolker.token_AANTAL > argument_INDEX + 1) { Opdrachtvertolker.resultaat = 2; TerminalInEnUitvoer.Schrijven("사용법: wc [-c|-l|-w] [bestand]\n"); return; }
        if (!Bereid_voor_invoer(argument_INDEX)) return;
        int byte_AANTAL = 0, tekstregels = 0, aantalLexicaleEenheden = 0, byte_gegevens; boolean lexicaleEenheid = false;
        while ((byte_gegevens = Lezen()) >= 0 && byte_gegevens != 256) { byte_AANTAL++; if (byte_gegevens == 10) tekstregels++; boolean Space = byte_gegevens == 32 || byte_gegevens >= 9 && byte_gegevens <= 13; if (!Space && !lexicaleEenheid) aantalLexicaleEenheden++; lexicaleEenheid = !Space; }
        Sluiten(); if (byte_gegevens < 0) { Opdrachtvertolker.fout(byte_gegevens); return; }
        if (optie != 0) TerminalInEnUitvoer.nummer(optie == 1 ? byte_AANTAL : optie == 2 ? tekstregels : aantalLexicaleEenheden);
        else { TerminalInEnUitvoer.nummer(tekstregels); TerminalInEnUitvoer.Tekens(' '); TerminalInEnUitvoer.nummer(aantalLexicaleEenheden); TerminalInEnUitvoer.Tekens(' '); TerminalInEnUitvoer.nummer(byte_AANTAL); } TerminalInEnUitvoer.Tekens(10);
    }
    static void Zoeken_invoer() {
        if (Opdrachtvertolker.token_AANTAL < 2 || Opdrachtvertolker.token_AANTAL > 3) { Opdrachtvertolker.resultaat = 2; TerminalInEnUitvoer.Schrijven("사용법: grep 찾을문구 [bestand]\n"); return; }
        if (!Bereid_voor_invoer(2)) return;
        int invoer_AANTAL_8f7753a1 = 0, byte_gegevens, voldoetAanPatroon = 0;
        while (true) {
            byte_gegevens = Lezen();
            if (byte_gegevens == 10 || byte_gegevens == 256 || byte_gegevens < 0) {
                boolean werdGevonden = false;
                for (int lus_INDEX = 0; lus_INDEX <= invoer_AANTAL_8f7753a1 - Opdrachtvertolker.tijdsduur_WAARDE[1]; lus_INDEX++) {
                    boolean isHetzelfde = true; for (int inner_functie = 0; inner_functie < Opdrachtvertolker.tijdsduur_WAARDE[1]; inner_functie++) if (gegevens[lus_INDEX + inner_functie] != Opdrachtvertolker.token_WAARDE[Opdrachtvertolker.vertrekpunt[1] + inner_functie]) isHetzelfde = false;
                    if (isHetzelfde) werdGevonden = true;
                }
                if (werdGevonden && (invoer_AANTAL_8f7753a1 > 0 || byte_gegevens == 10)) { for (int lus_INDEX = 0; lus_INDEX < invoer_AANTAL_8f7753a1; lus_INDEX++) Bord.schrijfSerieel(gegevens[lus_INDEX]); TerminalInEnUitvoer.Tekens(10); voldoetAanPatroon++; }
                invoer_AANTAL_8f7753a1 = 0; if (byte_gegevens != 10) break;
            } else if (invoer_AANTAL_8f7753a1 < gegevens.length) gegevens[invoer_AANTAL_8f7753a1++] = byte_gegevens;
            else { Opdrachtvertolker.fout(-28); Sluiten(); return; }
        }
        Sluiten(); if (byte_gegevens < 0) Opdrachtvertolker.fout(byte_gegevens); else if (Opdrachtvertolker.resultaat == 0) Opdrachtvertolker.resultaat = voldoetAanPatroon == 0 ? 1 : 0;
    }
    static void kop_WAARDE(boolean achterstePositie) {
        int argument_INDEX = 1, tekstregels = 10;
        if (Opdrachtvertolker.gelijkeTekst(1, "-n")) { tekstregels = cijfer_WAARDE(2); argument_INDEX = 3; }
        if (tekstregels < 0 || Opdrachtvertolker.token_AANTAL > argument_INDEX + 1) { Opdrachtvertolker.resultaat = 2; TerminalInEnUitvoer.Schrijven("사용법: head/tail [-n tekstregels] [bestand]\n"); return; }
        if (!Bereid_voor_invoer(argument_INDEX)) return;
        int invoer_AANTAL_8f7753a1 = 0, byte_gegevens;
        while ((byte_gegevens = Lezen()) != 256 && byte_gegevens >= 0) { if (invoer_AANTAL_8f7753a1 == gegevens.length) { Opdrachtvertolker.fout(-28); Sluiten(); return; } gegevens[invoer_AANTAL_8f7753a1++] = byte_gegevens; }
        Sluiten(); if (byte_gegevens < 0) { Opdrachtvertolker.fout(byte_gegevens); return; }
        int lokaal_START = 0, beëindigen_functie = invoer_AANTAL_8f7753a1;
        if (tekstregels == 0) return;
        if (achterstePositie) { int totaal_AANTAL = 0; for (int lus_INDEX = invoer_AANTAL_8f7753a1 - 2; lus_INDEX >= 0; lus_INDEX--) if (gegevens[lus_INDEX] == 10 && ++totaal_AANTAL == tekstregels) { lokaal_START = lus_INDEX + 1; break; } }
        else { int totaal_AANTAL = 0; for (int lus_INDEX = 0; lus_INDEX < invoer_AANTAL_8f7753a1; lus_INDEX++) if (gegevens[lus_INDEX] == 10 && ++totaal_AANTAL == tekstregels) { beëindigen_functie = lus_INDEX + 1; break; } }
        for (int lus_INDEX = lokaal_START; lus_INDEX < beëindigen_functie; lus_INDEX++) Bord.schrijfSerieel(gegevens[lus_INDEX]);
    }
    static void schrijven_Samenzijn() {
        boolean toevoegen = Opdrachtvertolker.gelijkeTekst(1, "-a"); int argument_INDEX = toevoegen ? 2 : 1;
        if (Opdrachtvertolker.token_AANTAL != argument_INDEX + 1) { Opdrachtvertolker.resultaat = 2; TerminalInEnUitvoer.Schrijven("사용법: tee [-a] bestand\n"); return; }
        int nummerVanGeopendBestand = open_Bestand(argument_INDEX, toevoegen ? 1089 : 577); if (nummerVanGeopendBestand < 0) { Opdrachtvertolker.fout(nummerVanGeopendBestand); return; }
        invoerbestand = -1; int byte_gegevens;
        while ((byte_gegevens = Lezen()) != 256 && byte_gegevens >= 0) { int verwerkteWaarde = GeheugenBestanden.Schrijven(nummerVanGeopendBestand, byte_gegevens); if (verwerkteWaarde < 0) { Opdrachtvertolker.fout(verwerkteWaarde); break; } Bord.schrijfSerieel(byte_gegevens); }
        GeheugenBestanden.Sluiten(nummerVanGeopendBestand);
    }
}
