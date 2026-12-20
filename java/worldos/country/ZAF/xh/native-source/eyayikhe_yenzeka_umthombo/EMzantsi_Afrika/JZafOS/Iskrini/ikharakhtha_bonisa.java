// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package EMzantsi_Afrika.JZafOS.Iskrini;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 Iskrini 모형이다. */
public final class ikharakhtha_bonisa {
    public static final int Ububanzi = 80;
    public static final int Umphakamo = 25;
    private final char[] 문자들 = new char[Ububanzi * Umphakamo];
    private int 가로;
    private int 세로;

    public ikharakhtha_bonisa() {
        지우기();
    }

    public void 출력(String Isiqulatho_ixabiso) {
        for (int indeksa = 0; indeksa < Isiqulatho_ixabiso.length(); indeksa++) {
            char 문자 = Isiqulatho_ixabiso.charAt(indeksa);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= Ububanzi) {
                가로 = 0;
                세로++;
            }
            if (세로 >= Umphakamo) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * Ububanzi + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * Ububanzi + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, Ububanzi, 문자들, 0, Ububanzi * (Umphakamo - 1));
        Arrays.fill(문자들, Ububanzi * (Umphakamo - 1), 문자들.length, ' ');
        세로 = Umphakamo - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= Ububanzi || 세로 < 0 || 세로 >= Umphakamo) {
            throw new IllegalArgumentException("Iskrini 위치가 올바르지 않습니다.");
        }
    }
}

