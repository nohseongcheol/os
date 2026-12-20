// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Беларусь.JBlrOS.экран;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 экран 모형이다. */
public final class сімвал_дысплэй {
    public static final int шырыня = 80;
    public static final int вышыня = 25;
    private final char[] 문자들 = new char[шырыня * вышыня];
    private int 가로;
    private int 세로;

    public сімвал_дысплэй() {
        ачысціць_увядзенне();
    }

    public void Выхад(String кантэнт_значэнне) {
        for (int індэкс = 0; індэкс < кантэнт_значэнне.length(); індэкс++) {
            char 문자 = кантэнт_значэнне.charAt(індэкс);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= шырыня) {
                가로 = 0;
                세로++;
            }
            if (세로 >= вышыня) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * шырыня + 가로];
    }

    public void ачысціць_увядзенне() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * шырыня + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, шырыня, 문자들, 0, шырыня * (вышыня - 1));
        Arrays.fill(문자들, шырыня * (вышыня - 1), 문자들.length, ' ');
        세로 = вышыня - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= шырыня || 세로 < 0 || 세로 >= вышыня) {
            throw new IllegalArgumentException("экран 위치가 올바르지 않습니다.");
        }
    }
}

