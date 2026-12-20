// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** int 0x80 게이트가 호출한다. 모든 gebruikersruimte wijzer/길이는 toegang_invoer 전에 검사한다. */
public final class systeemaanroep {
    static int[] tijdelijkeBuffer = new int[1024];

    static int MATRIX_tijdsduur(int ADRES) {
        if (!uitvoerbewerking_Manager.clip(ADRES, 4)) return -14;
        int tijdsduur_WAARDE = uitvoerbewerking_Manager.nummer(ADRES);
        if (tijdsduur_WAARDE < 0 || tijdsduur_WAARDE > (uitvoerbewerking_Manager.gebruiker_beëindigen - ADRES - 4) / 4) return -14;
        return tijdsduur_WAARDE;
    }

    public static int Proces_WAARDE_invoer(int INDEX, int eersteOperand, int SECONDE_operand, int derdeOperand, int vierdeOperand, int vijfdeOperand) {
        if (INDEX == 30) return Bestandsdescriptorbeheer.open_Bestand(eersteOperand, SECONDE_operand, derdeOperand);
        if (INDEX == 31) return Bestandsdescriptorbeheer.leesBestand(eersteOperand, SECONDE_operand, derdeOperand);
        if (INDEX == 32) return Bestandsdescriptorbeheer.schrijven_Bestand(eersteOperand, SECONDE_operand, derdeOperand);
        if (INDEX == 33) return Bestandsdescriptorbeheer.Sluiten_Bestand(eersteOperand);
        if (INDEX == 34) return Bestandsdescriptorbeheer.zoeken_Bestand(eersteOperand, SECONDE_operand, derdeOperand);
        if (INDEX == 35) return Bestandsdescriptorbeheer.dupliceerDescriptor(eersteOperand, 0, false, 0);
        if (INDEX == 36) return Bestandsdescriptorbeheer.dupliceerDescriptor(eersteOperand, SECONDE_operand, true, 0);
        if (INDEX == 37) return Bestandsdescriptorbeheer.leesBestandsstatus(eersteOperand, SECONDE_operand);
        if (INDEX == 38) return Bestandsdescriptorbeheer.verwijderen_Bestand_invoer_naam(eersteOperand);
        if (INDEX == 39) return Bestandsdescriptorbeheer.set_Bestand_tijdsduur(eersteOperand, SECONDE_operand);
        if (INDEX == 40) return Bestandsdescriptorbeheer.besturingsdescriptor(eersteOperand, SECONDE_operand, derdeOperand);
        if (INDEX == 41) return Bestandsdescriptorbeheer.maken_eindpunt(eersteOperand, SECONDE_operand, derdeOperand);
        if (INDEX == 42) return Bestandsdescriptorbeheer.BIND_ADRES(eersteOperand, SECONDE_operand, derdeOperand);
        if (INDEX == 43) return Bestandsdescriptorbeheer.e_mailen_datagram_gegevens(eersteOperand, SECONDE_operand, derdeOperand, vierdeOperand, vijfdeOperand);
        if (INDEX == 44) return Bestandsdescriptorbeheer.ontvangen_datagram_gegevens(eersteOperand, SECONDE_operand, derdeOperand, vierdeOperand, vijfdeOperand);
        if (INDEX == 45) return Bestandsdescriptorbeheer.leesSocketadres(eersteOperand, SECONDE_operand, derdeOperand);
        if (INDEX == 46) return Bestandsdescriptorbeheer.set_ontvangen_TIMEOUT(eersteOperand, SECONDE_operand);
        if (INDEX == 47) {
            int descriptorwaarde = Bestandsdescriptorbeheer.zoekDescriptor(eersteOperand);
            if (descriptorwaarde < 0) return -9;
            if (Bestandsdescriptorbeheer.soort_WAARDE[descriptorwaarde] != 2) return -22;
            return behoudBestand.synchroniseren();
        }
        if (INDEX == 1) {
            int tijdsduur_WAARDE = MATRIX_tijdsduur(eersteOperand);
            if (tijdsduur_WAARDE < 0) return tijdsduur_WAARDE;
            if (tijdsduur_WAARDE > 4096) return -90;
            for (int teken_WAARDE = 0; teken_WAARDE < tijdsduur_WAARDE; teken_WAARDE++) sms_Terminal.Tekens(uitvoerbewerking_Manager.nummer(eersteOperand + 4 + teken_WAARDE * 4) & 65535);
            return tijdsduur_WAARDE;
        }
        if (INDEX == 2) return uitvoerbewerking_Manager.argument_AANTAL;
        if (INDEX == 3) return eersteOperand >= 0 && eersteOperand < uitvoerbewerking_Manager.argument_AANTAL ? uitvoerbewerking_Manager.argument_ADRES[eersteOperand] : 0;
        if (INDEX == 10) return net_stack.Openen(eersteOperand);
        if (INDEX == 11) {
            int tijdsduur_WAARDE = MATRIX_tijdsduur(vierdeOperand);
            if (tijdsduur_WAARDE < 0) return tijdsduur_WAARDE;
            if (vijfdeOperand < 0 || vijfdeOperand > tijdsduur_WAARDE || vijfdeOperand > 1024) return -90;
            for (int positie = 0; positie < vijfdeOperand; positie++) tijdelijkeBuffer[positie] = uitvoerbewerking_Manager.nummer(vierdeOperand + 4 + positie * 4) & 255;
            return net_stack.e_mailen(eersteOperand, SECONDE_operand, derdeOperand, tijdelijkeBuffer, vijfdeOperand);
        }
        if (INDEX == 12) {
            int tijdsduur_WAARDE = MATRIX_tijdsduur(SECONDE_operand);
            if (tijdsduur_WAARDE < 0) return tijdsduur_WAARDE;
            if (derdeOperand < 0 || derdeOperand > 2000) return -22;
            int resultaat = net_stack.ontvangen(eersteOperand, tijdelijkeBuffer, tijdsduur_WAARDE < 1024 ? tijdsduur_WAARDE : 1024, derdeOperand);
            if (resultaat >= 0) for (int positie = 0; positie < resultaat; positie++) uitvoerbewerking_Manager.schrijven_nummer(SECONDE_operand + 4 + positie * 4, tijdelijkeBuffer[positie]);
            return resultaat;
        }
        if (INDEX == 13) return net_stack.Sluiten(eersteOperand);
        if (INDEX == 14) return net_stack.eigenAdres;
        if (INDEX == 15) return net_stack.peer_ADRES(eersteOperand);
        if (INDEX == 16) return net_stack.peer_poortnummer(eersteOperand);
        if (INDEX == 22) {
            if (eersteOperand < 0 || eersteOperand > 65535) return -22;
            sms_Terminal.Tekens(eersteOperand); return 1;
        }
        if (INDEX == 20 || INDEX == 21) {
            int naam_formaat_wijzigen = MATRIX_tijdsduur(eersteOperand), gegevens_formaat_wijzigen = MATRIX_tijdsduur(SECONDE_operand);
            if (naam_formaat_wijzigen < 0 || gegevens_formaat_wijzigen < 0) return -14;
            if (naam_formaat_wijzigen < 1 || naam_formaat_wijzigen > 64) return -22;
            int tijdsduur_WAARDE = 0;
            while (tijdsduur_WAARDE < naam_formaat_wijzigen && uitvoerbewerking_Manager.nummer(eersteOperand + 4 + tijdsduur_WAARDE * 4) != 0) {
                Geheugen_bestandssysteem.Naam[tijdsduur_WAARDE] = uitvoerbewerking_Manager.nummer(eersteOperand + 4 + tijdsduur_WAARDE * 4);
                tijdsduur_WAARDE++;
            }
            if (!Geheugen_bestandssysteem.cheque_naam(Geheugen_bestandssysteem.Naam, tijdsduur_WAARDE)) return -22;
            if (INDEX == 20) {
                int bestand = Geheugen_bestandssysteem.Zoeken_invoer(Geheugen_bestandssysteem.Naam, tijdsduur_WAARDE);
                if (bestand < 0) return bestand;
                int Grootte = Geheugen_bestandssysteem.formaat_wijzigen_Lijst[bestand];
                if (Grootte > gegevens_formaat_wijzigen) return -90;
                int ADRES = mobiel_WAARDE.Bestand_Geheugen() + bestand * Geheugen_bestandssysteem.maximaleGrootte;
                for (int nummer = 0; nummer < Grootte; nummer++) uitvoerbewerking_Manager.schrijven_nummer(SECONDE_operand + 4 + nummer * 4, mobiel_WAARDE.leesGeheugen(ADRES + nummer));
                return Grootte;
            }
            if (derdeOperand < 0 || derdeOperand > gegevens_formaat_wijzigen) return -22;
            if (derdeOperand > Geheugen_bestandssysteem.maximaleGrootte) return -90;
            for (int nummer = 0; nummer < derdeOperand; nummer++) Geheugen_bestandssysteem.Bewerk_WAARDE[nummer] = uitvoerbewerking_Manager.nummer(SECONDE_operand + 4 + nummer * 4) & 255;
            return Geheugen_bestandssysteem.Store_WAARDE(Geheugen_bestandssysteem.Naam, tijdsduur_WAARDE, Geheugen_bestandssysteem.Bewerk_WAARDE, derdeOperand);
        }
        return -38;
    }
}
