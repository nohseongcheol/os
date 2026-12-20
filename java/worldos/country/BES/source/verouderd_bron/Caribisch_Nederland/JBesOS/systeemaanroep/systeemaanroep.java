// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.systeemaanroep;

import Caribisch_Nederland.JBesOS.Geheugen_regio.Paginabeheer;
import Caribisch_Nederland.JBesOS.voerTaakUit.Proces_WAARDE;
import Caribisch_Nederland.JBesOS.voerTaakUit.Planner;
import Caribisch_Nederland.JBesOS.bestandssysteem.uitvoerbaar_laadprogramma;
import Caribisch_Nederland.JBesOS.bestandssysteem.bestandssysteem;
import Caribisch_Nederland.JBesOS.bestandssysteem.Bestand_info;
import Caribisch_Nederland.JBesOS.Kern.hardware_WAARDE;
import Caribisch_Nederland.JBesOS.invoer_WAARDE.invoer_Manager;
import Caribisch_Nederland.JBesOS.invoer_WAARDE.invoergebeurtenis;

/** engos POSIX 1단계 호출의 Java 관리 계층이다. */
public final class systeemaanroep {
    public static final int alleen_lezen_vlag = 0;
    public static final int Search_START = 0;
    public static final int Search_actueel = 1;
    public static final int Zoeken_invoer_beëindigen = 2;

    private final bestandssysteem bestandssysteem;
    private final Paginabeheer paginabeheer;
    private final Planner Planner;
    private final uitvoerbaar_laadprogramma laadprogramma = new uitvoerbaar_laadprogramma();
    private final hardware_WAARDE mobiel_WAARDE;
    private final invoer_Manager Invoerbeheer;

    public systeemaanroep(bestandssysteem bestandssysteem, Paginabeheer paginabeheer, Planner Planner, hardware_WAARDE mobiel_WAARDE, invoer_Manager Invoerbeheer) {
        this.bestandssysteem = bestandssysteem;
        this.paginabeheer = paginabeheer;
        this.Planner = Planner;
        this.mobiel_WAARDE = mobiel_WAARDE;
        this.Invoerbeheer = Invoerbeheer;
    }

    public int Proces_id(Proces_WAARDE actueel_Proces) {
        return actueel_Proces.id_WAARDE();
    }

    public int bovenliggend_Proces_id(Proces_WAARDE actueel_Proces) {
        return actueel_Proces.bovenliggend_id();
    }

    public int Openen(Proces_WAARDE actueel_Proces, String Naam, int vlag_WAARDE) {
        if (vlag_WAARDE != alleen_lezen_vlag) {
            return -30;
        }
        return actueel_Proces.bestandsdescriptor().Openen(Naam);
    }

    public int Lezen(Proces_WAARDE actueel_Proces, int descriptorvermelding, byte[] ontvangen_doel, int Grootte) {
        if (descriptorvermelding == 0) {
            if (Grootte <= 0 || ontvangen_doel.length == 0) {
                return 0;
            }
            invoergebeurtenis Gebeurtenis = Invoerbeheer.Volgende_gebeurtenis();
            if (Gebeurtenis == null || Gebeurtenis.soort_gebeurtenis() != invoergebeurtenis.soort_WAARDE.toets_offline) {
                return -11;
            }
            ontvangen_doel[0] = (byte) Gebeurtenis.eersteWaarde();
            return 1;
        }
        return actueel_Proces.bestandsdescriptor().Lezen(descriptorvermelding, ontvangen_doel, Grootte);
    }

    public int Schrijven(Proces_WAARDE actueel_Proces, int descriptorvermelding, byte[] gegevens, int Grootte) {
        if (descriptorvermelding != 1 && descriptorvermelding != 2) {
            return actueel_Proces.bestandsdescriptor().informatie_open(descriptorvermelding) ? -30 : -9;
        }
        if (Grootte < 0 || Grootte > gegevens.length) {
            return -22;
        }
        mobiel_WAARDE.seriëleUitvoer(new String(gegevens, 0, Grootte, java.nio.charset.StandardCharsets.UTF_8));
        return Grootte;
    }

    public int Sluiten(Proces_WAARDE actueel_Proces, int descriptorvermelding) {
        return actueel_Proces.bestandsdescriptor().Sluiten(descriptorvermelding);
    }

    public int verplaatsen_functie(Proces_WAARDE actueel_Proces, int descriptorvermelding, int afstand, int Taken_wortel) {
        return actueel_Proces.bestandsdescriptor().verplaatsen_functie(descriptorvermelding, afstand, Taken_wortel);
    }

    public int dupliceerDescriptor(Proces_WAARDE actueel_Proces, int descriptorvermelding) {
        return actueel_Proces.bestandsdescriptor().gekloondeDescriptor(descriptorvermelding, 0);
    }

    public int dupliceerDescriptorOpPositie(Proces_WAARDE actueel_Proces, int descriptorvermelding, int nieuweDescriptor) {
        return actueel_Proces.bestandsdescriptor().dupliceerOpPositie(descriptorvermelding, nieuweDescriptor);
    }

    public int isToegankelijk(String Naam, int methode_MODUS) {
        Bestand_info msinfo32_exe = bestandssysteem.msinfo32_exe(Naam);
        if (msinfo32_exe == null) {
            return -2;
        }
        if ((methode_MODUS & 1) != 0 && (msinfo32_exe.vorm_soort() & 0111) == 0) {
            return -13;
        }
        if ((methode_MODUS & 2) != 0) {
            return -30;
        }
        return 0;
    }

    public int switch_Takenlijst(String Naam) {
        return "/".equals(Naam) ? 0 : -20;
    }

    public String actueel_Takenlijst(int ontvangen_formaat_wijzigen) {
        return ontvangen_formaat_wijzigen >= 2 ? "/" : null;
    }

    public int UID() { return 0; }
    public int effectief_UID() { return 0; }
    public int GID() { return 0; }
    public int effectief_GID() { return 0; }

    public int synchroniseren_Bestand(Proces_WAARDE actueel_Proces, int descriptorvermelding) {
        return actueel_Proces.bestandsdescriptor().msinfo32_exe(descriptorvermelding) == null ? -9 : 0;
    }

    public void synchroniseerAlles() {
        // actueel_item 파일체계는 Lezen 전용이어서 밀어낼 자료가 없다.
    }

    public boolean informatie_Terminal(Proces_WAARDE actueel_Proces, int descriptorvermelding) {
        Bestand_info msinfo32_exe = actueel_Proces.bestandsdescriptor().msinfo32_exe(descriptorvermelding);
        return msinfo32_exe != null && (msinfo32_exe.vorm_soort() & 0170000) == 0020000;
    }

    public int bestandsbesturing(Proces_WAARDE actueel_Proces, int descriptorvermelding, int opdracht, int parameter_argument) {
        if (opdracht == 0) {
            return actueel_Proces.bestandsdescriptor().gekloondeDescriptor(descriptorvermelding, parameter_argument);
        }
        if (opdracht == 1) {
            return actueel_Proces.bestandsdescriptor().waardeVoorSluitenBijProgrammastart(descriptorvermelding);
        }
        if (opdracht == 2) {
            return actueel_Proces.bestandsdescriptor().stelSluitenBijProgrammastartIn(descriptorvermelding, (parameter_argument & 1) != 0);
        }
        if (opdracht == 3) {
            return actueel_Proces.bestandsdescriptor().msinfo32_exe(descriptorvermelding) == null ? -9 : alleen_lezen_vlag;
        }
        if (opdracht == 4) {
            return parameter_argument == alleen_lezen_vlag ? 0 : -30;
        }
        return -22;
    }

    public int maken_invoer(String Naam, int machtiging_WAARDE) {
        return -30;
    }

    public Bestand_info descriptorinformatie(Proces_WAARDE actueel_Proces, int descriptorvermelding) {
        return actueel_Proces.bestandsdescriptor().msinfo32_exe(descriptorvermelding);
    }

    public Systeem_Details Systeem_Details() {
        return new Systeem_Details("JBesOS", "JBesOS", "0.1", "Java managed kernel", "i386");
    }

    public Bestand_info Bestand_info(String Naam) {
        return bestandssysteem.msinfo32_exe(Naam);
    }

    public Proces_WAARDE kloon_Proces(Proces_WAARDE bovenliggend_WAARDE) {
        return Planner.kloon_WAARDE(bovenliggend_WAARDE);
    }

    public int wachtOpKindproces(Proces_WAARDE bovenliggend_WAARDE, int kind_id, boolean nietBlokkerend) {
        return Planner.wachtOpKindproces(bovenliggend_WAARDE, kind_id, nietBlokkerend);
    }

    public int app_pauze(Proces_WAARDE actueel_Proces, int nieuwEinde) {
        int Vorige_beëindigen = actueel_Proces.app_pauze();
        if (nieuwEinde == 0) {
            return Vorige_beëindigen;
        }
        if (nieuwEinde < 0x06000000 || nieuwEinde > 0x07000000) {
            return -12;
        }
        int eerstePagina = Vorige_beëindigen / Paginabeheer.paginaformaat;
        int laatstePagina = (nieuwEinde + Paginabeheer.paginaformaat - 1) / Paginabeheer.paginaformaat;
        if (nieuwEinde > Vorige_beëindigen) {
            for (int INDEX = eerstePagina; INDEX < laatstePagina; INDEX++) {
                int ADRES = INDEX * Paginabeheer.paginaformaat;
                try {
                    paginabeheer.leesByteWaarde(actueel_Proces.adresruimte(), ADRES);
                } catch (IllegalStateException fout) {
                    paginabeheer.MAP_page(actueel_Proces.adresruimte(), ADRES, true);
                }
            }
        }
        actueel_Proces.set_app_pauze(nieuwEinde);
        return nieuwEinde;
    }

    public int toename_app_pauze(Proces_WAARDE actueel_Proces, int toename_aantal) {
        int Vorige_beëindigen = actueel_Proces.app_pauze();
        int resultaat = app_pauze(actueel_Proces, Vorige_beëindigen + toename_aantal);
        return resultaat < 0 ? resultaat : Vorige_beëindigen;
    }

    public int Uitvoeren_opdracht(Proces_WAARDE actueel_Proces, byte[] uitvoerbaar_bestand) {
        return Uitvoeren_opdracht(actueel_Proces, uitvoerbaar_bestand, new String[0], new String[0]);
    }

    public int Uitvoeren_opdracht(Proces_WAARDE actueel_Proces, byte[] uitvoerbaar_bestand, String[] parameter_argument, String[] omgeving) {
        uitvoerbaar_laadprogramma.kopie kopie_WAARDE;
        try {
            kopie_WAARDE = laadprogramma.Controles(uitvoerbaar_bestand);
        } catch (IllegalArgumentException fout) {
            return -8;
        }
        if (parameter_argument == null || omgeving == null || parameter_argument.length > 16 || omgeving.length > 16) {
            return -7;
        }
        for (uitvoerbaar_laadprogramma.sectie_WAARDE sectie_WAARDE : kopie_WAARDE.sectielijst()) {
            if ((sectie_WAARDE.vlag_WAARDE() & 2) == 0 || sectie_WAARDE.Grootte() == 0) {
                continue;
            }
            int eerstePagina = sectie_WAARDE.ADRES() / Paginabeheer.paginaformaat;
            int laatstePagina = (sectie_WAARDE.ADRES() + sectie_WAARDE.Grootte() + Paginabeheer.paginaformaat - 1) / Paginabeheer.paginaformaat;
            for (int INDEX = eerstePagina; INDEX < laatstePagina; INDEX++) {
                int ADRES = INDEX * Paginabeheer.paginaformaat;
                try {
                    paginabeheer.leesByteWaarde(actueel_Proces.adresruimte(), ADRES);
                    paginabeheer.Privé_bereik_schrijven(actueel_Proces.adresruimte(), ADRES, Paginabeheer.paginaformaat);
                } catch (IllegalStateException fout) {
                    paginabeheer.MAP_page(actueel_Proces.adresruimte(), ADRES, true);
                }
            }
            for (int INDEX = 0; INDEX < sectie_WAARDE.Grootte(); INDEX++) {
                byte WAARDE = sectie_WAARDE.soort_WAARDE() == 8 ? 0 : uitvoerbaar_bestand[sectie_WAARDE.Bestand_functie() + INDEX];
                paginabeheer.schrijven_byte_WAARDE(actueel_Proces.adresruimte(), sectie_WAARDE.ADRES() + INDEX, WAARDE);
            }
        }
        actueel_Proces.set_uitvoerbewerking_context(kopie_WAARDE.START_ADRES(), parameter_argument, omgeving);
        actueel_Proces.bestandsdescriptor().sluitenBijProgrammastart();
        return 0;
    }

    public void sluiten_app(Proces_WAARDE actueel_Proces, int Status_WAARDE) {
        actueel_Proces.Einde_app(Status_WAARDE);
    }
}
