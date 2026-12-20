// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 中國香港特別行政區.JHkgOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class 문자화면 {
    public static final int 闊度 = 80;
    public static final int 高度 = 25;
    private final char[] 문자들 = new char[闊度 * 高度];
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
            if (가로 >= 闊度) {
                가로 = 0;
                세로++;
            }
            if (세로 >= 高度) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * 闊度 + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * 闊度 + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, 闊度, 문자들, 0, 闊度 * (高度 - 1));
        Arrays.fill(문자들, 闊度 * (高度 - 1), 문자들.length, ' ');
        세로 = 高度 - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= 闊度 || 세로 < 0 || 세로 >= 高度) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

