// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package BEL.JBelOS.waitroûle;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 waitroûle 모형이다. */
public final class 문자화면 {
    public static final int Lårdjeur = 80;
    public static final int Hôteur = 25;
    private final char[] 문자들 = new char[Lårdjeur * Hôteur];
    private int 가로;
    private int 세로;

    public 문자화면() {
        지우기();
    }

    public void 출력(String 내용) {
        for (int 번호 = 0; 번호 < 내용.length(); 번호++) {
            char 문자 = 내용.charAt(번호);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= Lårdjeur) {
                가로 = 0;
                세로++;
            }
            if (세로 >= Hôteur) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * Lårdjeur + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * Lårdjeur + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, Lårdjeur, 문자들, 0, Lårdjeur * (Hôteur - 1));
        Arrays.fill(문자들, Lårdjeur * (Hôteur - 1), 문자들.length, ' ');
        세로 = Hôteur - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= Lårdjeur || 세로 < 0 || 세로 >= Hôteur) {
            throw new IllegalArgumentException("waitroûle 위치가 올바르지 않습니다.");
        }
    }
}

