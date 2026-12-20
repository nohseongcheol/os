// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Maqedonia_e_Veriut.JMkdOS.ekran;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 ekran 모형이다. */
public final class karakter_afishim {
    public static final int gjerësia = 80;
    public static final int lartësia = 25;
    private final char[] 문자들 = new char[gjerësia * lartësia];
    private int 가로;
    private int Vertikal_pozicioni;

    public karakter_afishim() {
        spastroj_futje();
    }

    public void 출력(String Përmbajtje_VALUE) {
        for (int INDEX = 0; INDEX < Përmbajtje_VALUE.length(); INDEX++) {
            char 문자 = Përmbajtje_VALUE.charAt(INDEX);
            if (문자 == '\n') {
                가로 = 0;
                Vertikal_pozicioni++;
            } else {
                문자출력(가로++, Vertikal_pozicioni, 문자);
            }
            if (가로 >= gjerësia) {
                가로 = 0;
                Vertikal_pozicioni++;
            }
            if (Vertikal_pozicioni >= lartësia) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int Vertikal_pozicioni) {
        verifikoj_pozicioni(가로, Vertikal_pozicioni);
        return 문자들[Vertikal_pozicioni * gjerësia + 가로];
    }

    public void spastroj_futje() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        Vertikal_pozicioni = 0;
    }

    private void 문자출력(int 가로, int Vertikal_pozicioni, char 문자) {
        verifikoj_pozicioni(가로, Vertikal_pozicioni);
        문자들[Vertikal_pozicioni * gjerësia + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, gjerësia, 문자들, 0, gjerësia * (lartësia - 1));
        Arrays.fill(문자들, gjerësia * (lartësia - 1), 문자들.length, ' ');
        Vertikal_pozicioni = lartësia - 1;
    }

    private void verifikoj_pozicioni(int 가로, int Vertikal_pozicioni) {
        if (가로 < 0 || 가로 >= gjerësia || Vertikal_pozicioni < 0 || Vertikal_pozicioni >= lartësia) {
            throw new IllegalArgumentException("ekran 위치가 올바르지 않습니다.");
        }
    }
}

