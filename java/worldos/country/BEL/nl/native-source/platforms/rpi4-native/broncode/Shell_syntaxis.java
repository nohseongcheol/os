// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 제한된 interactief Shell 문법. 파이프는 순차 Uitvoeren_opdracht, 환경은 같은 셸에서 공유한다. */
public final class Shell_syntaxis {
    static int[] broncode = new int[4 * 4096], soort_WAARDE = new int[4 * 128], starten = new int[4 * 128], einde = new int[4 * 128];
    static int[] variabele_naam = new int[16 * 32], variabele_gegevens = new int[16 * 256], lengteVanNaam = new int[16], WAARDE_tijdsduur = new int[16];
    static int[] script_WAARDE = new int[4 * 16384];
    static int Status_WAARDE, nestingsdiepte, geschreven;
    static boolean bezigMetVerbinden, script_beëindigen, extensie_fout;
    static boolean naam_teken(int codepoint) { return codepoint >= 'a' && codepoint <= 'z' || codepoint >= 'A' && codepoint <= 'Z' || codepoint == '_' || codepoint >= 128; }
    static boolean naamachtervoegsel(int codepoint) { return naam_teken(codepoint) || codepoint >= '0' && codepoint <= '9'; }
    static void fout(String tekst) { Bord.schakelIO(0); TerminalInEnUitvoer.Schrijven("opdracht parseren_WAARDE: "); TerminalInEnUitvoer.Schrijven(tekst); TerminalInEnUitvoer.Tekens(10); Status_WAARDE = 2; }
    static int Lezen(int invoer_AANTAL_8f7753a1, int huidigeDiepte) {
        int actueel_INDEX = 0, totaal_AANTAL = 0, BASIS_functie = huidigeDiepte * 4096, speciaal_teken = huidigeDiepte * 128;
        while (actueel_INDEX < invoer_AANTAL_8f7753a1) {
            while (actueel_INDEX < invoer_AANTAL_8f7753a1 && (broncode[BASIS_functie + actueel_INDEX] == 32 || broncode[BASIS_functie + actueel_INDEX] == 9)) actueel_INDEX++;
            if (actueel_INDEX == invoer_AANTAL_8f7753a1 || broncode[BASIS_functie + actueel_INDEX] == '#') break;
            if (totaal_AANTAL == 128) { fout("낱말이 너무 많습니다"); return -1; }
            int START_functie = actueel_INDEX, codepoint = broncode[BASIS_functie + actueel_INDEX], gegevens_soort = 0;
            if (codepoint == ';') { gegevens_soort = 1; actueel_INDEX++; }
            else if (codepoint == '&') { if (actueel_INDEX + 1 >= invoer_AANTAL_8f7753a1 || broncode[BASIS_functie + actueel_INDEX + 1] != '&') { fout("뒤에서 실행하는 작업은 지원하지 않습니다"); return -1; } gegevens_soort = 2; actueel_INDEX += 2; }
            else if (codepoint == '|') { actueel_INDEX++; gegevens_soort = actueel_INDEX < invoer_AANTAL_8f7753a1 && broncode[BASIS_functie + actueel_INDEX] == '|' ? 3 : 4; if (gegevens_soort == 3) actueel_INDEX++; }
            else if (codepoint == '>') { actueel_INDEX++; gegevens_soort = actueel_INDEX < invoer_AANTAL_8f7753a1 && broncode[BASIS_functie + actueel_INDEX] == '>' ? 6 : 5; if (gegevens_soort == 6) actueel_INDEX++; }
            else if (codepoint == '<') { gegevens_soort = 7; actueel_INDEX++; }
            else {
                int Citaat = 0;
                while (actueel_INDEX < invoer_AANTAL_8f7753a1) {
                    codepoint = broncode[BASIS_functie + actueel_INDEX];
                    if (codepoint == '`' && Citaat != 39 || codepoint == '$' && Citaat != 39 && actueel_INDEX + 1 < invoer_AANTAL_8f7753a1 && broncode[BASIS_functie + actueel_INDEX + 1] == '(') { fout("opdracht resultaat 치환은 지원하지 않습니다"); return -1; }
                    if (codepoint == '\\' && Citaat != 39) { if (++actueel_INDEX == invoer_AANTAL_8f7753a1) { fout("invoerregel 끝의 역빗금 뒤에 문자가 필요합니다"); return -1; } actueel_INDEX++; continue; }
                    if (codepoint == Citaat) { Citaat = 0; actueel_INDEX++; continue; }
                    if (Citaat == 0 && (codepoint == 39 || codepoint == 34)) { Citaat = codepoint; actueel_INDEX++; continue; }
                    if (Citaat == 0 && (codepoint == 32 || codepoint == 9 || codepoint == ';' || codepoint == '&' || codepoint == '|' || codepoint == '<' || codepoint == '>')) break;
                    actueel_INDEX++;
                }
                if (Citaat != 0) { fout("따옴표가 닫히지 않았습니다"); return -1; }
                if (actueel_INDEX < invoer_AANTAL_8f7753a1 && (broncode[BASIS_functie + actueel_INDEX] == '>' || broncode[BASIS_functie + actueel_INDEX] == '<')) {
                    boolean numeriekeWaarde = actueel_INDEX > START_functie;
                    for (int lus_INDEX = START_functie; lus_INDEX < actueel_INDEX; lus_INDEX++) if (broncode[BASIS_functie + lus_INDEX] < '0' || broncode[BASIS_functie + lus_INDEX] > '9') numeriekeWaarde = false;
                    if (numeriekeWaarde) { fout("번호를 지정한 bestand descriptorvermelding I_O 전환은 지원하지 않습니다"); return -1; }
                }
            }
            soort_WAARDE[speciaal_teken + totaal_AANTAL] = gegevens_soort; starten[speciaal_teken + totaal_AANTAL] = START_functie; einde[speciaal_teken + totaal_AANTAL] = actueel_INDEX; totaal_AANTAL++;
        }
        boolean lexicaleEenheid = false;
        for (int lus_INDEX = 0; lus_INDEX < totaal_AANTAL; lus_INDEX++) {
            int tijdelijkeGegevens = soort_WAARDE[speciaal_teken + lus_INDEX];
            if (tijdelijkeGegevens == 0) lexicaleEenheid = true;
            else if (tijdelijkeGegevens >= 5) { if (++lus_INDEX == totaal_AANTAL || soort_WAARDE[speciaal_teken + lus_INDEX] != 0) { fout("I_O 전환에 bestand 이름이 필요합니다"); return -1; } }
            else { if (!lexicaleEenheid || lus_INDEX == totaal_AANTAL - 1 && tijdelijkeGegevens != 1) { fout("명령이 빠졌습니다"); return -1; } lexicaleEenheid = false; }
        }
        if (totaal_AANTAL > 0 && !lexicaleEenheid && soort_WAARDE[speciaal_teken + totaal_AANTAL - 1] != 1) { fout("명령이 빠졌습니다"); return -1; }
        return totaal_AANTAL;
    }
    static boolean bereik_sms(int[] gegevens_MATRIX, int lokaal_START, int invoer_AANTAL_8f7753a1, String teken_functie) {
        if (invoer_AANTAL_8f7753a1 != teken_functie.length()) return false; for (int lus_INDEX = 0; lus_INDEX < invoer_AANTAL_8f7753a1; lus_INDEX++) if (gegevens_MATRIX[lokaal_START + lus_INDEX] != teken_functie.charAt(lus_INDEX)) return false; return true;
    }
    static void plaatsWaarde(int byte_gegevens) {
        if (geschreven >= Opdrachtvertolker.token_WAARDE.length) { if (!extensie_fout) fout("변수를 펼친 명령이 너무 깁니다"); extensie_fout = true; return; }
        Opdrachtvertolker.token_WAARDE[geschreven++] = byte_gegevens;
    }
    static void variabele_WAARDE(int[] gegevens_MATRIX, int START_functie, int invoer_AANTAL_8f7753a1) {
        if (bereik_sms(gegevens_MATRIX, START_functie, invoer_AANTAL_8f7753a1, "PWD")) { plaatsWaarde('/'); for (int lus_INDEX = 0; lus_INDEX < GeheugenBestanden.actueel_tijdsduur; lus_INDEX++) plaatsWaarde(GeheugenBestanden.actueel_item[lus_INDEX]); return; }
        if (bereik_sms(gegevens_MATRIX, START_functie, invoer_AANTAL_8f7753a1, "HOME")) { plaatsWaarde('/'); return; }
        if (bereik_sms(gegevens_MATRIX, START_functie, invoer_AANTAL_8f7753a1, "?")) {
            int gegevens_WAARDE = Status_WAARDE, cijfer = 100; boolean isGestart = false;
            while (cijfer > 0) { int navolgend_WAARDE = gegevens_WAARDE / cijfer; if (navolgend_WAARDE != 0 || isGestart || cijfer == 1) { plaatsWaarde('0' + navolgend_WAARDE); isGestart = true; } gegevens_WAARDE %= cijfer; cijfer /= 10; } return;
        }
        for (int lus_INDEX = 0; lus_INDEX < 16; lus_INDEX++) if (lengteVanNaam[lus_INDEX] == invoer_AANTAL_8f7753a1) {
            boolean VERGELIJKEN = true; for (int inner_functie = 0; inner_functie < invoer_AANTAL_8f7753a1; inner_functie++) if (variabele_naam[lus_INDEX * 32 + inner_functie] != gegevens_MATRIX[START_functie + inner_functie]) VERGELIJKEN = false;
            if (VERGELIJKEN) { for (int inner_functie = 0; inner_functie < WAARDE_tijdsduur[lus_INDEX]; inner_functie++) plaatsWaarde(variabele_gegevens[lus_INDEX * 256 + inner_functie]); return; }
        }
    }
    static boolean Word_WAARDE(int indexVanLexicaleEenheid, int huidigeDiepte) {
        int leescursor = starten[huidigeDiepte * 128 + indexVanLexicaleEenheid], beëindigen_functie = einde[huidigeDiepte * 128 + indexVanLexicaleEenheid], BASIS_functie = huidigeDiepte * 4096, Citaat = 0;
        if (leescursor < beëindigen_functie && broncode[BASIS_functie + leescursor] == '~' && (leescursor + 1 == beëindigen_functie || broncode[BASIS_functie + leescursor + 1] == '/')) { plaatsWaarde('/'); leescursor++; }
        while (leescursor < beëindigen_functie) {
            int codepoint = broncode[BASIS_functie + leescursor++];
            if (codepoint == Citaat) { Citaat = 0; continue; }
            if (Citaat == 0 && (codepoint == 39 || codepoint == 34)) { Citaat = codepoint; continue; }
            if (codepoint == '\\' && Citaat != 39) { int Volgende_functie = broncode[BASIS_functie + leescursor++]; if (Citaat == 34 && Volgende_functie != '$' && Volgende_functie != '"' && Volgende_functie != '\\') plaatsWaarde('\\'); plaatsWaarde(Volgende_functie); continue; }
            if (codepoint == '$' && Citaat != 39 && leescursor < beëindigen_functie) {
                boolean accolade = broncode[BASIS_functie + leescursor] == '{'; if (accolade) leescursor++;
                int beginlocatie = leescursor;
                if (leescursor < beëindigen_functie && broncode[BASIS_functie + leescursor] == '?') leescursor++;
                else while (leescursor < beëindigen_functie && naamachtervoegsel(broncode[BASIS_functie + leescursor])) leescursor++;
                if (accolade && (leescursor == beëindigen_functie || broncode[BASIS_functie + leescursor] != '}')) { fout("변수의 중괄호가 닫히지 않았습니다"); return false; }
                if (leescursor == beginlocatie && !accolade) { plaatsWaarde('$'); continue; }
                variabele_WAARDE(broncode, BASIS_functie + beginlocatie, leescursor - beginlocatie); if (accolade) leescursor++; continue;
            }
            plaatsWaarde(codepoint);
        }
        return !extensie_fout;
    }
    static int omgeving_Instellingen(int argument_INDEX, boolean verwijderen) {
        int lokaal_START = Opdrachtvertolker.vertrekpunt[argument_INDEX], beëindigen_functie = lokaal_START + Opdrachtvertolker.tijdsduur_WAARDE[argument_INDEX], positieVanGelijkheid = lokaal_START;
        while (positieVanGelijkheid < beëindigen_functie && Opdrachtvertolker.token_WAARDE[positieVanGelijkheid] != '=') positieVanGelijkheid++;
        int invoer_AANTAL_8f7753a1 = positieVanGelijkheid - lokaal_START;
        if (invoer_AANTAL_8f7753a1 < 1 || invoer_AANTAL_8f7753a1 > 31 || !naam_teken(Opdrachtvertolker.token_WAARDE[lokaal_START]) || !verwijderen && positieVanGelijkheid == beëindigen_functie || beëindigen_functie - positieVanGelijkheid - 1 > 255) return 2;
        for (int lus_INDEX = lokaal_START; lus_INDEX < positieVanGelijkheid; lus_INDEX++) if (!naamachtervoegsel(Opdrachtvertolker.token_WAARDE[lus_INDEX])) return 2;
        if (bereik_sms(Opdrachtvertolker.token_WAARDE, lokaal_START, invoer_AANTAL_8f7753a1, "PWD") || bereik_sms(Opdrachtvertolker.token_WAARDE, lokaal_START, invoer_AANTAL_8f7753a1, "HOME")) return 2;
        int werdGevonden = -1, informatie_leeg_Status = -1;
        for (int lus_INDEX = 0; lus_INDEX < 16; lus_INDEX++) {
            if (lengteVanNaam[lus_INDEX] == 0) informatie_leeg_Status = lus_INDEX;
            if (lengteVanNaam[lus_INDEX] != invoer_AANTAL_8f7753a1) continue;
            boolean VERGELIJKEN = true; for (int inner_functie = 0; inner_functie < invoer_AANTAL_8f7753a1; inner_functie++) if (variabele_naam[lus_INDEX * 32 + inner_functie] != Opdrachtvertolker.token_WAARDE[lokaal_START + inner_functie]) VERGELIJKEN = false;
            if (VERGELIJKEN) werdGevonden = lus_INDEX;
        }
        if (verwijderen) { if (werdGevonden >= 0) lengteVanNaam[werdGevonden] = 0; return 0; }
        if (werdGevonden < 0) werdGevonden = informatie_leeg_Status; if (werdGevonden < 0) return 1;
        lengteVanNaam[werdGevonden] = invoer_AANTAL_8f7753a1; WAARDE_tijdsduur[werdGevonden] = beëindigen_functie - positieVanGelijkheid - 1;
        for (int lus_INDEX = 0; lus_INDEX < invoer_AANTAL_8f7753a1; lus_INDEX++) variabele_naam[werdGevonden * 32 + lus_INDEX] = Opdrachtvertolker.token_WAARDE[lokaal_START + lus_INDEX];
        for (int lus_INDEX = positieVanGelijkheid + 1; lus_INDEX < beëindigen_functie; lus_INDEX++) variabele_gegevens[werdGevonden * 256 + lus_INDEX - positieVanGelijkheid - 1] = Opdrachtvertolker.token_WAARDE[lus_INDEX];
        return 0;
    }
    static void weergeven_omgeving() {
        TerminalInEnUitvoer.Schrijven("HOME=/\nPWD="); GeheugenBestanden.actueel_schrijven(); TerminalInEnUitvoer.Tekens(10);
        for (int lus_INDEX = 0; lus_INDEX < 16; lus_INDEX++) if (lengteVanNaam[lus_INDEX] > 0) {
            for (int inner_functie = 0; inner_functie < lengteVanNaam[lus_INDEX]; inner_functie++) Bord.schrijfSerieel(variabele_naam[lus_INDEX * 32 + inner_functie]); TerminalInEnUitvoer.Tekens('=');
            for (int inner_functie = 0; inner_functie < WAARDE_tijdsduur[lus_INDEX]; inner_functie++) Bord.schrijfSerieel(variabele_gegevens[lus_INDEX * 256 + inner_functie]); TerminalInEnUitvoer.Tekens(10);
        }
    }
    static void Uitvoeren_opdracht(int[] gegevens_MATRIX, int beginafwijking, int invoer_AANTAL_8f7753a1, int huidigeDiepte) {
        if (huidigeDiepte >= 4 || invoer_AANTAL_8f7753a1 > 4096) { fout("opdracht 파일의 nesting_WAARDE 또는 invoerregel tijdsduur_WAARDE 제한을 넘었습니다"); return; }
        for (int lus_INDEX = 0; lus_INDEX < invoer_AANTAL_8f7753a1; lus_INDEX++) broncode[huidigeDiepte * 4096 + lus_INDEX] = gegevens_MATRIX[beginafwijking + lus_INDEX];
        int totaal_AANTAL = Lezen(invoer_AANTAL_8f7753a1, huidigeDiepte); if (totaal_AANTAL < 0) return;
        int leescursor = 0, voorwaardeVervuld = 1;
        while (leescursor < totaal_AANTAL) {
            int Groep_beëindigen = leescursor;
            while (Groep_beëindigen < totaal_AANTAL && (soort_WAARDE[huidigeDiepte * 128 + Groep_beëindigen] == 0 || soort_WAARDE[huidigeDiepte * 128 + Groep_beëindigen] >= 4)) Groep_beëindigen++;
            boolean Uitvoeren_cc685ae5 = voorwaardeVervuld == 1 || voorwaardeVervuld == 2 && Status_WAARDE == 0 || voorwaardeVervuld == 3 && Status_WAARDE != 0;
            if (Uitvoeren_cc685ae5) {
                boolean Vorige_item_INDEX = false;
                while (leescursor < Groep_beëindigen) {
                    int Volgende_functie = leescursor; while (Volgende_functie < Groep_beëindigen && soort_WAARDE[huidigeDiepte * 128 + Volgende_functie] != 4) Volgende_functie++;
                    boolean VERBINDEN_Stream = Volgende_functie < Groep_beëindigen; int invoer_page = -1, uitvoer_page = -1, uitvoermodus = 0;
                    Opdrachtvertolker.token_AANTAL = 0; geschreven = 0; extensie_fout = false;
                    for (int lus_INDEX = leescursor; lus_INDEX < Volgende_functie; lus_INDEX++) {
                        int gegevens_soort = soort_WAARDE[huidigeDiepte * 128 + lus_INDEX];
                        if (gegevens_soort >= 5) { if (gegevens_soort == 7) { if (invoer_page >= 0) { fout("invoer_WAARDE 전환이 겹쳤습니다"); return; } invoer_page = ++lus_INDEX; } else { if (uitvoer_page >= 0) { fout("tekstuitvoer 전환이 겹쳤습니다"); return; } uitvoer_page = ++lus_INDEX; uitvoermodus = gegevens_soort; } continue; }
                        if (Opdrachtvertolker.token_AANTAL == 32) { fout("인수가 너무 많습니다"); return; }
                        int argument_INDEX = Opdrachtvertolker.token_AANTAL++; Opdrachtvertolker.vertrekpunt[argument_INDEX] = geschreven;
                        if (!Word_WAARDE(lus_INDEX, huidigeDiepte)) return;
                        Opdrachtvertolker.tijdsduur_WAARDE[argument_INDEX] = geschreven - Opdrachtvertolker.vertrekpunt[argument_INDEX];
                    }
                    bezigMetVerbinden = Vorige_item_INDEX || VERBINDEN_Stream || invoer_page >= 0 || uitvoer_page >= 0;
                    if (bezigMetVerbinden && (Opdrachtvertolker.gelijkeTekst(0, "vi") || Opdrachtvertolker.gelijkeTekst(0, "edit") || Opdrachtvertolker.gelijkeTekst(0, "load") || Opdrachtvertolker.gelijkeTekst(0, "gui") || Opdrachtvertolker.gelijkeTekst(0, "terminal") || Opdrachtvertolker.gelijkeTekst(0, "sh") || Opdrachtvertolker.gelijkeTekst(0, "source"))) { fout("interactief 명령과 opdracht 파일은 I_O 전환이나 Stream_WAARDE 연결에 쓸 nummer 없습니다"); return; }
                    ShellInEnUitvoer.starten(Vorige_item_INDEX, VERBINDEN_Stream);
                    for (int omleiding = 0; omleiding < 2; omleiding++) {
                        int invoer_functie_206f1c6d = omleiding == 0 ? invoer_page : uitvoer_page; if (invoer_functie_206f1c6d < 0) continue;
                        int START_functie = geschreven; if (!Word_WAARDE(invoer_functie_206f1c6d, huidigeDiepte)) { ShellInEnUitvoer.einde(); return; }
                        int verwerkteWaarde = GeheugenBestanden.pad_START(geschreven - START_functie);
                        for (int inner_functie = START_functie; verwerkteWaarde >= 0 && inner_functie < geschreven; inner_functie++) verwerkteWaarde = GeheugenBestanden.pad_byte(inner_functie - START_functie, Opdrachtvertolker.token_WAARDE[inner_functie]);
                        if (verwerkteWaarde >= 0) verwerkteWaarde = GeheugenBestanden.Openen(omleiding == 0 ? 0 : uitvoermodus == 6 ? 1089 : 577);
                        if (verwerkteWaarde < 0) { ShellInEnUitvoer.einde(); Opdrachtvertolker.fout(verwerkteWaarde); Status_WAARDE = 1; return; }
                        if (omleiding == 0) ShellInEnUitvoer.invoerbestand = verwerkteWaarde; else ShellInEnUitvoer.uitvoerbestand = verwerkteWaarde;
                    }
                    ShellInEnUitvoer.Toestaan_interactief = huidigeDiepte == 0 && leescursor == 0 && Volgende_functie == totaal_AANTAL;
                    nestingsdiepte = huidigeDiepte; Opdrachtvertolker.resultaat = 0; Bord.schakelIO(1);
                    Opdrachtvertolker.opdracht();
                    Bord.terminal(3);
                    int teruggegevenWaarde = Opdrachtvertolker.resultaat, Stream_fout = ShellInEnUitvoer.fout_WAARDE;
                    ShellInEnUitvoer.einde(); bezigMetVerbinden = false;
                    Status_WAARDE = Stream_fout < 0 ? 1 : teruggegevenWaarde;
                    if (Stream_fout < 0) { Opdrachtvertolker.fout(Stream_fout); return; }
                    if (script_beëindigen || teruggegevenWaarde == -1005) return;
                    Vorige_item_INDEX = true; leescursor = Volgende_functie + 1;
                }
            }
            if (Groep_beëindigen < totaal_AANTAL) voorwaardeVervuld = soort_WAARDE[huidigeDiepte * 128 + Groep_beëindigen];
            leescursor = Groep_beëindigen + 1;
        }
    }
    static void Uitvoeren_Bestand() {
        if (Opdrachtvertolker.token_AANTAL != 2 || nestingsdiepte >= 3) { Opdrachtvertolker.resultaat = 2; TerminalInEnUitvoer.Schrijven("사용법: sh bestand (nesting_WAARDE nestingsdiepte <= 3)\n"); return; }
        int huidigeDiepte = nestingsdiepte + 1, verwerkteWaarde = Opdrachtvertolker.pad(1); if (verwerkteWaarde >= 0) verwerkteWaarde = GeheugenBestanden.Openen(0);
        if (verwerkteWaarde < 0) { Opdrachtvertolker.fout(verwerkteWaarde); return; }
        int invoer_AANTAL_8f7753a1 = 0, byte_gegevens;
        while ((byte_gegevens = GeheugenBestanden.Lezen(verwerkteWaarde)) != 256 && byte_gegevens >= 0 && invoer_AANTAL_8f7753a1 < 16384) script_WAARDE[huidigeDiepte * 16384 + invoer_AANTAL_8f7753a1++] = byte_gegevens;
        GeheugenBestanden.Sluiten(verwerkteWaarde); Bord.schakelIO(0);
        for (int leescursor = 0; leescursor < invoer_AANTAL_8f7753a1 && !script_beëindigen;) {
            int beëindigen_functie = leescursor; while (beëindigen_functie < invoer_AANTAL_8f7753a1 && script_WAARDE[huidigeDiepte * 16384 + beëindigen_functie] != 10) beëindigen_functie++;
            int geldig_tijdsduur = beëindigen_functie - leescursor; if (geldig_tijdsduur > 0 && script_WAARDE[huidigeDiepte * 16384 + beëindigen_functie - 1] == 13) geldig_tijdsduur--;
            Uitvoeren_opdracht(script_WAARDE, huidigeDiepte * 16384 + leescursor, geldig_tijdsduur, huidigeDiepte); leescursor = beëindigen_functie + 1;
        }
        Opdrachtvertolker.resultaat = Status_WAARDE; script_beëindigen = false; nestingsdiepte = huidigeDiepte - 1;
    }
}
