// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Eesti_Vabariik.JEstOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class märk_ekraan {
    public static final int laius = 80;
    public static final int kõrgus = 25;
    private final char[] 문자들 = new char[laius * kõrgus];
    private int 가로;
    private int vertikaal_ametikoht;

    public märk_ekraan() {
        kustutama_kirje();
    }

    public void Väljund(String Sisu_VALUE) {
        for (int INDEX = 0; INDEX < Sisu_VALUE.length(); INDEX++) {
            char 문자 = Sisu_VALUE.charAt(INDEX);
            if (문자 == '\n') {
                가로 = 0;
                vertikaal_ametikoht++;
            } else {
                printima_märk(가로++, vertikaal_ametikoht, 문자);
            }
            if (가로 >= laius) {
                가로 = 0;
                vertikaal_ametikoht++;
            }
            if (vertikaal_ametikoht >= kõrgus) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int vertikaal_ametikoht) {
        kinnitama_ametikoht(가로, vertikaal_ametikoht);
        return 문자들[vertikaal_ametikoht * laius + 가로];
    }

    public void kustutama_kirje() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        vertikaal_ametikoht = 0;
    }

    private void printima_märk(int 가로, int vertikaal_ametikoht, char 문자) {
        kinnitama_ametikoht(가로, vertikaal_ametikoht);
        문자들[vertikaal_ametikoht * laius + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, laius, 문자들, 0, laius * (kõrgus - 1));
        Arrays.fill(문자들, laius * (kõrgus - 1), 문자들.length, ' ');
        vertikaal_ametikoht = kõrgus - 1;
    }

    private void kinnitama_ametikoht(int 가로, int vertikaal_ametikoht) {
        if (가로 < 0 || 가로 >= laius || vertikaal_ametikoht < 0 || vertikaal_ametikoht >= kõrgus) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

