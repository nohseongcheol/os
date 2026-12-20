// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Монгол_Улс.JMngOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class тэмдэгт_дэлгэц {
    public static final int Өргөн = 80;
    public static final int өндөр = 25;
    private final char[] 문자들 = new char[Өргөн * өндөр];
    private int 가로;
    private int 세로;

    public тэмдэгт_дэлгэц() {
        지우기();
    }

    public void Хариу(String Агуулга_утга) {
        for (int индекс = 0; индекс < Агуулга_утга.length(); индекс++) {
            char 문자 = Агуулга_утга.charAt(индекс);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= Өргөн) {
                가로 = 0;
                세로++;
            }
            if (세로 >= өндөр) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * Өргөн + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * Өргөн + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, Өргөн, 문자들, 0, Өргөн * (өндөр - 1));
        Arrays.fill(문자들, Өргөн * (өндөр - 1), 문자들.length, ' ');
        세로 = өндөр - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= Өргөн || 세로 < 0 || 세로 >= өндөр) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

