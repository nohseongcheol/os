// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** statisch_WAARDE IPv4/ARP/UDP. maximum 네 통신접속번호와 접속번호마다 한 데이터그램을 보관한다. */
public final class net_stack {
    static final int eigenAdres = 0xc0a80064; /* ip.conf:IP */
    static final int net_masker = 0xffffff00; /* ip.conf:NETMASK */
    static final int gateway_WAARDE = 0xc0a80001; /* ip.conf:GATEWAY */
    static int[] invoer_frame = new int[1536], uitvoer_frame = new int[1536];
    static int[] poorten = new int[4], OPBRENGST_tijdsduur = new int[4], OPBRENGST_ADRES = new int[4], OPBRENGST_poortnummer = new int[4];
    static int[] OPBRENGST_gegevens = new int[4096], gevondenApparaat = new int[6];
    static int teZoekenAdres = 0, gevondenAdres = 0, id_WAARDE = 0, aantalVerworpenElementen = 0;

    static int geheel_getal_16(int[] frame_INDEX, int positie) { return (frame_INDEX[positie] << 8) | frame_INDEX[positie + 1]; }
    static int geheel_getal_32(int[] frame_INDEX, int positie) { return (geheel_getal_16(frame_INDEX, positie) << 16) | geheel_getal_16(frame_INDEX, positie + 2); }
    static void schrijf16Bits(int[] frame_INDEX, int positie, int WAARDE) { frame_INDEX[positie] = (WAARDE >>> 8) & 255; frame_INDEX[positie + 1] = WAARDE & 255; }
    static void schrijf32Bits(int[] frame_INDEX, int positie, int WAARDE) { schrijf16Bits(frame_INDEX, positie, WAARDE >>> 16); schrijf16Bits(frame_INDEX, positie + 2, WAARDE); }
    static int SOM_WAARDE(int[] frame_INDEX, int starten, int tijdsduur_WAARDE, int WAARDE) {
        for (int INDEX = 0; INDEX < tijdsduur_WAARDE; INDEX += 2)
            WAARDE += (frame_INDEX[starten + INDEX] << 8) | (INDEX + 1 < tijdsduur_WAARDE ? frame_INDEX[starten + INDEX + 1] : 0);
        while ((WAARDE >>> 16) != 0) WAARDE = (WAARDE & 65535) + (WAARDE >>> 16);
        return WAARDE;
    }
    static int controlesomVanPseudokop(int vertrekwaarde, int aankomstwaarde, int tijdsduur_WAARDE) {
        return (vertrekwaarde >>> 16) + (vertrekwaarde & 65535) + (aankomstwaarde >>> 16) + (aankomstwaarde & 65535) + 17 + tijdsduur_WAARDE;
    }

    static void Verscherpt_Proces() {
        for (int INDEX = 0; INDEX < 4; INDEX++) {
            poorten[INDEX] = 0; OPBRENGST_tijdsduur[INDEX] = -1; OPBRENGST_ADRES[INDEX] = 0; OPBRENGST_poortnummer[INDEX] = 0;
        }
        for (int INDEX = 0; INDEX < 64; INDEX++) if (net_stuurprogramma.ontvangen(invoer_frame) == 0) break;
    }
    static int INDEX(int greep_WAARDE) { return greep_WAARDE >= 3 && greep_WAARDE < 7 && poorten[greep_WAARDE - 3] != 0 ? greep_WAARDE - 3 : -1; }
    static int Openen(int poortnummer) {
        if (net_stuurprogramma.basisadresVanIO == 0) return -19;
        if (poortnummer < 0 || poortnummer > 65535) return -22;
        if (poortnummer != 0) for (int INDEX = 0; INDEX < 4; INDEX++) if (poorten[INDEX] == poortnummer) return -98;
        for (int INDEX = 0; INDEX < 4; INDEX++) if (poorten[INDEX] == 0) {
            if (poortnummer == 0) {
                poortnummer = 49152;
                boolean overlapt = true;
                while (overlapt) {
                    overlapt = false;
                    for (int voorkant_WAARDE = 0; voorkant_WAARDE < 4; voorkant_WAARDE++) if (poorten[voorkant_WAARDE] == poortnummer) overlapt = true;
                    if (overlapt) poortnummer++;
                }
            }
            poorten[INDEX] = poortnummer; OPBRENGST_tijdsduur[INDEX] = -1;
            return INDEX + 3;
        }
        return -24;
    }
    static int Sluiten(int greep_WAARDE) {
        int sleuf_invoer = INDEX(greep_WAARDE);
        if (sleuf_invoer < 0) return -9;
        poorten[sleuf_invoer] = 0; OPBRENGST_tijdsduur[sleuf_invoer] = -1;
        return 0;
    }
    static int peer_ADRES(int greep_WAARDE) { int sleuf_invoer = INDEX(greep_WAARDE); return sleuf_invoer < 0 ? -9 : OPBRENGST_ADRES[sleuf_invoer]; }
    static int peer_poortnummer(int greep_WAARDE) { int sleuf_invoer = INDEX(greep_WAARDE); return sleuf_invoer < 0 ? -9 : OPBRENGST_poortnummer[sleuf_invoer]; }

    static void buitensteKop(int soort_WAARDE, boolean broadcast_WAARDE) {
        for (int INDEX = 0; INDEX < 6; INDEX++) {
            uitvoer_frame[INDEX] = broadcast_WAARDE ? 255 : gevondenApparaat[INDEX];
            uitvoer_frame[6 + INDEX] = net_stuurprogramma.mobiel_ADRES[INDEX];
        }
        schrijf16Bits(uitvoer_frame, 12, soort_WAARDE);
    }
    static void aanvraag_ADRES(int doel_WAARDE) {
        buitensteKop(0x0806, true);
        schrijf16Bits(uitvoer_frame, 14, 1); schrijf16Bits(uitvoer_frame, 16, 0x0800);
        uitvoer_frame[18] = 6; uitvoer_frame[19] = 4; schrijf16Bits(uitvoer_frame, 20, 1);
        for (int INDEX = 0; INDEX < 6; INDEX++) {
            uitvoer_frame[22 + INDEX] = net_stuurprogramma.mobiel_ADRES[INDEX]; uitvoer_frame[32 + INDEX] = 0;
        }
        schrijf32Bits(uitvoer_frame, 28, eigenAdres); schrijf32Bits(uitvoer_frame, 38, doel_WAARDE);
        net_stuurprogramma.e_mailen(uitvoer_frame, 42);
    }
    static void Proces_ADRES(int tijdsduur_WAARDE) {
        if (tijdsduur_WAARDE < 42 || geheel_getal_16(invoer_frame, 14) != 1 || geheel_getal_16(invoer_frame, 16) != 0x0800
            || invoer_frame[18] != 6 || invoer_frame[19] != 4 || geheel_getal_32(invoer_frame, 38) != eigenAdres) { aantalVerworpenElementen++; return; }
        int soort_WAARDE = geheel_getal_16(invoer_frame, 20), peer_WAARDE = geheel_getal_32(invoer_frame, 28);
        if (soort_WAARDE == 2 && peer_WAARDE == teZoekenAdres) {
            for (int INDEX = 0; INDEX < 6; INDEX++) {
                if (invoer_frame[6 + INDEX] != invoer_frame[22 + INDEX] || invoer_frame[32 + INDEX] != net_stuurprogramma.mobiel_ADRES[INDEX]) return;
            }
            for (int INDEX = 0; INDEX < 6; INDEX++) gevondenApparaat[INDEX] = invoer_frame[22 + INDEX];
            gevondenAdres = peer_WAARDE;
        } else if (soort_WAARDE == 1) {
            buitensteKop(0x0806, false);
            schrijf16Bits(uitvoer_frame, 14, 1); schrijf16Bits(uitvoer_frame, 16, 0x0800);
            uitvoer_frame[18] = 6; uitvoer_frame[19] = 4; schrijf16Bits(uitvoer_frame, 20, 2);
            for (int INDEX = 0; INDEX < 6; INDEX++) {
                uitvoer_frame[INDEX] = invoer_frame[22 + INDEX]; uitvoer_frame[32 + INDEX] = invoer_frame[22 + INDEX];
                uitvoer_frame[22 + INDEX] = net_stuurprogramma.mobiel_ADRES[INDEX];
            }
            schrijf32Bits(uitvoer_frame, 28, eigenAdres); schrijf32Bits(uitvoer_frame, 38, peer_WAARDE);
            net_stuurprogramma.e_mailen(uitvoer_frame, 42);
        }
    }

    static void Proces_frame(int tijdsduur_WAARDE) {
        if (tijdsduur_WAARDE < 14 || tijdsduur_WAARDE > invoer_frame.length) { aantalVerworpenElementen++; return; }
        boolean zelfverwijzing = true, broadcast_WAARDE = true;
        for (int INDEX = 0; INDEX < 6; INDEX++) {
            if (invoer_frame[INDEX] != net_stuurprogramma.mobiel_ADRES[INDEX]) zelfverwijzing = false;
            if (invoer_frame[INDEX] != 255) broadcast_WAARDE = false;
        }
        if (!zelfverwijzing && !broadcast_WAARDE) return;
        if (geheel_getal_16(invoer_frame, 12) == 0x0806) { Proces_ADRES(tijdsduur_WAARDE); return; }
        if (geheel_getal_16(invoer_frame, 12) != 0x0800) return;
        if (tijdsduur_WAARDE < 34 || (invoer_frame[14] >>> 4) != 4) { aantalVerworpenElementen++; return; }
        int header_tijdsduur = (invoer_frame[14] & 15) * 4, totaal_tijdsduur = geheel_getal_16(invoer_frame, 16);
        if (header_tijdsduur < 20 || header_tijdsduur > 60 || totaal_tijdsduur < header_tijdsduur + 8 || totaal_tijdsduur > tijdsduur_WAARDE - 14
            || (geheel_getal_16(invoer_frame, 20) & 0x3fff) != 0 || invoer_frame[23] != 17
            || geheel_getal_32(invoer_frame, 30) != eigenAdres || SOM_WAARDE(invoer_frame, 14, header_tijdsduur, 0) != 65535) { aantalVerworpenElementen++; return; }
        int starten = 14 + header_tijdsduur, gegevens_tijdsduur = geheel_getal_16(invoer_frame, starten + 4);
        if (gegevens_tijdsduur < 8 || gegevens_tijdsduur != totaal_tijdsduur - header_tijdsduur || gegevens_tijdsduur > 1032) { aantalVerworpenElementen++; return; }
        int vertrekwaarde = geheel_getal_32(invoer_frame, 26);
        if (geheel_getal_16(invoer_frame, starten + 6) != 0 && SOM_WAARDE(invoer_frame, starten, gegevens_tijdsduur, controlesomVanPseudokop(vertrekwaarde, eigenAdres, gegevens_tijdsduur)) != 65535) {
            aantalVerworpenElementen++; return;
        }
        int doel_WAARDE = geheel_getal_16(invoer_frame, starten + 2);
        for (int sleuf_invoer = 0; sleuf_invoer < 4; sleuf_invoer++) if (poorten[sleuf_invoer] != 0 && poorten[sleuf_invoer] == doel_WAARDE) {
            if (OPBRENGST_tijdsduur[sleuf_invoer] >= 0) { aantalVerworpenElementen++; return; }
            OPBRENGST_tijdsduur[sleuf_invoer] = gegevens_tijdsduur - 8; OPBRENGST_ADRES[sleuf_invoer] = vertrekwaarde; OPBRENGST_poortnummer[sleuf_invoer] = geheel_getal_16(invoer_frame, starten);
            for (int INDEX = 0; INDEX < gegevens_tijdsduur - 8; INDEX++) OPBRENGST_gegevens[sleuf_invoer * 1024 + INDEX] = invoer_frame[starten + 8 + INDEX];
            return;
        }
    }

    static void bevestigen() {
        for (int INDEX = 0; INDEX < 16; INDEX++) {
            int tijdsduur_WAARDE = net_stuurprogramma.ontvangen(invoer_frame);
            if (tijdsduur_WAARDE == 0) return;
            Proces_frame(tijdsduur_WAARDE);
        }
    }
    static int Zoeken_ADRES(int ADRES) {
        if (ADRES == 0 || ADRES == -1 || (ADRES >>> 28) >= 14 || (ADRES >>> 24) == 127 || ADRES == eigenAdres) return -101;
        int Volgende_item = (ADRES & net_masker) == (eigenAdres & net_masker) ? ADRES : gateway_WAARDE;
        if (Volgende_item == gevondenAdres) return 0;
        teZoekenAdres = Volgende_item;
        int starten = mobiel_WAARDE.milliseconde(), Volgende_aanvraag = starten;
        while (mobiel_WAARDE.milliseconde() - starten < 1000) {
            if (mobiel_WAARDE.milliseconde() - Volgende_aanvraag >= 0) { aanvraag_ADRES(Volgende_item); Volgende_aanvraag += 300; }
            bevestigen();
            if (gevondenAdres == Volgende_item) return 0;
            mobiel_WAARDE.staTijdKortAf();
        }
        return -110;
    }
    static int e_mailen(int greep_WAARDE, int ADRES, int poortnummer, int[] gegevens, int tijdsduur_WAARDE) {
        int sleuf_invoer = INDEX(greep_WAARDE);
        if (sleuf_invoer < 0) return -9;
        if (net_stuurprogramma.basisadresVanIO == 0) return -19;
        if (poortnummer < 1 || poortnummer > 65535 || tijdsduur_WAARDE < 0 || tijdsduur_WAARDE > 1024) return -22;
        int resultaat = Zoeken_ADRES(ADRES);
        if (resultaat < 0) return resultaat;
        buitensteKop(0x0800, false);
        uitvoer_frame[14] = 0x45; uitvoer_frame[15] = 0; schrijf16Bits(uitvoer_frame, 16, 28 + tijdsduur_WAARDE);
        schrijf16Bits(uitvoer_frame, 18, id_WAARDE++); schrijf16Bits(uitvoer_frame, 20, 0x4000);
        uitvoer_frame[22] = 64; uitvoer_frame[23] = 17; schrijf16Bits(uitvoer_frame, 24, 0);
        schrijf32Bits(uitvoer_frame, 26, eigenAdres); schrijf32Bits(uitvoer_frame, 30, ADRES);
        schrijf16Bits(uitvoer_frame, 24, ~SOM_WAARDE(uitvoer_frame, 14, 20, 0));
        schrijf16Bits(uitvoer_frame, 34, poorten[sleuf_invoer]); schrijf16Bits(uitvoer_frame, 36, poortnummer);
        schrijf16Bits(uitvoer_frame, 38, tijdsduur_WAARDE + 8); schrijf16Bits(uitvoer_frame, 40, 0);
        for (int INDEX = 0; INDEX < tijdsduur_WAARDE; INDEX++) uitvoer_frame[42 + INDEX] = gegevens[INDEX] & 255;
        int controlesom = (~SOM_WAARDE(uitvoer_frame, 34, tijdsduur_WAARDE + 8, controlesomVanPseudokop(eigenAdres, ADRES, tijdsduur_WAARDE + 8))) & 65535;
        schrijf16Bits(uitvoer_frame, 40, controlesom == 0 ? 65535 : controlesom);
        resultaat = net_stuurprogramma.e_mailen(uitvoer_frame, tijdsduur_WAARDE + 42);
        return resultaat < 0 ? resultaat : tijdsduur_WAARDE;
    }
    static int ontvangen(int greep_WAARDE, int[] gegevens, int capaciteit_WAARDE, int limietwaarde) {
        int sleuf_invoer = INDEX(greep_WAARDE);
        if (sleuf_invoer < 0) return -9;
        int starten = mobiel_WAARDE.milliseconde();
        while (true) {
            bevestigen();
            int tijdsduur_WAARDE = OPBRENGST_tijdsduur[sleuf_invoer];
            if (tijdsduur_WAARDE >= 0) {
                OPBRENGST_tijdsduur[sleuf_invoer] = -1;
                if (tijdsduur_WAARDE > capaciteit_WAARDE) return -90;
                for (int INDEX = 0; INDEX < tijdsduur_WAARDE; INDEX++) gegevens[INDEX] = OPBRENGST_gegevens[sleuf_invoer * 1024 + INDEX];
                return tijdsduur_WAARDE;
            }
            if (limietwaarde == 0) return -11;
            if (mobiel_WAARDE.milliseconde() - starten >= limietwaarde) return -110;
            mobiel_WAARDE.staTijdKortAf();
        }
    }
    static void Status_WAARDE() {
        sms_Terminal.Schrijven(net_stuurprogramma.basisadresVanIO == 0 ? "NET unavailable (RTL8139 required)\n" : "NET RTL8139 192.168.0.100/24 gateway 192.168.0.1 UDP\n");
        sms_Terminal.Schrijven("TX: "); sms_Terminal.schrijven_nummer(net_stuurprogramma.verzendaantal);
        sms_Terminal.Schrijven(" RX: "); sms_Terminal.schrijven_nummer(net_stuurprogramma.ontvangen_AANTAL);
        sms_Terminal.Schrijven(" DROP: "); sms_Terminal.schrijven_nummer(aantalVerworpenElementen);
        sms_Terminal.Schrijven("\n");
    }
}
