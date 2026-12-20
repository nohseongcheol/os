// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package پاڪستان.JPakOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class ڪريڪٽر_ڊسپلي {
    public static final int ويڪر = 80;
    public static final int اوچائي = 25;
    private final char[] 문자들 = new char[ويڪر * اوچائي];
    private int 가로;
    private int 세로;

    public ڪريڪٽر_ڊسپلي() {
        지우기();
    }

    public void آئوٽ_پٽ(String مواد_قدر) {
        for (int ابتدائي = 0; ابتدائي < مواد_قدر.length(); ابتدائي++) {
            char 문자 = مواد_قدر.charAt(ابتدائي);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= ويڪر) {
                가로 = 0;
                세로++;
            }
            if (세로 >= اوچائي) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * ويڪر + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * ويڪر + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, ويڪر, 문자들, 0, ويڪر * (اوچائي - 1));
        Arrays.fill(문자들, ويڪر * (اوچائي - 1), 문자들.length, ' ');
        세로 = اوچائي - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= ويڪر || 세로 < 0 || 세로 >= اوچائي) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

