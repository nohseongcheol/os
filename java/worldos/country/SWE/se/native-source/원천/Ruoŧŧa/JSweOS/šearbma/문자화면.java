// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ruoŧŧa.JSweOS.šearbma;

import java.util.Arrays;

/** VGA čálamearka 방식과 같은 80x25 čálamearka šearbma 모형이다. */
public final class 문자화면 {
    public static final int govdodat = 80;
    public static final int allatvuohta = 25;
    private final char[] 문자들 = new char[govdodat * allatvuohta];
    private int 가로;
    private int 세로;

    public 문자화면() {
        지우기();
    }

    public void 출력(String sisdoallu) {
        for (int 번호 = 0; 번호 < sisdoallu.length(); 번호++) {
            char čálamearka = sisdoallu.charAt(번호);
            if (čálamearka == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, čálamearka);
            }
            if (가로 >= govdodat) {
                가로 = 0;
                세로++;
            }
            if (세로 >= allatvuohta) {
                위로밀기();
            }
        }
    }

    public char čálamearka(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * govdodat + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char čálamearka) {
        위치확인(가로, 세로);
        문자들[세로 * govdodat + 가로] = čálamearka;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, govdodat, 문자들, 0, govdodat * (allatvuohta - 1));
        Arrays.fill(문자들, govdodat * (allatvuohta - 1), 문자들.length, ' ');
        세로 = allatvuohta - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= govdodat || 세로 < 0 || 세로 >= allatvuohta) {
            throw new IllegalArgumentException("šearbma 위치가 올바르지 않습니다.");
        }
    }
}

