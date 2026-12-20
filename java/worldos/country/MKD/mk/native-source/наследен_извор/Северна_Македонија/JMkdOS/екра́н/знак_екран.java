// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Северна_Македонија.JMkdOS.екра́н;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 екра́н 모형이다. */
public final class знак_екран {
    public static final int ширина = 80;
    public static final int висина = 25;
    private final char[] 문자들 = new char[ширина * висина];
    private int 가로;
    private int вертикала_позиционирање;

    public знак_екран() {
        избриши_внес();
    }

    public void излезен_податок(String Содржина_VALUE) {
        for (int INDEX = 0; INDEX < Содржина_VALUE.length(); INDEX++) {
            char 문자 = Содржина_VALUE.charAt(INDEX);
            if (문자 == '\n') {
                가로 = 0;
                вертикала_позиционирање++;
            } else {
                문자출력(가로++, вертикала_позиционирање, 문자);
            }
            if (가로 >= ширина) {
                가로 = 0;
                вертикала_позиционирање++;
            }
            if (вертикала_позиционирање >= висина) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int вертикала_позиционирање) {
        провери_позиционирање(가로, вертикала_позиционирање);
        return 문자들[вертикала_позиционирање * ширина + 가로];
    }

    public void избриши_внес() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        вертикала_позиционирање = 0;
    }

    private void 문자출력(int 가로, int вертикала_позиционирање, char 문자) {
        провери_позиционирање(가로, вертикала_позиционирање);
        문자들[вертикала_позиционирање * ширина + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, ширина, 문자들, 0, ширина * (висина - 1));
        Arrays.fill(문자들, ширина * (висина - 1), 문자들.length, ' ');
        вертикала_позиционирање = висина - 1;
    }

    private void провери_позиционирање(int 가로, int вертикала_позиционирање) {
        if (가로 < 0 || 가로 >= ширина || вертикала_позиционирање < 0 || вертикала_позиционирање >= висина) {
            throw new IllegalArgumentException("екра́н 위치가 올바르지 않습니다.");
        }
    }
}

