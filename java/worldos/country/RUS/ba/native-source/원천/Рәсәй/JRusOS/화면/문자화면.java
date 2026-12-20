// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Рәсәй.JRusOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class 문자화면 {
    public static final int киңлек = 80;
    public static final int бейеклек = 25;
    private final char[] 문자들 = new char[киңлек * бейеклек];
    private int 가로;
    private int 세로;

    public 문자화면() {
        지우기();
    }

    public void 출력(String эстәлек) {
        for (int 번호 = 0; 번호 < эстәлек.length(); 번호++) {
            char 문자 = эстәлек.charAt(번호);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= киңлек) {
                가로 = 0;
                세로++;
            }
            if (세로 >= бейеклек) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * киңлек + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * киңлек + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, киңлек, 문자들, 0, киңлек * (бейеклек - 1));
        Arrays.fill(문자들, киңлек * (бейеклек - 1), 문자들.length, ' ');
        세로 = бейеклек - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= киңлек || 세로 < 0 || 세로 >= бейеклек) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

