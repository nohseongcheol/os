// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.tanımlayıcı_girdi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** x86 전역 서술자표와 göreviYap Durum_değer bölüm_değer_366e0bfa 설정값을 보관한다. */
public final class GDT {
    public static final class parça_değer {
        private final int Arka_Plan_değer;
        private final int sınırNoktası;
        private final int erişim_değer;

        parça_değer(int Arka_Plan_değer, int sınırNoktası, int erişim_değer) {
            this.Arka_Plan_değer = Arka_Plan_değer;
            this.sınırNoktası = sınırNoktası;
            this.erişim_değer = erişim_değer;
        }

        public int Arka_Plan_değer() { return Arka_Plan_değer; }
        public int sınırNoktası() { return sınırNoktası; }
        public int erişim_değer() { return erişim_değer; }
    }

    private final List<parça_değer> parçaListesi = new ArrayList<parça_değer>();

    public int Ekleme_girdi(int Arka_Plan_değer, int sınırNoktası, int erişim_değer) {
        parçaListesi.add(new parça_değer(Arka_Plan_değer, sınırNoktası, erişim_değer));
        return (parçaListesi.size() - 1) * 8;
    }

    public List<parça_değer> parçaListesi() {
        return Collections.unmodifiableList(parçaListesi);
    }

    public void küme_varsayılan_değer() {
        parçaListesi.clear();
        Ekleme_girdi(0, 0, 0);
        Ekleme_girdi(0, 0xfffff, 0x9a);
        Ekleme_girdi(0, 0xfffff, 0x92);
        Ekleme_girdi(0, 0xfffff, 0xfa);
        Ekleme_girdi(0, 0xfffff, 0xf2);
    }
}

