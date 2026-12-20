// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package U_Rwanda.JRwaOS.Ikirahuri;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 Ikirahuri 모형이다. */
public final class inyuguti_kwerekana {
    public static final int Akarambararo = 80;
    public static final int uburebure = 25;
    private final char[] 문자들 = new char[Akarambararo * uburebure];
    private int 가로;
    private int 세로;

    public inyuguti_kwerekana() {
        지우기();
    }

    public void 출력(String Ibirimo_agaciro) {
        for (int umugerekashakiro = 0; umugerekashakiro < Ibirimo_agaciro.length(); umugerekashakiro++) {
            char 문자 = Ibirimo_agaciro.charAt(umugerekashakiro);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= Akarambararo) {
                가로 = 0;
                세로++;
            }
            if (세로 >= uburebure) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * Akarambararo + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * Akarambararo + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, Akarambararo, 문자들, 0, Akarambararo * (uburebure - 1));
        Arrays.fill(문자들, Akarambararo * (uburebure - 1), 문자들.length, ' ');
        세로 = uburebure - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= Akarambararo || 세로 < 0 || 세로 >= uburebure) {
            throw new IllegalArgumentException("Ikirahuri 위치가 올바르지 않습니다.");
        }
    }
}

