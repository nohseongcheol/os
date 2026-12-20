// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.invoer_WAARDE;

public final class invoergebeurtenis {
    public enum soort_WAARDE {
        toets_offline,
        toetsLosgelaten,
        muisbeweging,
        muisknopIngedrukt,
        muisknopLosgelaten
    }

    private final soort_WAARDE soort_gebeurtenis;
    private final int eersteWaarde;
    private final int SECONDE_WAARDE;

    public invoergebeurtenis(soort_WAARDE soort_gebeurtenis, int eersteWaarde, int SECONDE_WAARDE) {
        this.soort_gebeurtenis = soort_gebeurtenis;
        this.eersteWaarde = eersteWaarde;
        this.SECONDE_WAARDE = SECONDE_WAARDE;
    }

    public soort_WAARDE soort_gebeurtenis() {
        return soort_gebeurtenis;
    }

    public int eersteWaarde() {
        return eersteWaarde;
    }

    public int SECONDE_WAARDE() {
        return SECONDE_WAARDE;
    }
}

