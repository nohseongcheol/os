// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.voerTaakUit;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import Caribisch_Nederland.JBesOS.Geheugen_regio.Paginabeheer;
import Caribisch_Nederland.JBesOS.bestandssysteem.tabelMetBestandsdescriptoren;

/** Proces_WAARDE 식별자와 라운드로빈 Bereid_voor 대기열을 관리한다. */
public final class Planner {
    private final Paginabeheer paginabeheer;
    private final Map<Integer, Proces_WAARDE> Proceslijst = new HashMap<Integer, Proces_WAARDE>();
    private final Queue<Proces_WAARDE> gereedstaandeTaken = new ArrayDeque<Proces_WAARDE>();
    private int Volgende_id = 1;

    public Planner(Paginabeheer paginabeheer) {
        this.paginabeheer = paginabeheer;
    }

    public Proces_WAARDE eersteProces(tabelMetBestandsdescriptoren bestandsdescriptor) {
        Proces_WAARDE nieuwProces = new Proces_WAARDE(toewijzen_id(), 0, paginabeheer.nieuweAdresruimte(), bestandsdescriptor);
        Proceslijst.put(Integer.valueOf(nieuwProces.id_WAARDE()), nieuwProces);
        gereedstaandeTaken.offer(nieuwProces);
        return nieuwProces;
    }

    public Proces_WAARDE kloon_WAARDE(Proces_WAARDE bovenliggend_WAARDE) {
        Proces_WAARDE kind_WAARDE = new Proces_WAARDE(
                toewijzen_id(),
                bovenliggend_WAARDE.id_WAARDE(),
                paginabeheer.kloon_kopiëren_bij_schrijven(bovenliggend_WAARDE.adresruimte()),
                bovenliggend_WAARDE.bestandsdescriptor().kloon_WAARDE());
        kind_WAARDE.set_app_pauze(bovenliggend_WAARDE.app_pauze());
        Proceslijst.put(Integer.valueOf(kind_WAARDE.id_WAARDE()), kind_WAARDE);
        gereedstaandeTaken.offer(kind_WAARDE);
        return kind_WAARDE;
    }

    public Proces_WAARDE Volgende_Proces() {
        int cheque_AANTAL = gereedstaandeTaken.size();
        for (int INDEX = 0; INDEX < cheque_AANTAL; INDEX++) {
            Proces_WAARDE Volgende_item = gereedstaandeTaken.poll();
            if (Volgende_item != null && (Volgende_item.Status_WAARDE() == Proces_Status.Bereid_voor || Volgende_item.Status_WAARDE() == Proces_Status.Uitvoeren_opdracht)) {
                Volgende_item.set_Status(Proces_Status.Uitvoeren_opdracht);
                gereedstaandeTaken.offer(Volgende_item);
                return Volgende_item;
            }
        }
        return null;
    }

    public int wachtOpKindproces(Proces_WAARDE bovenliggend_WAARDE, int kind_id, boolean nietBlokkerend) {
        for (Proces_WAARDE sollicitant : Proceslijst.values()) {
            if (sollicitant.bovenliggend_id() != bovenliggend_WAARDE.id_WAARDE()) {
                continue;
            }
            if (kind_id > 0 && sollicitant.id_WAARDE() != kind_id) {
                continue;
            }
            if (sollicitant.Status_WAARDE() == Proces_Status.Einde_app) {
                int resultaat = (sollicitant.afsluitcode() & 0xff) << 8;
                Proceslijst.remove(Integer.valueOf(sollicitant.id_WAARDE()));
                return resultaat;
            }
            return nietBlokkerend ? 0 : -11;
        }
        return -10;
    }

    public Proces_WAARDE Zoeken_Proces(int id_WAARDE) {
        return Proceslijst.get(Integer.valueOf(id_WAARDE));
    }

    private int toewijzen_id() {
        return Volgende_id++;
    }
}
