// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package متحده_عرب_امارات.JAreOS.پرده;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 پرده 모형이다. */
public final class لوښه_ښوون {
    public static final int پراخوالی = 80;
    public static final int جگوالی = 25;
    private final char[] 문자들 = new char[پراخوالی * جگوالی];
    private int 가로;
    private int 세로;

    public لوښه_ښوون() {
        ړنګول();
    }

    public void 출력(String منځپانګه_ارزښت) {
        for (int لړیال = 0; لړیال < منځپانګه_ارزښت.length(); لړیال++) {
            char 문자 = منځپانګه_ارزښت.charAt(لړیال);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= پراخوالی) {
                가로 = 0;
                세로++;
            }
            if (세로 >= جگوالی) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * پراخوالی + 가로];
    }

    public void ړنګول() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * پراخوالی + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, پراخوالی, 문자들, 0, پراخوالی * (جگوالی - 1));
        Arrays.fill(문자들, پراخوالی * (جگوالی - 1), 문자들.length, ' ');
        세로 = جگوالی - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= پراخوالی || 세로 < 0 || 세로 >= جگوالی) {
            throw new IllegalArgumentException("پرده 위치가 올바르지 않습니다.");
        }
    }
}

