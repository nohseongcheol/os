// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.ekrano;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 ekrano 모형이다. */
public final class 문자화면 {
    public static final int larĝeco = 80;
    public static final int alteco = 25;
    private final char[] 문자들 = new char[larĝeco * alteco];
    private int 가로;
    private int 세로;

    public 문자화면() {
        Forigi();
    }

    public void Eligo(String enhavo) {
        for (int indekso = 0; indekso < enhavo.length(); indekso++) {
            char 문자 = enhavo.charAt(indekso);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= larĝeco) {
                가로 = 0;
                세로++;
            }
            if (세로 >= alteco) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * larĝeco + 가로];
    }

    public void Forigi() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * larĝeco + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, larĝeco, 문자들, 0, larĝeco * (alteco - 1));
        Arrays.fill(문자들, larĝeco * (alteco - 1), 문자들.length, ' ');
        세로 = alteco - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= larĝeco || 세로 < 0 || 세로 >= alteco) {
            throw new IllegalArgumentException("ekrano 위치가 올바르지 않습니다.");
        }
    }
}

