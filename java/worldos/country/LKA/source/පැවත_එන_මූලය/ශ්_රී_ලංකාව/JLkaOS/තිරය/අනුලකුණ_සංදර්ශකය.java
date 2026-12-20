// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ශ්_රී_ලංකාව.JLkaOS.තිරය;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 තිරය 모형이다. */
public final class අනුලකුණ_සංදර්ශකය {
    public static final int පළල = 80;
    public static final int උස = 25;
    private final char[] 문자들 = new char[පළල * උස];
    private int 가로;
    private int 세로;

    public අනුලකුණ_සංදර්ශකය() {
        지우기();
    }

    public void 출력(String අන්තර්ගතය_අගය) {
        for (int සූචිය = 0; සූචිය < අන්තර්ගතය_අගය.length(); සූචිය++) {
            char 문자 = අන්තර්ගතය_අගය.charAt(සූචිය);
            if (문자 == '\n') {
                가로 = 0;
                세로++;
            } else {
                문자출력(가로++, 세로, 문자);
            }
            if (가로 >= පළල) {
                가로 = 0;
                세로++;
            }
            if (세로 >= උස) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int 세로) {
        위치확인(가로, 세로);
        return 문자들[세로 * පළල + 가로];
    }

    public void 지우기() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        세로 = 0;
    }

    private void 문자출력(int 가로, int 세로, char 문자) {
        위치확인(가로, 세로);
        문자들[세로 * පළල + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, පළල, 문자들, 0, පළල * (උස - 1));
        Arrays.fill(문자들, පළල * (උස - 1), 문자들.length, ' ');
        세로 = උස - 1;
    }

    private void 위치확인(int 가로, int 세로) {
        if (가로 < 0 || 가로 >= පළල || 세로 < 0 || 세로 >= උස) {
            throw new IllegalArgumentException("තිරය 위치가 올바르지 않습니다.");
        }
    }
}

