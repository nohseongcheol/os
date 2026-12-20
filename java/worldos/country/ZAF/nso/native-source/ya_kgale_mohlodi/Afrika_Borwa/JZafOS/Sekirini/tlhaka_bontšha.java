// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Afrika_Borwa.JZafOS.Sekirini;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 Sekirini 모형이다. */
public final class tlhaka_bontšha {
    public static final int Bophara = 80;
    public static final int Bophagamo = 25;
    private final char[] 문자들 = new char[Bophara * Bophagamo];
    private int 가로;
    private int 세로;

    public tlhaka_bontšha() {
        지우기();
    }

    public void 출력(String Diteng_boleng) {
        for (int lokela = 0; lokela < Diteng_boleng.length(); lokela++) {
            char 문자 = Diteng_boleng.charAt(lokela);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                gatiša_tlhaka(가로++, 세로, 문자);
            }
            if (가로 >= Bophara) {
                가로 = 0;
                세로++;
            }
            if (세로 >= Bophagamo) {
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

    private void gatiša_tlhaka(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * Bophara + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, Bophara, 문자들, 0, Bophara * (Bophagamo - 1));
        Arrays.fill(문자들, Bophara * (Bophagamo - 1), 문자들.length, ' ');
        세로 = Bophagamo - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= Bophara || 세로 < 0 || 세로 >= Bophagamo) {
            throw new IllegalArgumentException("Sekirini 위치가 올바르지 않습니다.");
        }
    }
}

