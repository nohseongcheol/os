// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.cihaz_değer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** PCI cihaz_değer 검색 결과와 BAR/IRQ 값을 관리한다. */
public final class donatı_veri_yolu_yönetici {
    public static final class cihaz_değer {
        private final int satıcı_tanımlayıcı;
        private final int cihaz_tanımlayıcı;
        private final int girdiÇıktıTabanı;
        private final int kesmeNumarası;

        public cihaz_değer(int satıcı_tanımlayıcı, int cihaz_tanımlayıcı, int girdiÇıktıTabanı, int kesmeNumarası) {
            this.satıcı_tanımlayıcı = satıcı_tanımlayıcı;
            this.cihaz_tanımlayıcı = cihaz_tanımlayıcı;
            this.girdiÇıktıTabanı = girdiÇıktıTabanı;
            this.kesmeNumarası = kesmeNumarası;
        }

        public int satıcı_tanımlayıcı() { return satıcı_tanımlayıcı; }
        public int cihaz_tanımlayıcı() { return cihaz_tanımlayıcı; }
        public int girdiÇıktıTabanı() { return girdiÇıktıTabanı; }
        public int kesmeNumarası() { return kesmeNumarası; }
    }

    private final List<cihaz_değer> Cihazlar_Liste = new ArrayList<cihaz_değer>();

    public void bulunanDeğer(cihaz_değer cihaz_değer) {
        Cihazlar_Liste.add(cihaz_değer);
    }

    public List<cihaz_değer> Cihazlar_Liste() {
        return Collections.unmodifiableList(Cihazlar_Liste);
    }

    public cihaz_değer BUL_girdi(int satıcı_tanımlayıcı, int cihaz_tanımlayıcı) {
        for (cihaz_değer aday : Cihazlar_Liste) {
            if (aday.satıcı_tanımlayıcı == satıcı_tanımlayıcı && aday.cihaz_tanımlayıcı == cihaz_tanımlayıcı) {
                return aday;
            }
        }
        return null;
    }
}

