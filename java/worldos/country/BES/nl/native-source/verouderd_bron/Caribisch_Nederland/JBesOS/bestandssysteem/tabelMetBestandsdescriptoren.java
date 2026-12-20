// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.bestandssysteem;

import java.util.HashMap;
import java.util.Map;

/** 과정마다 독립적인 서술자와 공유 가능한 열린 bestand 설명을 유지한다. */
public final class tabelMetBestandsdescriptoren {
    private static final int maximaleDescriptor = 32;

    private static final class descriptorvermelding {
        private final bestandssysteem.geopendBestand geopendBestand;
        private boolean sluitenBijProgrammastart;

        descriptorvermelding(bestandssysteem.geopendBestand geopendBestand) {
            this.geopendBestand = geopendBestand;
        }
    }

    private final bestandssysteem bestandssysteem;
    private final Map<Integer, descriptorvermelding> descriptorvermeldingen = new HashMap<Integer, descriptorvermelding>();

    public tabelMetBestandsdescriptoren(bestandssysteem bestandssysteem) {
        this.bestandssysteem = bestandssysteem;
    }

    public int Openen(String Naam) {
        bestandssysteem.geopendBestand geopendBestand = bestandssysteem.Openen(Naam);
        if (geopendBestand == null) {
            return -2;
        }
        int INDEX = leeg_INDEX(3);
        if (INDEX < 0) {
            return -24;
        }
        descriptorvermeldingen.put(Integer.valueOf(INDEX), new descriptorvermelding(geopendBestand));
        return INDEX;
    }

    public int Lezen(int INDEX, byte[] ontvangen_doel, int Grootte) {
        descriptorvermelding invoer_WAARDE_962f286b = descriptorvermeldingen.get(Integer.valueOf(INDEX));
        if (invoer_WAARDE_962f286b == null) {
            return -9;
        }
        if (Grootte < 0 || Grootte > ontvangen_doel.length) {
            return -22;
        }
        int restgegevens = invoer_WAARDE_962f286b.geopendBestand.gegevens.length - invoer_WAARDE_962f286b.geopendBestand.positie;
        int leesgrootte = Math.min(Grootte, Math.max(restgegevens, 0));
        System.arraycopy(invoer_WAARDE_962f286b.geopendBestand.gegevens, invoer_WAARDE_962f286b.geopendBestand.positie, ontvangen_doel, 0, leesgrootte);
        invoer_WAARDE_962f286b.geopendBestand.positie += leesgrootte;
        return leesgrootte;
    }

    public int verplaatsen_functie(int INDEX, int afstand, int Taken_wortel) {
        descriptorvermelding invoer_WAARDE_962f286b = descriptorvermeldingen.get(Integer.valueOf(INDEX));
        if (invoer_WAARDE_962f286b == null) {
            return -9;
        }
        int Achtergrond_WAARDE;
        if (Taken_wortel == 0) {
            Achtergrond_WAARDE = 0;
        } else if (Taken_wortel == 1) {
            Achtergrond_WAARDE = invoer_WAARDE_962f286b.geopendBestand.positie;
        } else if (Taken_wortel == 2) {
            Achtergrond_WAARDE = invoer_WAARDE_962f286b.geopendBestand.gegevens.length;
        } else {
            return -22;
        }
        int nieuwePositie = Achtergrond_WAARDE + afstand;
        if (nieuwePositie < 0) {
            return -22;
        }
        invoer_WAARDE_962f286b.geopendBestand.positie = nieuwePositie;
        return nieuwePositie;
    }

    public int Sluiten(int INDEX) {
        descriptorvermelding invoer_WAARDE_962f286b = descriptorvermeldingen.remove(Integer.valueOf(INDEX));
        if (invoer_WAARDE_962f286b == null) {
            return -9;
        }
        invoer_WAARDE_962f286b.geopendBestand.verwijzen_AANTAL--;
        return 0;
    }

    public int gekloondeDescriptor(int INDEX, int kleinsteNummer) {
        descriptorvermelding invoer_WAARDE_962f286b = descriptorvermeldingen.get(Integer.valueOf(INDEX));
        if (invoer_WAARDE_962f286b == null) {
            return -9;
        }
        int Nieuw_nummer = leeg_INDEX(kleinsteNummer);
        if (Nieuw_nummer < 0) {
            return -24;
        }
        invoer_WAARDE_962f286b.geopendBestand.verwijzen_AANTAL++;
        descriptorvermeldingen.put(Integer.valueOf(Nieuw_nummer), new descriptorvermelding(invoer_WAARDE_962f286b.geopendBestand));
        return Nieuw_nummer;
    }

    public int dupliceerOpPositie(int INDEX, int Nieuw_nummer) {
        if (INDEX == Nieuw_nummer) {
            return descriptorvermeldingen.containsKey(Integer.valueOf(INDEX)) ? INDEX : -9;
        }
        if (Nieuw_nummer < 0 || Nieuw_nummer >= maximaleDescriptor) {
            return -9;
        }
        descriptorvermelding origineel = descriptorvermeldingen.get(Integer.valueOf(INDEX));
        if (origineel == null) {
            return -9;
        }
        if (descriptorvermeldingen.containsKey(Integer.valueOf(Nieuw_nummer))) {
            Sluiten(Nieuw_nummer);
        }
        origineel.geopendBestand.verwijzen_AANTAL++;
        descriptorvermeldingen.put(Integer.valueOf(Nieuw_nummer), new descriptorvermelding(origineel.geopendBestand));
        return Nieuw_nummer;
    }

    public int stelSluitenBijProgrammastartIn(int INDEX, boolean WAARDE) {
        descriptorvermelding invoer_WAARDE_962f286b = descriptorvermeldingen.get(Integer.valueOf(INDEX));
        if (invoer_WAARDE_962f286b == null) {
            return -9;
        }
        invoer_WAARDE_962f286b.sluitenBijProgrammastart = WAARDE;
        return 0;
    }

    public int waardeVoorSluitenBijProgrammastart(int INDEX) {
        descriptorvermelding invoer_WAARDE_962f286b = descriptorvermeldingen.get(Integer.valueOf(INDEX));
        if (invoer_WAARDE_962f286b == null) {
            return -9;
        }
        return invoer_WAARDE_962f286b.sluitenBijProgrammastart ? 1 : 0;
    }

    public Bestand_info msinfo32_exe(int INDEX) {
        if (INDEX >= 0 && INDEX <= 2) {
            return new Bestand_info(0, 0020666);
        }
        descriptorvermelding invoer_WAARDE_962f286b = descriptorvermeldingen.get(Integer.valueOf(INDEX));
        if (invoer_WAARDE_962f286b == null) {
            return null;
        }
        return new Bestand_info(invoer_WAARDE_962f286b.geopendBestand.gegevens.length, 0100444);
    }

    public void sluitenBijProgrammastart() {
        Integer[] nummer_Lijst = descriptorvermeldingen.keySet().toArray(new Integer[0]);
        for (Integer INDEX : nummer_Lijst) {
            descriptorvermelding invoer_WAARDE_962f286b = descriptorvermeldingen.get(INDEX);
            if (invoer_WAARDE_962f286b != null && invoer_WAARDE_962f286b.sluitenBijProgrammastart) {
                Sluiten(INDEX.intValue());
            }
        }
    }

    public boolean informatie_open(int INDEX) {
        return descriptorvermeldingen.containsKey(Integer.valueOf(INDEX));
    }

    public tabelMetBestandsdescriptoren kloon_WAARDE() {
        tabelMetBestandsdescriptoren resultaat = new tabelMetBestandsdescriptoren(bestandssysteem);
        for (Map.Entry<Integer, descriptorvermelding> invoer_WAARDE_962f286b : descriptorvermeldingen.entrySet()) {
            invoer_WAARDE_962f286b.getValue().geopendBestand.verwijzen_AANTAL++;
            descriptorvermelding nieuweDescriptor = new descriptorvermelding(invoer_WAARDE_962f286b.getValue().geopendBestand);
            nieuweDescriptor.sluitenBijProgrammastart = invoer_WAARDE_962f286b.getValue().sluitenBijProgrammastart;
            resultaat.descriptorvermeldingen.put(invoer_WAARDE_962f286b.getKey(), nieuweDescriptor);
        }
        return resultaat;
    }

    private int leeg_INDEX(int kleinsteNummer) {
        for (int INDEX = Math.max(0, kleinsteNummer); INDEX < maximaleDescriptor; INDEX++) {
            if (!descriptorvermeldingen.containsKey(Integer.valueOf(INDEX))) {
                return INDEX;
            }
        }
        return -1;
    }
}
