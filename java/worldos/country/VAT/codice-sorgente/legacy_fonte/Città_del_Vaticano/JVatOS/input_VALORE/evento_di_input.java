// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Città_del_Vaticano.JVatOS.input_VALORE;

public final class evento_di_input {
    public enum Kind_VALORE {
        tastoPremuto,
        tastoRilasciato,
        movimentoDelMouse,
        pulsanteDelMousePremuto,
        pulsanteDelMouseRilasciato
    }

    private final Kind_VALORE tipo_di_evento;
    private final int primoValore;
    private final int SECONDO_VALORE;

    public evento_di_input(Kind_VALORE tipo_di_evento, int primoValore, int SECONDO_VALORE) {
        this.tipo_di_evento = tipo_di_evento;
        this.primoValore = primoValore;
        this.SECONDO_VALORE = SECONDO_VALORE;
    }

    public Kind_VALORE tipo_di_evento() {
        return tipo_di_evento;
    }

    public int primoValore() {
        return primoValore;
    }

    public int SECONDO_VALORE() {
        return SECONDO_VALORE;
    }
}

