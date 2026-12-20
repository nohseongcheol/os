// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.invoer_WAARDE;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 CODE_WAARDE 사이에서 invoer_WAARDE 사건을 안전하게 넘긴다. */
public final class invoer_Manager {
    private final Queue<invoergebeurtenis> Evenementen_Lijst = new ArrayDeque<invoergebeurtenis>();
    private final int maximaleAantalGebeurtenissen;
    private int aantalVerlorenGebeurtenissen;

    public invoer_Manager(int maximaleAantalGebeurtenissen) {
        if (maximaleAantalGebeurtenissen <= 0) {
            throw new IllegalArgumentException("Gebeurtenis 수가 올바르지 않습니다.");
        }
        this.maximaleAantalGebeurtenissen = maximaleAantalGebeurtenissen;
    }

    public synchronized void toets_offline(int toets_gegevens) {
        plaatsWaarde(new invoergebeurtenis(invoergebeurtenis.soort_WAARDE.toets_offline, toets_gegevens & 0xff, 0));
    }

    public synchronized void toetsLosgelaten(int toets_gegevens) {
        plaatsWaarde(new invoergebeurtenis(invoergebeurtenis.soort_WAARDE.toetsLosgelaten, toets_gegevens & 0xff, 0));
    }

    public synchronized void muisbeweging(int horizontalePositie, int Verticaal_functie) {
        plaatsWaarde(new invoergebeurtenis(invoergebeurtenis.soort_WAARDE.muisbeweging, horizontalePositie, Verticaal_functie));
    }

    public synchronized invoergebeurtenis Volgende_gebeurtenis() {
        return Evenementen_Lijst.poll();
    }

    public synchronized int aantalVerlorenGebeurtenissen() {
        return aantalVerlorenGebeurtenissen;
    }

    private void plaatsWaarde(invoergebeurtenis Gebeurtenis) {
        if (Evenementen_Lijst.size() == maximaleAantalGebeurtenissen) {
            Evenementen_Lijst.poll();
            aantalVerlorenGebeurtenissen++;
        }
        Evenementen_Lijst.offer(Gebeurtenis);
    }
}

