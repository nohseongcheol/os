// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package eSwatini.JSwzOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class 문자화면 {
    public static final int Bubanti = 80;
    public static final int Kuphakama = 25;
    private final char[] 문자들 = new char[Bubanti * Kuphakama];
    private int 가로;
    private int 세로;

    public 문자화면() {
        지우기();
    }

    public void 출력(String Lokucuketfwe) {
        for (int 번호 = 0; 번호 < Lokucuketfwe.length(); 번호++) {
            char 문자 = Lokucuketfwe.charAt(번호);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= Bubanti) {
                가로 = 0;
                세로++;
            }
            if (세로 >= Kuphakama) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * Bubanti + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * Bubanti + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, Bubanti, 문자들, 0, Bubanti * (Kuphakama - 1));
        Arrays.fill(문자들, Bubanti * (Kuphakama - 1), 문자들.length, ' ');
        세로 = Kuphakama - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= Bubanti || 세로 < 0 || 세로 >= Kuphakama) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

