// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Қазақстан.JKazOS.бейнебет;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 бейнебет 모형이다. */
public final class таңба_дисплей {
    public static final int ені = 80;
    public static final int биіктік = 25;
    private final char[] 문자들 = new char[ені * биіктік];
    private int 가로;
    private int Тік_лауазым;

    public таңба_дисплей() {
        өшіру_енгізу();
    }

    public void Шығысы(String мазмұн_мән) {
        for (int индекс = 0; индекс < мазмұн_мән.length(); индекс++) {
            char 문자 = мазмұн_мән.charAt(индекс);
            if (문자 == '\n') {
                가로 = 0;
                Тік_лауазым++;
            } else {
                문자출력(가로++, Тік_лауазым, 문자);
            }
            if (가로 >= ені) {
                가로 = 0;
                Тік_лауазым++;
            }
            if (Тік_лауазым >= биіктік) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int Тік_лауазым) {
        тексеру_лауазым(가로, Тік_лауазым);
        return 문자들[Тік_лауазым * ені + 가로];
    }

    public void өшіру_енгізу() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        Тік_лауазым = 0;
    }

    private void 문자출력(int 가로, int Тік_лауазым, char 문자) {
        тексеру_лауазым(가로, Тік_лауазым);
        문자들[Тік_лауазым * ені + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, ені, 문자들, 0, ені * (биіктік - 1));
        Arrays.fill(문자들, ені * (биіктік - 1), 문자들.length, ' ');
        Тік_лауазым = биіктік - 1;
    }

    private void тексеру_лауазым(int 가로, int Тік_лауазым) {
        if (가로 < 0 || 가로 >= ені || Тік_лауазым < 0 || Тік_лауазым >= биіктік) {
            throw new IllegalArgumentException("бейнебет 위치가 올바르지 않습니다.");
        }
    }
}

