// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ermənistan.JArmOS.ekran;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 ekran 모형이다. */
public final class simvol_displey {
    public static final int eni = 80;
    public static final int ucalıq = 25;
    private final char[] 문자들 = new char[eni * ucalıq];
    private int 가로;
    private int Şaquli_yerinə_qoymaq;

    public simvol_displey() {
        silmək_daxiletmə_c8dbc399();
    }

    public void çıxış(String Məzmun_VALUE) {
        for (int INDEX = 0; INDEX < Məzmun_VALUE.length(); INDEX++) {
            char 문자 = Məzmun_VALUE.charAt(INDEX);
            if (문자 == '\n') {
                가로 = 0;
                Şaquli_yerinə_qoymaq++;
            } else {
                문자출력(가로++, Şaquli_yerinə_qoymaq, 문자);
            }
            if (가로 >= eni) {
                가로 = 0;
                Şaquli_yerinə_qoymaq++;
            }
            if (Şaquli_yerinə_qoymaq >= ucalıq) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int Şaquli_yerinə_qoymaq) {
        yoxlamaq_yerinə_qoymaq(가로, Şaquli_yerinə_qoymaq);
        return 문자들[Şaquli_yerinə_qoymaq * eni + 가로];
    }

    public void silmək_daxiletmə_c8dbc399() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        Şaquli_yerinə_qoymaq = 0;
    }

    private void 문자출력(int 가로, int Şaquli_yerinə_qoymaq, char 문자) {
        yoxlamaq_yerinə_qoymaq(가로, Şaquli_yerinə_qoymaq);
        문자들[Şaquli_yerinə_qoymaq * eni + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, eni, 문자들, 0, eni * (ucalıq - 1));
        Arrays.fill(문자들, eni * (ucalıq - 1), 문자들.length, ' ');
        Şaquli_yerinə_qoymaq = ucalıq - 1;
    }

    private void yoxlamaq_yerinə_qoymaq(int 가로, int Şaquli_yerinə_qoymaq) {
        if (가로 < 0 || 가로 >= eni || Şaquli_yerinə_qoymaq < 0 || Şaquli_yerinə_qoymaq >= ucalıq) {
            throw new IllegalArgumentException("ekran 위치가 올바르지 않습니다.");
        }
    }
}

