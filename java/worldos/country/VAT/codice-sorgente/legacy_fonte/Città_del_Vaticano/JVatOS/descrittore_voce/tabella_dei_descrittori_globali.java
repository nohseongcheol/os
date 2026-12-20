// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Città_del_Vaticano.JVatOS.descrittore_voce;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** x86 전역 서술자표와 Attività Stato_VALORE sezione_VALORE 설정값을 보관한다. */
public final class tabella_dei_descrittori_globali {
    public static final class blocco_VALORE_652d4b53 {
        private final int sfondo_VALORE;
        private final int limiteDellaRegione;
        private final int accesso_VALORE;

        blocco_VALORE_652d4b53(int sfondo_VALORE, int limiteDellaRegione, int accesso_VALORE) {
            this.sfondo_VALORE = sfondo_VALORE;
            this.limiteDellaRegione = limiteDellaRegione;
            this.accesso_VALORE = accesso_VALORE;
        }

        public int sfondo_VALORE() { return sfondo_VALORE; }
        public int limiteDellaRegione() { return limiteDellaRegione; }
        public int accesso_VALORE() { return accesso_VALORE; }
    }

    private final List<blocco_VALORE_652d4b53> elencoDeiFrammenti = new ArrayList<blocco_VALORE_652d4b53>();

    public int Aggiunta_voce(int sfondo_VALORE, int limiteDellaRegione, int accesso_VALORE) {
        elencoDeiFrammenti.add(new blocco_VALORE_652d4b53(sfondo_VALORE, limiteDellaRegione, accesso_VALORE));
        return (elencoDeiFrammenti.size() - 1) * 8;
    }

    public List<blocco_VALORE_652d4b53> elencoDeiFrammenti() {
        return Collections.unmodifiableList(elencoDeiFrammenti);
    }

    public void set_valore_predefinito() {
        elencoDeiFrammenti.clear();
        Aggiunta_voce(0, 0, 0);
        Aggiunta_voce(0, 0xfffff, 0x9a);
        Aggiunta_voce(0, 0xfffff, 0x92);
        Aggiunta_voce(0, 0xfffff, 0xfa);
        Aggiunta_voce(0, 0xfffff, 0xf2);
    }
}

