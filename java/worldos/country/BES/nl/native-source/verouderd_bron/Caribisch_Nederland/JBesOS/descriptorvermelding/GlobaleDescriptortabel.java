// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.descriptorvermelding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** x86 전역 서술자표와 voerTaakUit Status_WAARDE sectie_WAARDE 설정값을 보관한다. */
public final class GlobaleDescriptortabel {
    public static final class fragmentwaarde {
        private final int Achtergrond_WAARDE;
        private final int grenswaarde;
        private final int toegang_WAARDE;

        fragmentwaarde(int Achtergrond_WAARDE, int grenswaarde, int toegang_WAARDE) {
            this.Achtergrond_WAARDE = Achtergrond_WAARDE;
            this.grenswaarde = grenswaarde;
            this.toegang_WAARDE = toegang_WAARDE;
        }

        public int Achtergrond_WAARDE() { return Achtergrond_WAARDE; }
        public int grenswaarde() { return grenswaarde; }
        public int toegang_WAARDE() { return toegang_WAARDE; }
    }

    private final List<fragmentwaarde> fragmentenlijst = new ArrayList<fragmentwaarde>();

    public int toevoegen_invoer(int Achtergrond_WAARDE, int grenswaarde, int toegang_WAARDE) {
        fragmentenlijst.add(new fragmentwaarde(Achtergrond_WAARDE, grenswaarde, toegang_WAARDE));
        return (fragmentenlijst.size() - 1) * 8;
    }

    public List<fragmentwaarde> fragmentenlijst() {
        return Collections.unmodifiableList(fragmentenlijst);
    }

    public void set_standaardwaarde() {
        fragmentenlijst.clear();
        toevoegen_invoer(0, 0, 0);
        toevoegen_invoer(0, 0xfffff, 0x9a);
        toevoegen_invoer(0, 0xfffff, 0x92);
        toevoegen_invoer(0, 0xfffff, 0xfa);
        toevoegen_invoer(0, 0xfffff, 0xf2);
    }
}

