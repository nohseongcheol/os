// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** UTF-8 byte_WAARDE 경계를 지키는 삽입/삭제, 방향키, opdracht LOG_RECORD, Tab Voltooid_WAARDE. */
public final class regeleditor {
    static boolean opdrachtregel;
    static int[] LOG_RECORD = new int[16 * 1024], LOG_tijdsduur = new int[16], Store_WAARDE = new int[4096], sollicitant = new int[64];
    static int LOG_AANTAL, LOG_RECORD_beëindigen, Search_WAARDE, opgeslagenLengte, Grootte, cursor_WAARDE, sollicitant_AANTAL, sollicitant_tijdsduur, START_venster;
    static boolean toonHorizontalePositie;
    static String opdrachtenlijst = "help info pwd cd ls mkdir rmdir touch cp mv rm cat edit load hex echo clear wc grep head tail tee env export unset history sh source true false exit terminal gui vi javac java python pip jaot cc tcc ftpd sshd vncd veilig_Shell extern_weergeven run samples example tasks selftest ipconfig ip ifconfig ping route netstat ss ps top free df uptime poweroff";
    static int[] opdracht_sollicitant = new int[128];
    static void Toevoegen_opdracht_sollicitant(String invoer_Lijst_f07b3200, int START_functie, int beëindigen_functie, int invoer_tijdsduur) {
        int byte_AANTAL=0;
        for(int plaatsingsindex=START_functie;plaatsingsindex<beëindigen_functie;plaatsingsindex++) {
            int codepoint=invoer_Lijst_f07b3200.charAt(plaatsingsindex);
            if(codepoint>=0xd800 && codepoint<=0xdbff && plaatsingsindex+1<beëindigen_functie)codepoint=0x10000+((codepoint-0xd800)<<10)+invoer_Lijst_f07b3200.charAt(++plaatsingsindex)-0xdc00;
            int nummer=codepoint<128?1:codepoint<2048?2:codepoint<65536?3:4;
            if(byte_AANTAL+nummer>62)return;
            for(int REEKS_WAARDE=nummer-1;REEKS_WAARDE>=0;REEKS_WAARDE--)opdracht_sollicitant[byte_AANTAL++]=nummer==1?codepoint:REEKS_WAARDE==nummer-1?(nummer==2?0xc0:nummer==3?0xe0:0xf0)|(codepoint>>(6*REEKS_WAARDE)):0x80|((codepoint>>(6*REEKS_WAARDE))&63);
        }
        if(byte_AANTAL<invoer_tijdsduur)return;
        for(int plaatsingsindex=0;plaatsingsindex<invoer_tijdsduur;plaatsingsindex++)if(opdracht_sollicitant[plaatsingsindex]!=Opdrachtvertolker.invoerregel[plaatsingsindex])return;
        sollicitant_AANTAL++;sollicitant_tijdsduur=byte_AANTAL+1;
        for(int plaatsingsindex=0;plaatsingsindex<byte_AANTAL;plaatsingsindex++)sollicitant[plaatsingsindex]=opdracht_sollicitant[plaatsingsindex];sollicitant[byte_AANTAL]=' ';
    }
    static int voorkant_WAARDE(int leescursor) { if (leescursor > 0) { leescursor--; while (leescursor > 0 && (Opdrachtvertolker.invoerregel[leescursor] & 192) == 128) leescursor--; } return leescursor; }
    static int BACK_WAARDE(int leescursor) { if (leescursor < Grootte) { leescursor++; while (leescursor < Grootte && (Opdrachtvertolker.invoerregel[leescursor] & 192) == 128) leescursor++; } return leescursor; }
    static int breedtebereik(int START_functie, int doel_WAARDE_INDEX) {
        int aantalTekstcellen = 0;
        for (int lus_INDEX = START_functie; lus_INDEX < doel_WAARDE_INDEX; lus_INDEX++) { int byte_gegevens = Opdrachtvertolker.invoerregel[lus_INDEX]; if ((byte_gegevens & 192) == 128) continue; aantalTekstcellen += byte_gegevens >= 196 ? 2 : 1; }
        return aantalTekstcellen;
    }
    static void opnieuw_proberen_WAARDE() {
        TerminalInEnUitvoer.Schrijven("\r\u001b[2K");
        TerminalInEnUitvoer.Schrijven(opdrachtregel ? "jkoros-native> " : "edit> ");
        zichtbareRegels();
    }
    // 한 물리 invoerregel 안에서 좌우로 이동한다. 긴 명령의 재표시가 bovenzijde 출력을 지우지 않는다.
    static int zichtbareBreedte() { int KOLOMMEN = Bord.terminal(13) & 65535; return KOLOMMEN - (opdrachtregel ? 18 : 9); }
    static void zichtbareRegels() {
        if (cursor_WAARDE < START_venster) START_venster = cursor_WAARDE;
        while (breedtebereik(START_venster, cursor_WAARDE) > zichtbareBreedte()) START_venster = BACK_WAARDE(START_venster);
        int beëindigen_functie = START_venster;
        while (beëindigen_functie < Grootte && breedtebereik(START_venster, BACK_WAARDE(beëindigen_functie)) <= zichtbareBreedte()) beëindigen_functie = BACK_WAARDE(beëindigen_functie);
        TerminalInEnUitvoer.Schrijven("\r\u001b["); TerminalInEnUitvoer.nummer(opdrachtregel ? 16 : 7); TerminalInEnUitvoer.Schrijven("G\u001b[K");
        if (START_venster > 0) TerminalInEnUitvoer.Tekens('<');
        for (int lus_INDEX = START_venster; lus_INDEX < beëindigen_functie; lus_INDEX++) Bord.schrijfSerieel(Opdrachtvertolker.invoerregel[lus_INDEX]);
        TerminalInEnUitvoer.Tekens(beëindigen_functie < Grootte ? '>' : ' ');
        TerminalInEnUitvoer.Schrijven("\u001b["); TerminalInEnUitvoer.nummer(breedtebereik(cursor_WAARDE, beëindigen_functie) + 1); TerminalInEnUitvoer.Tekens('D');
        toonHorizontalePositie = START_venster > 0 || beëindigen_functie < Grootte || breedtebereik(0, Grootte) > zichtbareBreedte();
    }
    static void toevoegen_LOG() {
        if (!opdrachtregel || Grootte == 0 || Grootte > 1024) return;
        if (LOG_AANTAL > 0) {
            int laatstePositie = (LOG_RECORD_beëindigen + 15) % 16; boolean isHetzelfde = LOG_tijdsduur[laatstePositie] == Grootte;
            for (int lus_INDEX = 0; isHetzelfde && lus_INDEX < Grootte; lus_INDEX++) if (LOG_RECORD[laatstePositie * 1024 + lus_INDEX] != Opdrachtvertolker.invoerregel[lus_INDEX]) isHetzelfde = false;
            if (isHetzelfde) return;
        }
        LOG_tijdsduur[LOG_RECORD_beëindigen] = Grootte; for (int lus_INDEX = 0; lus_INDEX < Grootte; lus_INDEX++) LOG_RECORD[LOG_RECORD_beëindigen * 1024 + lus_INDEX] = Opdrachtvertolker.invoerregel[lus_INDEX];
        LOG_RECORD_beëindigen = (LOG_RECORD_beëindigen + 1) % 16; if (LOG_AANTAL < 16) LOG_AANTAL++;
    }
    static void registreerBeweging(int DELTA_WAARDE) {
        if (!opdrachtregel) return;
        if (Search_WAARDE == 0 && DELTA_WAARDE > 0) { opgeslagenLengte = Grootte; for (int lus_INDEX = 0; lus_INDEX < Grootte; lus_INDEX++) Store_WAARDE[lus_INDEX] = Opdrachtvertolker.invoerregel[lus_INDEX]; }
        int Volgende_functie = Search_WAARDE + DELTA_WAARDE; if (Volgende_functie < 0 || Volgende_functie > LOG_AANTAL) return; Search_WAARDE = Volgende_functie;
        if (Search_WAARDE == 0) { Grootte = opgeslagenLengte; for (int lus_INDEX = 0; lus_INDEX < Grootte; lus_INDEX++) Opdrachtvertolker.invoerregel[lus_INDEX] = Store_WAARDE[lus_INDEX]; }
        else { int bewaardeSleuf = (LOG_RECORD_beëindigen + 16 - Search_WAARDE) % 16; Grootte = LOG_tijdsduur[bewaardeSleuf]; for (int lus_INDEX = 0; lus_INDEX < Grootte; lus_INDEX++) Opdrachtvertolker.invoerregel[lus_INDEX] = LOG_RECORD[bewaardeSleuf * 1024 + lus_INDEX]; }
        cursor_WAARDE = Grootte; opnieuw_proberen_WAARDE();
    }
    static void weergeven_LOG() {
        for (int invoer_AANTAL_8f7753a1 = 0; invoer_AANTAL_8f7753a1 < LOG_AANTAL; invoer_AANTAL_8f7753a1++) {
            int bewaardeSleuf = (LOG_RECORD_beëindigen + 16 - LOG_AANTAL + invoer_AANTAL_8f7753a1) % 16; TerminalInEnUitvoer.nummer(invoer_AANTAL_8f7753a1 + 1); TerminalInEnUitvoer.Schrijven("  ");
            for (int lus_INDEX = 0; lus_INDEX < LOG_tijdsduur[bewaardeSleuf]; lus_INDEX++) Bord.schrijfSerieel(LOG_RECORD[bewaardeSleuf * 1024 + lus_INDEX]); TerminalInEnUitvoer.Tekens(10);
        }
    }
    static void Toevoegen_sollicitant(int[] gegevens_MATRIX, int START_functie, int invoer_AANTAL_8f7753a1, int voorvoegsel, int totaal_AANTAL, boolean map_nummer) {
        if (invoer_AANTAL_8f7753a1 < totaal_AANTAL || invoer_AANTAL_8f7753a1 > 62) return;
        for (int lus_INDEX = 0; lus_INDEX < totaal_AANTAL; lus_INDEX++) if (gegevens_MATRIX[START_functie + lus_INDEX] != Opdrachtvertolker.invoerregel[voorvoegsel + lus_INDEX]) return;
        sollicitant_AANTAL++; sollicitant_tijdsduur = invoer_AANTAL_8f7753a1 + 1;
        for (int lus_INDEX = 0; lus_INDEX < invoer_AANTAL_8f7753a1; lus_INDEX++) sollicitant[lus_INDEX] = gegevens_MATRIX[START_functie + lus_INDEX]; sollicitant[invoer_AANTAL_8f7753a1] = map_nummer ? '/' : ' ';
    }
    static void Voltooid_WAARDE() {
        if (!opdrachtregel || cursor_WAARDE != Grootte) return;
        int vertrekpunt = Grootte; while (vertrekpunt > 0 && Opdrachtvertolker.invoerregel[vertrekpunt - 1] != ' ') vertrekpunt--;
        for (int lus_INDEX = vertrekpunt; lus_INDEX < Grootte; lus_INDEX++) if (Opdrachtvertolker.invoerregel[lus_INDEX] == '/' || Opdrachtvertolker.invoerregel[lus_INDEX] == '"' || Opdrachtvertolker.invoerregel[lus_INDEX] == 39 || Opdrachtvertolker.invoerregel[lus_INDEX] == '\\') return;
        sollicitant_AANTAL = 0; int invoer_AANTAL_8f7753a1 = Grootte - vertrekpunt;
        if (vertrekpunt == 0) {
            for(int lijstindex=0;lijstindex<2;lijstindex++) {
                String invoer_Lijst_f07b3200=lijstindex==0?opdrachtenlijst:Systeemopdrachten.Voltooid_Word();
                int leescursor=0;
                while(leescursor<invoer_Lijst_f07b3200.length()) {
                    int beëindigen_functie=leescursor;while(beëindigen_functie<invoer_Lijst_f07b3200.length() && invoer_Lijst_f07b3200.charAt(beëindigen_functie)!=' ')beëindigen_functie++;
                    Toevoegen_opdracht_sollicitant(invoer_Lijst_f07b3200,leescursor,beëindigen_functie,invoer_AANTAL_8f7753a1);leescursor=beëindigen_functie+1;
                }
            }
        } else {
            GeheugenBestanden.pad_START(1); GeheugenBestanden.pad_byte(0, '.'); GeheugenBestanden.normaliseren_WAARDE();
            for (int lus_INDEX = 0; lus_INDEX < GeheugenBestanden.Bestand_AANTAL; lus_INDEX++) {
                int START_functie = GeheugenBestanden.invoer_START(GeheugenBestanden.Naam, lus_INDEX * 64, GeheugenBestanden.lengteVanNaam[lus_INDEX]);
                if (START_functie >= 0) Toevoegen_sollicitant(GeheugenBestanden.Naam, lus_INDEX * 64 + START_functie, GeheugenBestanden.lengteVanNaam[lus_INDEX] - START_functie, vertrekpunt, invoer_AANTAL_8f7753a1, false);
            }
            for (int lus_INDEX = 0; lus_INDEX < 16; lus_INDEX++) {
                int START_functie = GeheugenBestanden.invoer_START(GeheugenBestanden.map_naam, lus_INDEX * 64, GeheugenBestanden.map_tijdsduur[lus_INDEX]);
                if (START_functie >= 0) Toevoegen_sollicitant(GeheugenBestanden.map_naam, lus_INDEX * 64 + START_functie, GeheugenBestanden.map_tijdsduur[lus_INDEX] - START_functie, vertrekpunt, invoer_AANTAL_8f7753a1, true);
            }
        }
        if (sollicitant_AANTAL != 1) { Bord.schrijfSerieel(7); return; }
        for (int lus_INDEX = invoer_AANTAL_8f7753a1; lus_INDEX < sollicitant_tijdsduur && Grootte < Opdrachtvertolker.invoerregel.length - 1; lus_INDEX++) {
            if (sollicitant[lus_INDEX] == ' ' && lus_INDEX != sollicitant_tijdsduur - 1) Opdrachtvertolker.invoerregel[Grootte++] = '\\';
            Opdrachtvertolker.invoerregel[Grootte++] = sollicitant[lus_INDEX];
        }
        cursor_WAARDE = Grootte; opnieuw_proberen_WAARDE();
    }
    static int leesEscapereeks() {
        int vertrekpunt = Bord.milliseconde();
        while (Bord.milliseconde() - vertrekpunt < 80) { int byte_gegevens = Bord.leesSerieel(); if (byte_gegevens >= 0) return byte_gegevens; Bord.RENDEMENT_CPU(); }
        return -1;
    }
    static void escapewaarde() {
        int eerstePositie = leesEscapereeks(); if (eerstePositie != '[' && eerstePositie != 'O') return;
        int invoer_AANTAL_8f7753a1 = 0, beëindigen_functie = -1;
        for (int lus_INDEX = 0; lus_INDEX < 12; lus_INDEX++) { int byte_gegevens = leesEscapereeks(); if (byte_gegevens < 0) return; if (byte_gegevens >= '0' && byte_gegevens <= '9') invoer_AANTAL_8f7753a1 = invoer_AANTAL_8f7753a1 * 10 + byte_gegevens - '0'; else { beëindigen_functie = byte_gegevens; break; } }
        if (beëindigen_functie == 'A') registreerBeweging(1);
        else if (beëindigen_functie == 'B') registreerBeweging(-1);
        else if (beëindigen_functie == 'C') { cursor_WAARDE = BACK_WAARDE(cursor_WAARDE); opnieuw_proberen_WAARDE(); }
        else if (beëindigen_functie == 'D') { cursor_WAARDE = voorkant_WAARDE(cursor_WAARDE); opnieuw_proberen_WAARDE(); }
        else if (beëindigen_functie == 'H' || beëindigen_functie == '~' && (invoer_AANTAL_8f7753a1 == 1 || invoer_AANTAL_8f7753a1 == 7)) { cursor_WAARDE = 0; opnieuw_proberen_WAARDE(); }
        else if (beëindigen_functie == 'F' || beëindigen_functie == '~' && (invoer_AANTAL_8f7753a1 == 4 || invoer_AANTAL_8f7753a1 == 8)) { cursor_WAARDE = Grootte; opnieuw_proberen_WAARDE(); }
        else if (beëindigen_functie == '~' && invoer_AANTAL_8f7753a1 == 3 && cursor_WAARDE < Grootte) {
            int Volgende_functie = BACK_WAARDE(cursor_WAARDE); for (int lus_INDEX = Volgende_functie; lus_INDEX < Grootte; lus_INDEX++) Opdrachtvertolker.invoerregel[lus_INDEX - Volgende_functie + cursor_WAARDE] = Opdrachtvertolker.invoerregel[lus_INDEX]; Grootte -= Volgende_functie - cursor_WAARDE; opnieuw_proberen_WAARDE();
        }
        else if (beëindigen_functie == '~' && (invoer_AANTAL_8f7753a1 == 5 || invoer_AANTAL_8f7753a1 == 6)) Bord.terminal(invoer_AANTAL_8f7753a1 == 5 ? 5 : 6);
        else if (beëindigen_functie == '~' && invoer_AANTAL_8f7753a1 == 24 && opdrachtregel) { Opdrachtvertolker.terminal(true); }
    }
    static int Lezen() {
        if (!venster_sessie.leesVervolg) { Grootte = cursor_WAARDE = Search_WAARDE = START_venster = 0; toonHorizontalePositie = false; }
        else { venster_sessie.leesVervolg = false; opnieuw_proberen_WAARDE(); } boolean overloop = false;
        while (true) {
            int byte_gegevens = Bord.leesSerieel(); if (byte_gegevens == -4096) return -3;
            if (Bord.terminal(14) != 0) opnieuw_proberen_WAARDE(); if (byte_gegevens < 0) { Bord.RENDEMENT_CPU(); continue; }
            if (byte_gegevens == 10 && Opdrachtvertolker.Vorige_lijn) { Opdrachtvertolker.Vorige_lijn = false; continue; } Opdrachtvertolker.Vorige_lijn = byte_gegevens == 13;
            if (byte_gegevens == 27) { escapewaarde(); continue; }
            if (byte_gegevens == 3) { TerminalInEnUitvoer.Schrijven("^C\n"); return -1; }
            if (byte_gegevens == 4 && Grootte == 0 && opdrachtregel) { if (Bord.terminal(2) != 0) Opdrachtvertolker.terminal(true); return -1; }
            if (byte_gegevens == 13 || byte_gegevens == 10) { TerminalInEnUitvoer.Tekens(10); if (!overloop) toevoegen_LOG(); return overloop ? -2 : Grootte; }
            if (byte_gegevens == 9 && opdrachtregel) { Voltooid_WAARDE(); continue; }
            if (byte_gegevens == 1 || byte_gegevens == 5) { cursor_WAARDE = byte_gegevens == 1 ? 0 : Grootte; opnieuw_proberen_WAARDE(); continue; }
            if (byte_gegevens == 8 || byte_gegevens == 127 || byte_gegevens == 21) {
                if (byte_gegevens == 21) { for (int lus_INDEX = cursor_WAARDE; lus_INDEX < Grootte; lus_INDEX++) Opdrachtvertolker.invoerregel[lus_INDEX - cursor_WAARDE] = Opdrachtvertolker.invoerregel[lus_INDEX]; Grootte -= cursor_WAARDE; cursor_WAARDE = 0; }
                else if (cursor_WAARDE > 0) { int vóórWijziging = voorkant_WAARDE(cursor_WAARDE); for (int lus_INDEX = cursor_WAARDE; lus_INDEX < Grootte; lus_INDEX++) Opdrachtvertolker.invoerregel[lus_INDEX - cursor_WAARDE + vóórWijziging] = Opdrachtvertolker.invoerregel[lus_INDEX]; Grootte -= cursor_WAARDE - vóórWijziging; cursor_WAARDE = vóórWijziging; }
                opnieuw_proberen_WAARDE(); continue;
            }
            if (byte_gegevens == 11) { Grootte = cursor_WAARDE; opnieuw_proberen_WAARDE(); continue; }
            if (byte_gegevens < 32 && byte_gegevens != 9) continue;
            if (Grootte == Opdrachtvertolker.invoerregel.length) { overloop = true; continue; }
            for (int lus_INDEX = Grootte; lus_INDEX > cursor_WAARDE; lus_INDEX--) Opdrachtvertolker.invoerregel[lus_INDEX] = Opdrachtvertolker.invoerregel[lus_INDEX - 1];
            Opdrachtvertolker.invoerregel[cursor_WAARDE++] = byte_gegevens; Grootte++;
            if (cursor_WAARDE == Grootte && !toonHorizontalePositie && breedtebereik(0, Grootte) <= zichtbareBreedte()) Bord.schrijfSerieel(byte_gegevens);
            else if (cursor_WAARDE == Grootte) zichtbareRegels(); else opnieuw_proberen_WAARDE();
        }
    }
}
