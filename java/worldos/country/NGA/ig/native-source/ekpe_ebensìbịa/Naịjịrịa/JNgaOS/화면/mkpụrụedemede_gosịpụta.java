// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Naịjịrịa.JNgaOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class mkpụrụedemede_gosịpụta {
    public static final int obosara = 80;
    public static final int Ogo_Ogologo = 25;
    private final char[] 문자들 = new char[obosara * Ogo_Ogologo];
    private int 가로;
    private int 세로;

    public mkpụrụedemede_gosịpụta() {
        Hichapụ();
    }

    public void 출력(String ndịnà_valuu) {
        for (int indèks = 0; indèks < ndịnà_valuu.length(); indèks++) {
            char 문자 = ndịnà_valuu.charAt(indèks);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= obosara) {
                가로 = 0;
                세로++;
            }
            if (세로 >= Ogo_Ogologo) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * obosara + 가로];
    }

    public void Hichapụ() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * obosara + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, obosara, 문자들, 0, obosara * (Ogo_Ogologo - 1));
        Arrays.fill(문자들, obosara * (Ogo_Ogologo - 1), 문자들.length, ' ');
        세로 = Ogo_Ogologo - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= obosara || 세로 < 0 || 세로 >= Ogo_Ogologo) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

