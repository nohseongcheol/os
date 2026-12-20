// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ইন্দিয়া.JIndOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class 문자화면 {
    public static final int অপাকপা = 80;
    public static final int অৱাংবা = 25;
    private final char[] 문자들 = new char[অপাকপা * অৱাংবা];
    private int 가로;
    private int 세로;

    public 문자화면() {
        지우기();
    }

    public void আউতপুত(String হীরম) {
        for (int 번호 = 0; 번호 < হীরম.length(); 번호++) {
            char 문자 = হীরম.charAt(번호);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= অপাকপা) {
                가로 = 0;
                세로++;
            }
            if (세로 >= অৱাংবা) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * অপাকপা + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * অপাকপা + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, অপাকপা, 문자들, 0, অপাকপা * (অৱাংবা - 1));
        Arrays.fill(문자들, অপাকপা * (অৱাংবা - 1), 문자들.length, ' ');
        세로 = অৱাংবা - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= অপাকপা || 세로 < 0 || 세로 >= অৱাংবা) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

