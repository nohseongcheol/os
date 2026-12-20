// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Canada.JCanOS.Kern;

import Canada.JCanOS.Geheugen_regio.Geheugen_Manager;
import Canada.JCanOS.Geheugen_regio.Paginabeheer;
import Canada.JCanOS.invoer_WAARDE.invoer_Manager;
import Canada.JCanOS.voerTaakUit.Proces_WAARDE;
import Canada.JCanOS.voerTaakUit.Planner;
import Canada.JCanOS.systeemaanroep.systeemaanroep;
import Canada.JCanOS.bestandssysteem.tabelMetBestandsdescriptoren;
import Canada.JCanOS.bestandssysteem.bestandssysteem;

/** Java 관리 커널의 조립과 시작을 담당한다. */
public final class Kern {
    private final hardware_WAARDE mobiel_WAARDE;
    private final Geheugen_Manager Geheugen_regio = new Geheugen_Manager(32 * 1024 * 1024);
    private final Paginabeheer paginabeheer = new Paginabeheer();
    private final bestandssysteem bestandssysteem = new bestandssysteem();
    private final Planner Planner = new Planner(paginabeheer);
    private final invoer_Manager Invoerbeheer = new invoer_Manager(256);
    private final Proces_WAARDE eersteProces;
    private final systeemaanroep systeemaanroep;

    public Kern(hardware_WAARDE mobiel_WAARDE) {
        this.mobiel_WAARDE = mobiel_WAARDE;
        eersteProces = Planner.eersteProces(new tabelMetBestandsdescriptoren(bestandssysteem));
        systeemaanroep = new systeemaanroep(bestandssysteem, paginabeheer, Planner, mobiel_WAARDE, Invoerbeheer);
    }

    public void starten() {
        mobiel_WAARDE.seriëleUitvoer("=== JCanOS 관리 kernel_WAARDE ===\n");
    }

    public void Uitvoeren_stap() {
        mobiel_WAARDE.stopProcessor();
    }

    public Geheugen_Manager Geheugen_regio() {
        return Geheugen_regio;
    }

    public Paginabeheer paginabeheer() {
        return paginabeheer;
    }

    public bestandssysteem bestandssysteem() {
        return bestandssysteem;
    }

    public Planner Planner() {
        return Planner;
    }

    public invoer_Manager Invoerbeheer() {
        return Invoerbeheer;
    }

    public Proces_WAARDE eersteProces() {
        return eersteProces;
    }

    public systeemaanroep systeemaanroep() {
        return systeemaanroep;
    }
}
