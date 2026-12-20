// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.tests;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import Caribisch_Nederland.JBesOS.Geheugen_regio.Geheugen_Manager;
import Caribisch_Nederland.JBesOS.Geheugen_regio.Paginabeheer;
import Caribisch_Nederland.JBesOS.invoer_WAARDE.invoergebeurtenis;
import Caribisch_Nederland.JBesOS.voerTaakUit.Proces_WAARDE;
import Caribisch_Nederland.JBesOS.systeemaanroep.systeemaanroep;
import Caribisch_Nederland.JBesOS.bestandssysteem.uitvoerbaar_laadprogramma;
import Caribisch_Nederland.JBesOS.Kern.Kern;
import Caribisch_Nederland.JBesOS.host.host_hardware;
import Caribisch_Nederland.JBesOS.IRQ.IRQ_Manager;
import Caribisch_Nederland.JBesOS.descriptorvermelding.GlobaleDescriptortabel;
import Caribisch_Nederland.JBesOS.opslagapparaat.ATAInterface;
import Caribisch_Nederland.JBesOS.mobiel_WAARDE.accessoire_bus_Manager;
import Caribisch_Nederland.JBesOS.net_stack.net_Hulpprogramma_s;
import Caribisch_Nederland.JBesOS.net_stack.netwerklaag;
import Caribisch_Nederland.JBesOS.mobiel_WAARDE.Klok;
import Caribisch_Nederland.JBesOS.descriptorvermelding.taak_Status_segment;
import Caribisch_Nederland.JBesOS.scherm.teken_weergeven;
import Caribisch_Nederland.JBesOS.bestandssysteem.primaire_partitie_tabel;

public final class testAlles {
    private static int doorgeven_AANTAL;

    private testAlles() {
    }

    public static void main(String[] parameter_argument) {
        host_hardware mobiel_WAARDE = new host_hardware();
        Kern kernel_WAARDE = new Kern(mobiel_WAARDE);
        kernel_WAARDE.starten();

        test_Geheugen(kernel_WAARDE);
        testPaginabeheer(kernel_WAARDE);
        testBestandenEnProcessen(kernel_WAARDE);
        testELF(kernel_WAARDE);
        test_invoer(kernel_WAARDE);
        test_hardware(mobiel_WAARDE);
        testOnderbrekingenEnDescriptoren();
        test_Opslag_EN_Netwerken();
        test_scherm_EN_Klok();

        System.out.println("JBesOS tests doorgeven_WAARDE: " + doorgeven_AANTAL);
    }

    private static void test_Geheugen(Kern kernel_WAARDE) {
        Geheugen_Manager Manager_WAARDE = kernel_WAARDE.Geheugen_regio();
        int eersteAdres = Manager_WAARDE.reserveerUitgelijndGeheugen(100, 64);
        bevestigen((eersteAdres & 63) == 0, "uitlijnen_WAARDE toewijzen_Opslag");
        Manager_WAARDE.schrijven_byte_WAARDE(eersteAdres, (byte) 0x5a);
        bevestigen(Manager_WAARDE.leesByteWaarde(eersteAdres) == (byte) 0x5a, "물리 Geheugen_regio 읽고 Schrijven");
        int vóórGebruik = Manager_WAARDE.gebruikteGrootte();
        Manager_WAARDE.versie_Opslag(eersteAdres);
        bevestigen(Manager_WAARDE.gebruikteGrootte() < vóórGebruik, "Geheugen_regio versie_Opslag");
    }

    private static void testPaginabeheer(Kern kernel_WAARDE) {
        Paginabeheer Manager_WAARDE = kernel_WAARDE.paginabeheer();
        Paginabeheer.adresruimte bovenliggend_Space = Manager_WAARDE.nieuweAdresruimte();
        Manager_WAARDE.MAP_page(bovenliggend_Space, 0x1000, true);
        Manager_WAARDE.schrijven_byte_WAARDE(bovenliggend_Space, 0x1010, (byte) 7);
        Paginabeheer.adresruimte kind_Space = Manager_WAARDE.kloon_kopiëren_bij_schrijven(bovenliggend_Space);
        Manager_WAARDE.schrijven_byte_WAARDE(kind_Space, 0x1010, (byte) 9);
        bevestigen(Manager_WAARDE.leesByteWaarde(bovenliggend_Space, 0x1010) == 7, "Schrijven 시 kopiëren_WAARDE bovenliggend_WAARDE 격리");
        bevestigen(Manager_WAARDE.leesByteWaarde(kind_Space, 0x1010) == 9, "Schrijven 시 kopiëren_WAARDE kind_WAARDE Schrijven");
    }

    private static void testBestandenEnProcessen(Kern kernel_WAARDE) {
        byte[] Inhoud_WAARDE = "안녕하세요".getBytes(StandardCharsets.UTF_8);
        kernel_WAARDE.bestandssysteem().toevoegen_Bestand("tests", Inhoud_WAARDE);
        Proces_WAARDE bovenliggend_WAARDE = kernel_WAARDE.eersteProces();
        systeemaanroep roepAan = kernel_WAARDE.systeemaanroep();
        int descriptorvermelding = roepAan.Openen(bovenliggend_WAARDE, "/tests", systeemaanroep.alleen_lezen_vlag);
        bevestigen(descriptorvermelding >= 3, "bestand Openen");

        byte[] ontvangen_doel = new byte[Inhoud_WAARDE.length];
        bevestigen(roepAan.Lezen(bovenliggend_WAARDE, descriptorvermelding, ontvangen_doel, ontvangen_doel.length) == Inhoud_WAARDE.length, "bestand Lezen");
        bevestigen(Arrays.equals(Inhoud_WAARDE, ontvangen_doel), "bestand Inhoud_WAARDE");
        bevestigen(roepAan.verplaatsen_functie(bovenliggend_WAARDE, descriptorvermelding, 0, systeemaanroep.Search_START) == 0, "bestand positie verplaatsen_WAARDE_83b651b8");

        int gekloondeDescriptor = roepAan.dupliceerDescriptor(bovenliggend_WAARDE, descriptorvermelding);
        bevestigen(gekloondeDescriptor >= 0, "descriptorvermelding kloon_WAARDE");
        Proces_WAARDE kind_WAARDE = roepAan.kloon_Proces(bovenliggend_WAARDE);
        bevestigen(kind_WAARDE.id_WAARDE() != bovenliggend_WAARDE.id_WAARDE(), "Proces_WAARDE id_WAARDE 분리");
        bevestigen(kind_WAARDE.bovenliggend_id() == bovenliggend_WAARDE.id_WAARDE(), "bovenliggend_WAARDE Proces_WAARDE id_WAARDE");
        bevestigen(roepAan.Sluiten(kind_WAARDE, descriptorvermelding) == 0 && bovenliggend_WAARDE.bestandsdescriptor().informatie_open(descriptorvermelding), "kind_WAARDE Sluiten 격리");

        int Vorige_beëindigen = roepAan.toename_app_pauze(bovenliggend_WAARDE, 8192);
        bevestigen(Vorige_beëindigen == 0x06000000, "app_f5044b9b einde 늘리기");
        bevestigen(bovenliggend_WAARDE.app_pauze() == 0x06002000, "app_f5044b9b einde 반영");
        bevestigen(kind_WAARDE.app_pauze() == 0x06000000, "과정별 app_f5044b9b einde 격리");

        kind_WAARDE.Einde_app(7);
        bevestigen(roepAan.wachtOpKindproces(bovenliggend_WAARDE, kind_WAARDE.id_WAARDE(), false) == (7 << 8), "kind_WAARDE Einde_app wachtTotGereed");
        bevestigen(roepAan.isToegankelijk("tests", 1) == -13, "Uitvoeren_opdracht machtiging_WAARDE weigeren_WAARDE");
        bevestigen(roepAan.UID() == 0 && roepAan.GID() == 0, "사용자와 무리 id_WAARDE");
        bevestigen("/".equals(roepAan.actueel_Takenlijst(2)) && roepAan.switch_Takenlijst("/") == 0, "actueel_item voerTaakUit invoer_Lijst_f07b3200");
        bevestigen(roepAan.informatie_Terminal(bovenliggend_WAARDE, 1), "표준 tekstuitvoer TerminalInEnUitvoer");
        bevestigen("JBesOS".equals(roepAan.Systeem_Details().Systeem_naam()), "besturingssysteem_WAARDE msinfo32_exe");
    }

    private static void testELF(Kern kernel_WAARDE) {
        byte[] gegevens = new byte[92];
        gegevens[0] = 0x7f;
        gegevens[1] = 'E';
        gegevens[2] = 'L';
        gegevens[3] = 'F';
        gegevens[4] = 1;
        gegevens[5] = 1;
        schrijven_geheel_getal_WAARDE(gegevens, 24, 0x04001000);
        schrijven_geheel_getal_WAARDE(gegevens, 32, 52);
        schrijfKortGeheelGetal(gegevens, 46, 40);
        schrijfKortGeheelGetal(gegevens, 48, 1);
        schrijven_geheel_getal_WAARDE(gegevens, 56, 8);
        schrijven_geheel_getal_WAARDE(gegevens, 60, 2);
        schrijven_geheel_getal_WAARDE(gegevens, 64, 0x04002000);
        schrijven_geheel_getal_WAARDE(gegevens, 72, 64);

        uitvoerbaar_laadprogramma.kopie kopie_WAARDE = new uitvoerbaar_laadprogramma().Controles(gegevens);
        bevestigen(kopie_WAARDE.START_ADRES() == 0x04001000, "ELF starten ADRES");
        bevestigen(kopie_WAARDE.sectielijst().size() == 1 && kopie_WAARDE.sectielijst().get(0).soort_WAARDE() == 8, "ELF 빈 gegevens sectie_WAARDE");
        int descriptorvermelding = kernel_WAARDE.systeemaanroep().Openen(kernel_WAARDE.eersteProces(), "tests", systeemaanroep.alleen_lezen_vlag);
        bevestigen(kernel_WAARDE.systeemaanroep().bestandsbesturing(kernel_WAARDE.eersteProces(), descriptorvermelding, 2, 1) == 0, "Uitvoeren_opdracht 시 Sluiten Instellingen");
        bevestigen(kernel_WAARDE.systeemaanroep().Uitvoeren_opdracht(kernel_WAARDE.eersteProces(), gegevens, new String[] {"tests", "값"}, new String[] {"Taal=Nederlands"}) == 0, "ELF Uitvoeren_opdracht kopie_WAARDE 적재");
        bevestigen(kernel_WAARDE.eersteProces().uitvoerbewerking_START_ADRES() == 0x04001000, "Uitvoeren_opdracht starten ADRES 반영");
        bevestigen(kernel_WAARDE.eersteProces().uitvoerbewerking_argument().length == 2 && kernel_WAARDE.eersteProces().omgeving_WAARDE().length == 1, "Uitvoeren_opdracht 인자와 omgeving");
        bevestigen(!kernel_WAARDE.eersteProces().bestandsdescriptor().informatie_open(descriptorvermelding), "Uitvoeren_opdracht 시 descriptorvermelding Sluiten");
        bevestigen(kernel_WAARDE.paginabeheer().leesByteWaarde(kernel_WAARDE.eersteProces().adresruimte(), 0x04002000) == 0, "빈 gegevens sectie_WAARDE nul_operand initialiseren");
    }

    private static void test_invoer(Kern kernel_WAARDE) {
        kernel_WAARDE.Invoerbeheer().toets_offline('가');
        kernel_WAARDE.Invoerbeheer().muisbeweging(3, -2);
        invoergebeurtenis eersteGebeurtenis = kernel_WAARDE.Invoerbeheer().Volgende_gebeurtenis();
        invoergebeurtenis SECONDE_gebeurtenis = kernel_WAARDE.Invoerbeheer().Volgende_gebeurtenis();
        bevestigen(eersteGebeurtenis.soort_gebeurtenis() == invoergebeurtenis.soort_WAARDE.toets_offline, "자판 Gebeurtenis");
        bevestigen(SECONDE_gebeurtenis.eersteWaarde() == 3 && SECONDE_gebeurtenis.SECONDE_WAARDE() == -2, "쥐 verplaatsen_WAARDE_83b651b8 Gebeurtenis");
    }

    private static void test_hardware(host_hardware mobiel_WAARDE) {
        mobiel_WAARDE.schrijven_poort_byte(0x3f8, 0xab);
        bevestigen(mobiel_WAARDE.leesPoortbyte(0x3f8) == 0xab, "hardware_poort I_O grens_WAARDE");
        bevestigen(mobiel_WAARDE.serieelLogboek().contains("JBesOS"), "seriëleWaarde LOG_RECORD");
    }

    private static void testOnderbrekingenEnDescriptoren() {
        IRQ_Manager Manager_WAARDE = new IRQ_Manager();
        Manager_WAARDE.register_invoer(0x21, Opslag_ADRES -> Opslag_ADRES + 4);
        Manager_WAARDE.inschakelen();
        bevestigen(Manager_WAARDE.verdelen_WAARDE(0x21, 100) == 104, "IRQ verdelen_WAARDE");
        Manager_WAARDE.deactiveren();
        bevestigen(Manager_WAARDE.verdelen_WAARDE(0x21, 100) == 100, "IRQ deactiveren");

        GlobaleDescriptortabel descriptortabel = new GlobaleDescriptortabel();
        descriptortabel.set_standaardwaarde();
        bevestigen(descriptortabel.fragmentenlijst().size() == 5, "전역 descriptortabel");
        taak_Status_segment taak_Status = new taak_Status_segment();
        taak_Status.stelBevoorrechteStapelIn(0x10, 0x800000);
        bevestigen(taak_Status.stack_nul_blok() == 0x10 && taak_Status.stack_nul_ADRES() == 0x800000, "voerTaakUit Status_WAARDE sectie_WAARDE");
    }

    private static void test_Opslag_EN_Netwerken() {
        ATAInterface opslagapparaat = new ATAInterface(4, false);
        byte[] teSchrijvenGegevens = new byte[ATAInterface.sectie_formaat_wijzigen];
        byte[] leesGegevenswaarde = new byte[ATAInterface.sectie_formaat_wijzigen];
        teSchrijvenGegevens[17] = 42;
        opslagapparaat.Schrijven(2, teSchrijvenGegevens);
        opslagapparaat.Lezen(2, leesGegevenswaarde);
        bevestigen(leesGegevenswaarde[17] == 42, "ATA sectie_WAARDE 읽고 Schrijven");

        accessoire_bus_Manager accessoire = new accessoire_bus_Manager();
        accessoire.gevondenWaarde(new accessoire_bus_Manager.mobiel_WAARDE(0x1022, 0x2000, 0xc000, 11));
        bevestigen(accessoire.Zoeken_invoer(0x1022, 0x2000) != null, "주변 mobiel_WAARDE Zoeken_invoer");

        byte[] Ethernet_frame = new byte[34];
        Ethernet_frame[12] = 0x08;
        Ethernet_frame[13] = 0x00;
        Ethernet_frame[14] = 0x45;
        bevestigen(net_Hulpprogramma_s.Ethernet_HOOFDLETTERS_protocol(Ethernet_frame) == 0x0800, "이더넷 상위 contractwaarde");
        bevestigen(net_Hulpprogramma_s.informatie_FPA_4_protocol(Ethernet_frame, 14), "상호통신망규약 4판");
        bevestigen(net_Hulpprogramma_s.mesh_controlesom(new byte[] {0, 0}, 0, 2) == 0xffff, "인터넷 controlesom");

        byte[] eersteSectie = new byte[512];
        eersteSectie[510] = 0x55;
        eersteSectie[511] = (byte) 0xaa;
        eersteSectie[450] = 0x0b;
        schrijven_geheel_getal_WAARDE(eersteSectie, 454, 63);
        schrijven_geheel_getal_WAARDE(eersteSectie, 458, 1024);
        bevestigen(new primaire_partitie_tabel().Lezen(eersteSectie).size() == 1, "standaardwaarde 분할 영역표");

        netwerklaag laag_WAARDE = new netwerklaag();
        int[] OPBRENGST_AANTAL = new int[1];
        laag_WAARDE.register_gebruiker_gegevens_les(7, (gegevens, starten, tijdsduur_WAARDE) -> OPBRENGST_AANTAL[0]++);
        byte[] frame_INDEX = new byte[14 + 20 + 8];
        frame_INDEX[12] = 0x08;
        frame_INDEX[13] = 0x00;
        frame_INDEX[14] = 0x45;
        frame_INDEX[16] = 0;
        frame_INDEX[17] = 28;
        frame_INDEX[23] = 17;
        frame_INDEX[36] = 0;
        frame_INDEX[37] = 7;
        bevestigen(laag_WAARDE.ontvangen_Ethernet(frame_INDEX) && OPBRENGST_AANTAL[0] == 1, "gebruikersruimte gegevens les_WAARDE_7c611f50 verdelen_WAARDE");
    }

    private static void test_scherm_EN_Klok() {
        teken_weergeven scherm = new teken_weergeven();
        scherm.tekstuitvoer("가나\n다");
        bevestigen(scherm.Tekens(0, 0) == '가' && scherm.Tekens(0, 1) == '다', "Tekens scherm tekstuitvoer");
        Klok Klok = new Klok(100);
        for (int INDEX = 0; INDEX < 10; INDEX++) {
            Klok.tik_WAARDE();
        }
        bevestigen(Klok.verstrekenMilliseconden() == 100, "Klok tik_WAARDE CONVERTEREN_WAARDE");
    }

    private static void schrijven_geheel_getal_WAARDE(byte[] gegevens, int positie, int WAARDE) {
        gegevens[positie] = (byte) WAARDE;
        gegevens[positie + 1] = (byte) (WAARDE >>> 8);
        gegevens[positie + 2] = (byte) (WAARDE >>> 16);
        gegevens[positie + 3] = (byte) (WAARDE >>> 24);
    }

    private static void schrijfKortGeheelGetal(byte[] gegevens, int positie, int WAARDE) {
        gegevens[positie] = (byte) WAARDE;
        gegevens[positie + 1] = (byte) (WAARDE >>> 8);
    }

    private static void bevestigen(boolean toestand, String Naam) {
        if (!toestand) {
            throw new AssertionError("fout_WAARDE: " + Naam);
        }
        doorgeven_AANTAL++;
        System.out.println("doorgeven_WAARDE: " + Naam);
    }
}
