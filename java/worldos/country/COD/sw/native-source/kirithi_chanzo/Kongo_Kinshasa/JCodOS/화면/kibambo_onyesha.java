// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Kongo_Kinshasa.JCodOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class kibambo_onyesha {
    public static final int upana = 80;
    public static final int Urefu = 25;
    private final char[] 문자들 = new char[upana * Urefu];
    private int 가로;
    private int 세로;

    public kibambo_onyesha() {
        futa_ingizo();
    }

    public void 출력(String maudhui_thamani) {
        for (int kielezo = 0; kielezo < maudhui_thamani.length(); kielezo++) {
            char 문자 = maudhui_thamani.charAt(kielezo);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= upana) {
                가로 = 0;
                세로++;
            }
            if (세로 >= Urefu) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * upana + 가로];
    }

    public void futa_ingizo() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * upana + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, upana, 문자들, 0, upana * (Urefu - 1));
        Arrays.fill(문자들, upana * (Urefu - 1), 문자들.length, ' ');
        세로 = Urefu - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= upana || 세로 < 0 || 세로 >= Urefu) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

