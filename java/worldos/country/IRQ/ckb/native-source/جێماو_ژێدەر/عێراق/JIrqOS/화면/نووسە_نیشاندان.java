// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package عێراق.JIrqOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class نووسە_نیشاندان {
    public static final int پانی = 80;
    public static final int بەرزی = 25;
    private final char[] 문자들 = new char[پانی * بەرزی];
    private int 가로;
    private int 세로;

    public نووسە_نیشاندان() {
        지우기();
    }

    public void دەرخستە(String ناوەرۆک_نرخ) {
        for (int پێرست = 0; پێرست < ناوەرۆک_نرخ.length(); پێرست++) {
            char 문자 = ناوەرۆک_نرخ.charAt(پێرست);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= پانی) {
                가로 = 0;
                세로++;
            }
            if (세로 >= بەرزی) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * پانی + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * پانی + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, پانی, 문자들, 0, پانی * (بەرزی - 1));
        Arrays.fill(문자들, پانی * (بەرزی - 1), 문자들.length, ' ');
        세로 = بەرزی - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= پانی || 세로 < 0 || 세로 >= بەرزی) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

