// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Кыргызстан.JKgzOS.экран;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 экран 모형이다. */
public final class символ_дисплей {
    public static final int эн = 80;
    public static final int бийиктик = 25;
    private final char[] 문자들 = new char[эн * бийиктик];
    private int 가로;
    private int 세로;

    public символ_дисплей() {
        지우기();
    }

    public void Чыгыш(String Мазмун_маани) {
        for (int индекс = 0; индекс < Мазмун_маани.length(); индекс++) {
            char 문자 = Мазмун_маани.charAt(индекс);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= эн) {
                가로 = 0;
                세로++;
            }
            if (세로 >= бийиктик) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * эн + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * эн + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, эн, 문자들, 0, эн * (бийиктик - 1));
        Arrays.fill(문자들, эн * (бийиктик - 1), 문자들.length, ' ');
        세로 = бийиктик - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= эн || 세로 < 0 || 세로 >= бийиктик) {
            throw new IllegalArgumentException("экран 위치가 올바르지 않습니다.");
        }
    }
}

