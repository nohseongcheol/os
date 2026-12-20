// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Aforika_Borwa.JZafOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class Letshwao_bontsha {
    public static final int Bophara = 80;
    public static final int Bogodimo = 25;
    private final char[] 문자들 = new char[Bophara * Bogodimo];
    private int 가로;
    private int 세로;

    public Letshwao_bontsha() {
        지우기();
    }

    public void 출력(String Diteng_Boleng) {
        for (int tshupane = 0; tshupane < Diteng_Boleng.length(); tshupane++) {
            char 문자 = Diteng_Boleng.charAt(tshupane);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= Bophara) {
                가로 = 0;
                세로++;
            }
            if (세로 >= Bogodimo) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * Bophara + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * Bophara + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, Bophara, 문자들, 0, Bophara * (Bogodimo - 1));
        Arrays.fill(문자들, Bophara * (Bogodimo - 1), 문자들.length, ' ');
        세로 = Bogodimo - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= Bophara || 세로 < 0 || 세로 >= Bogodimo) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

