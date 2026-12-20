// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.IRQ;

import java.util.Arrays;

/** IDT의 Java 관리 측 Afhandelaar 등록과 분배를 담당한다. */
public final class IRQ_Manager {
    private final Onderbrekingsafhandelaar[] afhandelaarslijst = new Onderbrekingsafhandelaar[256];
    private boolean Actief;

    public void register_invoer(int INDEX, Onderbrekingsafhandelaar Afhandelaar) {
        bevestigen_nummer(INDEX);
        afhandelaarslijst[INDEX] = Afhandelaar;
    }

    public void versie_Opslag(int INDEX) {
        bevestigen_nummer(INDEX);
        afhandelaarslijst[INDEX] = null;
    }

    public int verdelen_WAARDE(int INDEX, int bewaardStapeladres) {
        bevestigen_nummer(INDEX);
        if (!Actief) {
            return bewaardStapeladres;
        }
        Onderbrekingsafhandelaar Afhandelaar = afhandelaarslijst[INDEX];
        return Afhandelaar == null ? bewaardStapeladres : Afhandelaar.Proces_WAARDE_invoer(bewaardStapeladres);
    }

    public void inschakelen() {
        Actief = true;
    }

    public void deactiveren() {
        Actief = false;
    }

    public boolean informatie_Actief() {
        return Actief;
    }

    public void geefAllesVrij() {
        Arrays.fill(afhandelaarslijst, null);
    }

    private void bevestigen_nummer(int INDEX) {
        if (INDEX < 0 || INDEX >= afhandelaarslijst.length) {
            throw new IllegalArgumentException("IRQ 번호가 올바르지 않습니다.");
        }
    }
}

