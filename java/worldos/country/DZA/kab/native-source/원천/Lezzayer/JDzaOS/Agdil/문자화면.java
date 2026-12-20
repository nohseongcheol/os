// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Lezzayer.JDzaOS.Agdil;

import java.util.Arrays;

/** VGA asekkil 방식과 같은 80x25 asekkil Agdil 모형이다. */
public final class 문자화면 {
    public static final int Tehri = 80;
    public static final int 높이 = 25;
    private final char[] 문자들 = new char[Tehri * 높이];
    private int 가로;
    private int 세로;

    public 문자화면() {
        Kkes();
    }

    public void tuffɣa(String Agbur) {
        for (int 번호 = 0; 번호 < Agbur.length(); 번호++) {
            char asekkil = Agbur.charAt(번호);
            if (asekkil == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, asekkil);
            }
            if (가로 >= Tehri) {
                가로 = 0;
                세로++;
            }
            if (세로 >= 높이) {
                위로밀기();
            }
        }
    }

    public char asekkil(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * Tehri + 가로];
    }

    public void Kkes() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char asekkil) {
        위치확인(가로, 세로);
        문자들[세로 * Tehri + 가로] = asekkil;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, Tehri, 문자들, 0, Tehri * (높이 - 1));
        Arrays.fill(문자들, Tehri * (높이 - 1), 문자들.length, ' ');
        세로 = 높이 - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= Tehri || 세로 < 0 || 세로 >= 높이) {
            throw new IllegalArgumentException("Agdil 위치가 올바르지 않습니다.");
        }
    }
}

