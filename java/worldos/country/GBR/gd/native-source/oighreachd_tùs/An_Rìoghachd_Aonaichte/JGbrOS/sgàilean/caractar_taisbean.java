// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package An_Rìoghachd_Aonaichte.JGbrOS.sgàilean;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 sgàilean 모형이다. */
public final class caractar_taisbean {
    public static final int leud = 80;
    public static final int àirde = 25;
    private final char[] 문자들 = new char[leud * àirde];
    private int 가로;
    private int inghearach_suidhich;

    public caractar_taisbean() {
        지우기();
    }

    public void às_chur(String susbaint_VALUE) {
        for (int INDEX = 0; INDEX < susbaint_VALUE.length(); INDEX++) {
            char 문자 = susbaint_VALUE.charAt(INDEX);
            if (문자 == '\n') {
                가로 = 0;
                inghearach_suidhich++;
            } else {
                문자출력(가로++, inghearach_suidhich, 문자);
            }
            if (가로 >= leud) {
                가로 = 0;
                inghearach_suidhich++;
            }
            if (inghearach_suidhich >= àirde) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int inghearach_suidhich) {
        dearbh_suidhich(가로, inghearach_suidhich);
        return 문자들[inghearach_suidhich * leud + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        inghearach_suidhich = 0;
    }

    private void 문자출력(int 가로, int inghearach_suidhich, char 문자) {
        dearbh_suidhich(가로, inghearach_suidhich);
        문자들[inghearach_suidhich * leud + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, leud, 문자들, 0, leud * (àirde - 1));
        Arrays.fill(문자들, leud * (àirde - 1), 문자들.length, ' ');
        inghearach_suidhich = àirde - 1;
    }

    private void dearbh_suidhich(int 가로, int inghearach_suidhich) {
        if (가로 < 0 || 가로 >= leud || inghearach_suidhich < 0 || inghearach_suidhich >= àirde) {
            throw new IllegalArgumentException("sgàilean 위치가 올바르지 않습니다.");
        }
    }
}

