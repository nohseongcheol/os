// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package an_Ríocht_Aontaithe.JGbrOS.scáileán;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 scáileán 모형이다. */
public final class carachtar_taispeáin {
    public static final int leithead = 80;
    public static final int airde = 25;
    private final char[] 문자들 = new char[leithead * airde];
    private int 가로;
    private int Ingearach_suíomh;

    public carachtar_taispeáin() {
        지우기();
    }

    public void Aschur(String Inneachar_VALUE) {
        for (int INDEX = 0; INDEX < Inneachar_VALUE.length(); INDEX++) {
            char 문자 = Inneachar_VALUE.charAt(INDEX);
            if (문자 == '\n') {
                가로 = 0;
                Ingearach_suíomh++;
            } else {
                문자출력(가로++, Ingearach_suíomh, 문자);
            }
            if (가로 >= leithead) {
                가로 = 0;
                Ingearach_suíomh++;
            }
            if (Ingearach_suíomh >= airde) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int Ingearach_suíomh) {
        fíoraigh_suíomh(가로, Ingearach_suíomh);
        return 문자들[Ingearach_suíomh * leithead + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        Ingearach_suíomh = 0;
    }

    private void 문자출력(int 가로, int Ingearach_suíomh, char 문자) {
        fíoraigh_suíomh(가로, Ingearach_suíomh);
        문자들[Ingearach_suíomh * leithead + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, leithead, 문자들, 0, leithead * (airde - 1));
        Arrays.fill(문자들, leithead * (airde - 1), 문자들.length, ' ');
        Ingearach_suíomh = airde - 1;
    }

    private void fíoraigh_suíomh(int 가로, int Ingearach_suíomh) {
        if (가로 < 0 || 가로 >= leithead || Ingearach_suíomh < 0 || Ingearach_suíomh >= airde) {
            throw new IllegalArgumentException("scáileán 위치가 올바르지 않습니다.");
        }
    }
}

