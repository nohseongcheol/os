// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Bosna_i_Hercegovina.JBihOS.Ekran;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 Ekran 모형이다. */
public final class znak_ekran {
    public static final int Širina = 80;
    public static final int Visina = 25;
    private final char[] 문자들 = new char[Širina * Visina];
    private int 가로;
    private int vertikala_pozicija;

    public znak_ekran() {
        obrisati_stavka();
    }

    public void izlaz(String Sadržaj_VALUE) {
        for (int INDEX = 0; INDEX < Sadržaj_VALUE.length(); INDEX++) {
            char 문자 = Sadržaj_VALUE.charAt(INDEX);
            if (문자 == '\n') {
                가로 = 0;
                vertikala_pozicija++;
            } else {
                문자출력(가로++, vertikala_pozicija, 문자);
            }
            if (가로 >= Širina) {
                가로 = 0;
                vertikala_pozicija++;
            }
            if (vertikala_pozicija >= Visina) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int vertikala_pozicija) {
        verifikovati_pozicija(가로, vertikala_pozicija);
        return 문자들[vertikala_pozicija * Širina + 가로];
    }

    public void obrisati_stavka() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        vertikala_pozicija = 0;
    }

    private void 문자출력(int 가로, int vertikala_pozicija, char 문자) {
        verifikovati_pozicija(가로, vertikala_pozicija);
        문자들[vertikala_pozicija * Širina + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, Širina, 문자들, 0, Širina * (Visina - 1));
        Arrays.fill(문자들, Širina * (Visina - 1), 문자들.length, ' ');
        vertikala_pozicija = Visina - 1;
    }

    private void verifikovati_pozicija(int 가로, int vertikala_pozicija) {
        if (가로 < 0 || 가로 >= Širina || vertikala_pozicija < 0 || vertikala_pozicija >= Visina) {
            throw new IllegalArgumentException("Ekran 위치가 올바르지 않습니다.");
        }
    }
}

