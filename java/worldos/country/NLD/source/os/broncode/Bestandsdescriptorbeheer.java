// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 gebruikersruimte 과정의 파일서술자와 열린 bestand 기술을 분리한다. roepAan 번호는 POSIX ABI 문서에 기록한다. */
public final class Bestandsdescriptorbeheer {
    static final int descriptorgrens = 32;
    static final int lezen_schrijven_vlag = 2, maken_invoer = 64, maakExclusiefAan = 128, wissen_Inhoud = 512;
    static final int voegVervolgToe = 1024, wachtNiet = 2048, sluitenBijProgrammastart = 524288;
    static int[] open_greep = new int[descriptorgrens], stelDescriptorIn = new int[descriptorgrens];
    static int[] soort_WAARDE = new int[descriptorgrens], doel = new int[descriptorgrens];
    static int[] Bestand_functie = new int[descriptorgrens], open_Instellingen = new int[descriptorgrens], verwijzen_AANTAL = new int[descriptorgrens];
    static int[] net_greep = new int[descriptorgrens], ontvangTimeOutInMilliseconden = new int[descriptorgrens];
    static int[] pad_naam = new int[64], transfer_gegevens = new int[1024];

    static int zoekDescriptor(int bestandsdescriptor) {
        if (bestandsdescriptor < 0 || bestandsdescriptor >= descriptorgrens) return -9;
        return open_greep[bestandsdescriptor] - 1;
    }
    static int legeDescriptor(int starten) {
        for (int INDEX = starten; INDEX < descriptorgrens; INDEX++) if (open_greep[INDEX] == 0) return INDEX;
        return -24;
    }
    static int leeg_greep() {
        for (int INDEX = 0; INDEX < descriptorgrens; INDEX++) if (verwijzen_AANTAL[INDEX] == 0) return INDEX;
        return -24;
    }
    static int Verbinden(int descriptorvermelding, int descriptorwaarde, int Bestand_soort, int Bestand_doel, int Instellingen) {
        open_greep[descriptorvermelding] = descriptorwaarde + 1; stelDescriptorIn[descriptorvermelding] = (Instellingen & sluitenBijProgrammastart) != 0 ? 1 : 0;
        soort_WAARDE[descriptorwaarde] = Bestand_soort; doel[descriptorwaarde] = Bestand_doel; verwijzen_AANTAL[descriptorwaarde] = 1;
        open_Instellingen[descriptorwaarde] = Instellingen & (3 | voegVervolgToe | wachtNiet); Bestand_functie[descriptorwaarde] = 0;
        net_greep[descriptorwaarde] = 0; ontvangTimeOutInMilliseconden[descriptorwaarde] = 0;
        return descriptorvermelding;
    }
    static void START_Proces() {
        Verscherpt_Proces();
        for (int INDEX = 0; INDEX < 3; INDEX++) Verbinden(INDEX, INDEX, 1, INDEX, INDEX == 0 ? 0 : 1);
    }
    static void Verscherpt_Proces() {
        for (int INDEX = 0; INDEX < descriptorgrens; INDEX++) if (open_greep[INDEX] != 0) Sluiten_Bestand(INDEX);
    }
    static int Sluiten_Bestand(int descriptorvermelding) {
        int descriptorwaarde = zoekDescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return -9;
        open_greep[descriptorvermelding] = 0; stelDescriptorIn[descriptorvermelding] = 0;
        verwijzen_AANTAL[descriptorwaarde]--;
        if (verwijzen_AANTAL[descriptorwaarde] == 0) {
            if (soort_WAARDE[descriptorwaarde] == 2) Geheugen_bestandssysteem.open_AANTAL[doel[descriptorwaarde]]--;
            if (soort_WAARDE[descriptorwaarde] == 3 && net_greep[descriptorwaarde] != 0) net_stack.Sluiten(net_greep[descriptorwaarde]);
            soort_WAARDE[descriptorwaarde] = 0;
        }
        return 0;
    }
    // C 경로는 NUL einde byte_WAARDE 문자열이다. 루트의 한 이름만 지원한다.
    static int leesPad(int ADRES) {
        if (!uitvoerbewerking_Manager.clip(ADRES, 1)) return -14;
        int positie = mobiel_WAARDE.leesGeheugen(ADRES) == '/' ? 1 : 0;
        for (int tijdsduur_WAARDE = 0; tijdsduur_WAARDE < 64; tijdsduur_WAARDE++) {
            if (!uitvoerbewerking_Manager.clip(ADRES + positie + tijdsduur_WAARDE, 1)) return -14;
            int WAARDE = mobiel_WAARDE.leesGeheugen(ADRES + positie + tijdsduur_WAARDE);
            pad_naam[tijdsduur_WAARDE] = WAARDE;
            if (WAARDE == 0) return tijdsduur_WAARDE == 0 ? -2 : (Geheugen_bestandssysteem.cheque_naam(pad_naam, tijdsduur_WAARDE) ? tijdsduur_WAARDE : -22);
            if (WAARDE == '/') return -20;
        }
        return -36;
    }
    static int open_Bestand(int naam_ADRES, int Instellingen, int toekenning_machtiging) {
        int tijdsduur_WAARDE = leesPad(naam_ADRES);
        if (tijdsduur_WAARDE < 0) return tijdsduur_WAARDE;
        if ((Instellingen & ~(3 | maken_invoer | maakExclusiefAan | wissen_Inhoud | voegVervolgToe | wachtNiet | sluitenBijProgrammastart)) != 0) return -95;
        if ((Instellingen & 3) == 3 || ((Instellingen & wissen_Inhoud) != 0 && (Instellingen & 3) == 0)) return -22;
        int bestand = Geheugen_bestandssysteem.Zoeken_invoer(pad_naam, tijdsduur_WAARDE);
        if (bestand >= 0 && (Instellingen & (maken_invoer | maakExclusiefAan)) == (maken_invoer | maakExclusiefAan)) return -17;
        if (bestand == -2 && (Instellingen & maken_invoer) == 0) return -2;
        int descriptorvermelding = legeDescriptor(0), descriptorwaarde = leeg_greep();
        if (descriptorvermelding < 0 || descriptorwaarde < 0) return -24;
        if (bestand == -2) {
            int resultaat = Geheugen_bestandssysteem.Store_WAARDE(pad_naam, tijdsduur_WAARDE, pad_naam, 0);
            if (resultaat < 0) return resultaat;
            bestand = Geheugen_bestandssysteem.Zoeken_invoer(pad_naam, tijdsduur_WAARDE);
            Geheugen_bestandssysteem.verleendeRechten[bestand] = toekenning_machtiging & 511;
        }
        if (bestand < 0) return bestand;
        if ((Instellingen & wissen_Inhoud) != 0) Geheugen_bestandssysteem.formaat_wijzigen_Lijst[bestand] = 0;
        Geheugen_bestandssysteem.open_AANTAL[bestand]++;
        return Verbinden(descriptorvermelding, descriptorwaarde, 2, bestand, Instellingen);
    }
    static int leesBestand(int descriptorvermelding, int gegevens_ADRES, int tijdsduur_WAARDE) {
        int descriptorwaarde = zoekDescriptor(descriptorvermelding);
        if (descriptorwaarde < 0 || (open_Instellingen[descriptorwaarde] & 3) == 1) return -9;
        if (tijdsduur_WAARDE < 0) return -22;
        if (tijdsduur_WAARDE == 0) return 0;
        if (!uitvoerbewerking_Manager.clip(gegevens_ADRES, tijdsduur_WAARDE)) return -14;
        if (soort_WAARDE[descriptorwaarde] == 3) return ontvangen_datagram_gegevens(descriptorvermelding, gegevens_ADRES, tijdsduur_WAARDE, 0, 0);
        if (soort_WAARDE[descriptorwaarde] == 1) {
            int OPBRENGST_AANTAL = 0;
            while (OPBRENGST_AANTAL < tijdsduur_WAARDE) {
                int WAARDE = sms_Terminal.leesSerieel();
                if (WAARDE < 0) WAARDE = toetsenbord.Lezen();
                if (WAARDE < 0) {
                    if (OPBRENGST_AANTAL > 0) return OPBRENGST_AANTAL;
                    if ((open_Instellingen[descriptorwaarde] & wachtNiet) != 0) return -11;
                    if (mobiel_WAARDE.resterendeGebruikersmilliseconden() <= 10) return -11;
                    net_stack.bevestigen(); mobiel_WAARDE.staTijdKortAf();
                } else {
                    mobiel_WAARDE.schrijven_Geheugen(gegevens_ADRES + OPBRENGST_AANTAL, WAARDE); OPBRENGST_AANTAL++;
                }
            }
            return OPBRENGST_AANTAL;
        }
        int bestand = doel[descriptorwaarde], positie = Bestand_functie[descriptorwaarde];
        if (positie >= Geheugen_bestandssysteem.formaat_wijzigen_Lijst[bestand]) return 0;
        if (tijdsduur_WAARDE > Geheugen_bestandssysteem.formaat_wijzigen_Lijst[bestand] - positie) tijdsduur_WAARDE = Geheugen_bestandssysteem.formaat_wijzigen_Lijst[bestand] - positie;
        int oorspronkelijkAdres = mobiel_WAARDE.Bestand_Geheugen() + bestand * Geheugen_bestandssysteem.maximaleGrootte + positie;
        for (int INDEX = 0; INDEX < tijdsduur_WAARDE; INDEX++) mobiel_WAARDE.schrijven_Geheugen(gegevens_ADRES + INDEX, mobiel_WAARDE.leesGeheugen(oorspronkelijkAdres + INDEX));
        Bestand_functie[descriptorwaarde] += tijdsduur_WAARDE;
        return tijdsduur_WAARDE;
    }
    static int schrijven_Bestand(int descriptorvermelding, int gegevens_ADRES, int tijdsduur_WAARDE) {
        int descriptorwaarde = zoekDescriptor(descriptorvermelding);
        if (descriptorwaarde < 0 || (open_Instellingen[descriptorwaarde] & 3) == 0) return -9;
        if (tijdsduur_WAARDE < 0) return -22;
        if (tijdsduur_WAARDE == 0) return 0;
        if (!uitvoerbewerking_Manager.clip(gegevens_ADRES, tijdsduur_WAARDE)) return -14;
        if (soort_WAARDE[descriptorwaarde] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 doel_WAARDE 주소가 필요하다.
        if (soort_WAARDE[descriptorwaarde] == 1) {
            if (tijdsduur_WAARDE > 16384) tijdsduur_WAARDE = 16384;
            for (int INDEX = 0; INDEX < tijdsduur_WAARDE; INDEX++) {
                int WAARDE = mobiel_WAARDE.leesGeheugen(gegevens_ADRES + INDEX);
                sms_Terminal.seriëleByte(WAARDE); sms_Terminal.scherm_teken(WAARDE);
            }
            return tijdsduur_WAARDE;
        }
        int bestand = doel[descriptorwaarde], Grootte = Geheugen_bestandssysteem.formaat_wijzigen_Lijst[bestand];
        int positie = (open_Instellingen[descriptorwaarde] & voegVervolgToe) != 0 ? Grootte : Bestand_functie[descriptorwaarde];
        if (positie >= Geheugen_bestandssysteem.maximaleGrootte) return -27;
        if (tijdsduur_WAARDE > Geheugen_bestandssysteem.maximaleGrootte - positie) tijdsduur_WAARDE = Geheugen_bestandssysteem.maximaleGrootte - positie;
        int doel_ADRES_08bbd577 = mobiel_WAARDE.Bestand_Geheugen() + bestand * Geheugen_bestandssysteem.maximaleGrootte;
        for (int INDEX = Grootte; INDEX < positie; INDEX++) mobiel_WAARDE.schrijven_Geheugen(doel_ADRES_08bbd577 + INDEX, 0);
        for (int INDEX = 0; INDEX < tijdsduur_WAARDE; INDEX++) mobiel_WAARDE.schrijven_Geheugen(doel_ADRES_08bbd577 + positie + INDEX, mobiel_WAARDE.leesGeheugen(gegevens_ADRES + INDEX));
        Bestand_functie[descriptorwaarde] = positie + tijdsduur_WAARDE;
        if (positie + tijdsduur_WAARDE > Grootte) Geheugen_bestandssysteem.formaat_wijzigen_Lijst[bestand] = positie + tijdsduur_WAARDE;
        return tijdsduur_WAARDE;
    }
    static int zoeken_Bestand(int descriptorvermelding, int VERSCHUIVING_WAARDE, int Taken_wortel) {
        int descriptorwaarde = zoekDescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return -9;
        if (soort_WAARDE[descriptorwaarde] != 2) return -29;
        if (Taken_wortel < 0 || Taken_wortel > 2) return -22;
        int Achtergrond_WAARDE = Taken_wortel == 0 ? 0 : (Taken_wortel == 1 ? Bestand_functie[descriptorwaarde] : Geheugen_bestandssysteem.formaat_wijzigen_Lijst[doel[descriptorwaarde]]);
        if (VERSCHUIVING_WAARDE > 0 && Achtergrond_WAARDE > 2147483647 - VERSCHUIVING_WAARDE) return -75;
        if (VERSCHUIVING_WAARDE < 0 && VERSCHUIVING_WAARDE < -Achtergrond_WAARDE) return -22;
        Bestand_functie[descriptorwaarde] = Achtergrond_WAARDE + VERSCHUIVING_WAARDE;
        return Bestand_functie[descriptorwaarde];
    }
    static int dupliceerDescriptor(int descriptorvermelding, int nieuweDescriptor, boolean Toewijzen_WAARDE, int Instellingen) {
        int descriptorwaarde = zoekDescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return -9;
        if (nieuweDescriptor < 0 || nieuweDescriptor >= descriptorgrens) return Toewijzen_WAARDE ? -9 : -22;
        if (Toewijzen_WAARDE && descriptorvermelding == nieuweDescriptor) return nieuweDescriptor;
        if (Toewijzen_WAARDE) { if (open_greep[nieuweDescriptor] != 0) Sluiten_Bestand(nieuweDescriptor); }
        else { nieuweDescriptor = legeDescriptor(nieuweDescriptor); if (nieuweDescriptor < 0) return nieuweDescriptor; }
        open_greep[nieuweDescriptor] = descriptorwaarde + 1; stelDescriptorIn[nieuweDescriptor] = Instellingen; verwijzen_AANTAL[descriptorwaarde]++;
        return nieuweDescriptor;
    }
    static int verwijderen_Bestand_invoer_naam(int naam_ADRES) {
        int tijdsduur_WAARDE = leesPad(naam_ADRES);
        if (tijdsduur_WAARDE < 0) return tijdsduur_WAARDE;
        int bestand = Geheugen_bestandssysteem.Zoeken_invoer(pad_naam, tijdsduur_WAARDE);
        if (bestand < 0) return bestand;
        Geheugen_bestandssysteem.namenlijst[bestand * 64] = 0;
        return 0;
    }
    static int set_Bestand_tijdsduur(int descriptorvermelding, int tijdsduur_WAARDE) {
        int descriptorwaarde = zoekDescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return -9;
        if (soort_WAARDE[descriptorwaarde] != 2 || (open_Instellingen[descriptorwaarde] & 3) == 0 || tijdsduur_WAARDE < 0) return -22;
        if (tijdsduur_WAARDE > Geheugen_bestandssysteem.maximaleGrootte) return -27;
        int bestand = doel[descriptorwaarde], ADRES = mobiel_WAARDE.Bestand_Geheugen() + bestand * Geheugen_bestandssysteem.maximaleGrootte;
        for (int INDEX = Geheugen_bestandssysteem.formaat_wijzigen_Lijst[bestand]; INDEX < tijdsduur_WAARDE; INDEX++) mobiel_WAARDE.schrijven_Geheugen(ADRES + INDEX, 0);
        Geheugen_bestandssysteem.formaat_wijzigen_Lijst[bestand] = tijdsduur_WAARDE;
        return 0;
    }
    static int leesBestandsstatus(int descriptorvermelding, int ADRES) {
        int descriptorwaarde = zoekDescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return -9;
        if (!uitvoerbewerking_Manager.clip(ADRES, 48)) return -14;
        for (int INDEX = 0; INDEX < 12; INDEX++) uitvoerbewerking_Manager.schrijven_nummer(ADRES + INDEX * 4, 0);
        int bestand = doel[descriptorwaarde], Grootte = soort_WAARDE[descriptorwaarde] == 2 ? Geheugen_bestandssysteem.formaat_wijzigen_Lijst[bestand] : 0;
        int toekenning_machtiging = soort_WAARDE[descriptorwaarde] == 2 ? Geheugen_bestandssysteem.verleendeRechten[bestand] : 438;
        uitvoerbewerking_Manager.schrijven_nummer(ADRES, 1);
        uitvoerbewerking_Manager.schrijven_nummer(ADRES + 4, soort_WAARDE[descriptorwaarde] == 2 ? bestand + 1 : 100 + descriptorwaarde);
        uitvoerbewerking_Manager.schrijven_nummer(ADRES + 8, (soort_WAARDE[descriptorwaarde] == 2 ? 32768 : (soort_WAARDE[descriptorwaarde] == 1 ? 8192 : 49152)) | toekenning_machtiging);
        uitvoerbewerking_Manager.schrijven_nummer(ADRES + 12, soort_WAARDE[descriptorwaarde] == 2 && Geheugen_bestandssysteem.namenlijst[bestand * 64] == 0 ? 0 : 1);
        uitvoerbewerking_Manager.schrijven_nummer(ADRES + 28, Grootte); uitvoerbewerking_Manager.schrijven_nummer(ADRES + 32, 512);
        uitvoerbewerking_Manager.schrijven_nummer(ADRES + 36, (Grootte + 511) / 512);
        return 0;
    }
    static int besturingsdescriptor(int descriptorvermelding, int opdracht, int WAARDE) {
        int descriptorwaarde = zoekDescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return -9;
        if (opdracht == 0 || opdracht == 1030) return dupliceerDescriptor(descriptorvermelding, WAARDE, false, opdracht == 1030 ? 1 : 0);
        if (opdracht == 1) return stelDescriptorIn[descriptorvermelding];
        if (opdracht == 2) { if ((WAARDE & ~1) != 0) return -22; stelDescriptorIn[descriptorvermelding] = WAARDE; return 0; }
        if (opdracht == 3) return open_Instellingen[descriptorwaarde];
        if (opdracht == 4) {
            if ((WAARDE & ~(3 | voegVervolgToe | wachtNiet)) != 0) return -95;
            open_Instellingen[descriptorwaarde] = (open_Instellingen[descriptorwaarde] & 3) | (WAARDE & (voegVervolgToe | wachtNiet)); return 0;
        }
        return -95;
    }
    static int maken_eindpunt(int adresseringsschema, int net_soort, int taak_nummer) {
        if (adresseringsschema != 2) return -97;
        if (net_soort != 2) return -93;
        if (taak_nummer != 0 && taak_nummer != 17) return -93;
        int descriptorvermelding = legeDescriptor(0), descriptorwaarde = leeg_greep();
        if (descriptorvermelding < 0 || descriptorwaarde < 0) return -24;
        return Verbinden(descriptorvermelding, descriptorwaarde, 3, 0, lezen_schrijven_vlag);
    }
    static int eindpuntdescriptor(int descriptorvermelding) {
        int descriptorwaarde = zoekDescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return -9;
        return soort_WAARDE[descriptorwaarde] == 3 ? descriptorwaarde : -88;
    }
    static int ADRES_32(int ADRES) {
        return mobiel_WAARDE.leesGeheugen(ADRES) << 24 | mobiel_WAARDE.leesGeheugen(ADRES + 1) << 16
            | mobiel_WAARDE.leesGeheugen(ADRES + 2) << 8 | mobiel_WAARDE.leesGeheugen(ADRES + 3);
    }
    static int cheque_ADRES(int ADRES, int tijdsduur_WAARDE) {
        if (tijdsduur_WAARDE < 16) return -22;
        if (!uitvoerbewerking_Manager.clip(ADRES, 16)) return -14;
        return uitvoerbewerking_Manager.korteGeheleWaarde(ADRES) == 2 ? 0 : -97;
    }
    static int BIND_ADRES(int descriptorvermelding, int ADRES, int tijdsduur_WAARDE) {
        int descriptorwaarde = eindpuntdescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return descriptorwaarde;
        int resultaat = cheque_ADRES(ADRES, tijdsduur_WAARDE);
        if (resultaat < 0) return resultaat;
        if (net_greep[descriptorwaarde] != 0) return -22;
        int netwerk_id = ADRES_32(ADRES + 4);
        if (netwerk_id != 0 && netwerk_id != net_stack.eigenAdres) return -99;
        int poortnummer = mobiel_WAARDE.leesGeheugen(ADRES + 2) << 8 | mobiel_WAARDE.leesGeheugen(ADRES + 3);
        resultaat = net_stack.Openen(poortnummer);
        if (resultaat < 0) return resultaat;
        net_greep[descriptorwaarde] = resultaat; doel[descriptorwaarde] = netwerk_id;
        return 0;
    }
    static int Auto_BIND(int descriptorwaarde) {
        if (net_greep[descriptorwaarde] != 0) return 0;
        int resultaat = net_stack.Openen(0);
        if (resultaat < 0) return resultaat;
        net_greep[descriptorwaarde] = resultaat;
        return 0;
    }
    // sendto/recvfrom의 laatsteElement 두 인자는 8바이트 aanvraag 구조체로 전달한다.
    static int e_mailen_datagram_gegevens(int descriptorvermelding, int gegevens_ADRES, int tijdsduur_WAARDE, int Instellingen, int aangevraagd_ADRES) {
        int descriptorwaarde = eindpuntdescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return descriptorwaarde;
        if (Instellingen != 0) return -95;
        if (tijdsduur_WAARDE < 0 || tijdsduur_WAARDE > 1024) return -90;
        if (tijdsduur_WAARDE != 0 && !uitvoerbewerking_Manager.clip(gegevens_ADRES, tijdsduur_WAARDE)) return -14;
        if (!uitvoerbewerking_Manager.clip(aangevraagd_ADRES, 8)) return -14;
        int ADRES = uitvoerbewerking_Manager.nummer(aangevraagd_ADRES);
        int resultaat = cheque_ADRES(ADRES, uitvoerbewerking_Manager.nummer(aangevraagd_ADRES + 4));
        if (resultaat < 0) return resultaat;
        int poortnummer = mobiel_WAARDE.leesGeheugen(ADRES + 2) << 8 | mobiel_WAARDE.leesGeheugen(ADRES + 3);
        if (poortnummer == 0) return -22;
        resultaat = Auto_BIND(descriptorwaarde);
        if (resultaat < 0) return resultaat;
        for (int INDEX = 0; INDEX < tijdsduur_WAARDE; INDEX++) transfer_gegevens[INDEX] = mobiel_WAARDE.leesGeheugen(gegevens_ADRES + INDEX);
        return net_stack.e_mailen(net_greep[descriptorwaarde], ADRES_32(ADRES + 4), poortnummer, transfer_gegevens, tijdsduur_WAARDE);
    }
    static void schrijven_ADRES(int ADRES, int tijdsduur_WAARDE, int netwerk_id, int poortnummer) {
        for (int INDEX = 0; INDEX < tijdsduur_WAARDE && INDEX < 16; INDEX++) {
            int WAARDE = 0;
            if (INDEX == 0) WAARDE = 2;
            if (INDEX == 2) WAARDE = poortnummer >>> 8;
            if (INDEX == 3) WAARDE = poortnummer;
            if (INDEX >= 4 && INDEX < 8) WAARDE = netwerk_id >>> (56 - INDEX * 8);
            mobiel_WAARDE.schrijven_Geheugen(ADRES + INDEX, WAARDE & 255);
        }
    }
    static int ontvangen_datagram_gegevens(int descriptorvermelding, int gegevens_ADRES, int tijdsduur_WAARDE, int Instellingen, int aangevraagd_ADRES) {
        int descriptorwaarde = eindpuntdescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return descriptorwaarde;
        if ((Instellingen & ~64) != 0) return -95;
        if (tijdsduur_WAARDE < 0) return -22;
        if (tijdsduur_WAARDE != 0 && !uitvoerbewerking_Manager.clip(gegevens_ADRES, tijdsduur_WAARDE)) return -14;
        int ADRES = 0, ADRES_tijdsduur_ADRES = 0, ADRES_tijdsduur = 0;
        if (aangevraagd_ADRES != 0) {
            if (!uitvoerbewerking_Manager.clip(aangevraagd_ADRES, 8)) return -14;
            ADRES = uitvoerbewerking_Manager.nummer(aangevraagd_ADRES); ADRES_tijdsduur_ADRES = uitvoerbewerking_Manager.nummer(aangevraagd_ADRES + 4);
            if (ADRES != 0) {
                if (!uitvoerbewerking_Manager.clip(ADRES_tijdsduur_ADRES, 4)) return -14;
                ADRES_tijdsduur = uitvoerbewerking_Manager.nummer(ADRES_tijdsduur_ADRES);
                if (ADRES_tijdsduur < 0) return -22;
                if (!uitvoerbewerking_Manager.clip(ADRES, ADRES_tijdsduur < 16 ? ADRES_tijdsduur : 16)) return -14;
            }
        }
        int resultaat = Auto_BIND(descriptorwaarde);
        if (resultaat < 0) return resultaat;
        int starten = mobiel_WAARDE.milliseconde();
        while (true) {
            resultaat = net_stack.ontvangen(net_greep[descriptorwaarde], transfer_gegevens, 1024, 0);
            if (resultaat != -11) break;
            if ((Instellingen & 64) != 0 || (open_Instellingen[descriptorwaarde] & wachtNiet) != 0) return -11;
            if (ontvangTimeOutInMilliseconden[descriptorwaarde] > 0 && mobiel_WAARDE.milliseconde() - starten >= ontvangTimeOutInMilliseconden[descriptorwaarde]) return -11;
            if (mobiel_WAARDE.resterendeGebruikersmilliseconden() <= 10) return -11;
            mobiel_WAARDE.staTijdKortAf();
        }
        if (resultaat < 0) return resultaat;
        if (resultaat > tijdsduur_WAARDE) resultaat = tijdsduur_WAARDE;
        for (int INDEX = 0; INDEX < resultaat; INDEX++) mobiel_WAARDE.schrijven_Geheugen(gegevens_ADRES + INDEX, transfer_gegevens[INDEX]);
        if (ADRES != 0) {
            schrijven_ADRES(ADRES, ADRES_tijdsduur, net_stack.peer_ADRES(net_greep[descriptorwaarde]), net_stack.peer_poortnummer(net_greep[descriptorwaarde]));
            uitvoerbewerking_Manager.schrijven_nummer(ADRES_tijdsduur_ADRES, 16);
        }
        return resultaat;
    }
    static int leesSocketadres(int descriptorvermelding, int ADRES, int tijdsduur_ADRES) {
        int descriptorwaarde = eindpuntdescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return descriptorwaarde;
        if (!uitvoerbewerking_Manager.clip(tijdsduur_ADRES, 4)) return -14;
        int tijdsduur_WAARDE = uitvoerbewerking_Manager.nummer(tijdsduur_ADRES);
        if (tijdsduur_WAARDE < 0) return -22;
        if (!uitvoerbewerking_Manager.clip(ADRES, tijdsduur_WAARDE < 16 ? tijdsduur_WAARDE : 16)) return -14;
        int sleuf_invoer = net_stack.INDEX(net_greep[descriptorwaarde]);
        schrijven_ADRES(ADRES, tijdsduur_WAARDE, doel[descriptorwaarde], sleuf_invoer < 0 ? 0 : net_stack.poorten[sleuf_invoer]);
        uitvoerbewerking_Manager.schrijven_nummer(tijdsduur_ADRES, 16);
        return 0;
    }
    static int set_ontvangen_TIMEOUT(int descriptorvermelding, int milliseconde) {
        int descriptorwaarde = eindpuntdescriptor(descriptorvermelding);
        if (descriptorwaarde < 0) return descriptorwaarde;
        if (milliseconde < 0 || milliseconde > 2000) return -22;
        ontvangTimeOutInMilliseconden[descriptorwaarde] = milliseconde;
        return 0;
    }
}
