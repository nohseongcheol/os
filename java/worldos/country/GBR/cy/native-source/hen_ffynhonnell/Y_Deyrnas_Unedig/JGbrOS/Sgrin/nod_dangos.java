// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Y_Deyrnas_Unedig.JGbrOS.Sgrin;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 Sgrin 모형이다. */
public final class nod_dangos {
    public static final int lled = 80;
    public static final int uchder = 25;
    private final char[] 문자들 = new char[lled * uchder];
    private int 가로;
    private int Ar_i_fyny_safle;

    public nod_dangos() {
        Dileu();
    }

    public void Allbwn(String Cynnwys_VALUE) {
        for (int INDEX = 0; INDEX < Cynnwys_VALUE.length(); INDEX++) {
            char 문자 = Cynnwys_VALUE.charAt(INDEX);
            if (문자 == '\n') {
                가로 = 0;
                Ar_i_fyny_safle++;
            } else {
                문자출력(가로++, Ar_i_fyny_safle, 문자);
            }
            if (가로 >= lled) {
                가로 = 0;
                Ar_i_fyny_safle++;
            }
            if (Ar_i_fyny_safle >= uchder) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int Ar_i_fyny_safle) {
        dilysu_safle(가로, Ar_i_fyny_safle);
        return 문자들[Ar_i_fyny_safle * lled + 가로];
    }

    public void Dileu() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        Ar_i_fyny_safle = 0;
    }

    private void 문자출력(int 가로, int Ar_i_fyny_safle, char 문자) {
        dilysu_safle(가로, Ar_i_fyny_safle);
        문자들[Ar_i_fyny_safle * lled + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, lled, 문자들, 0, lled * (uchder - 1));
        Arrays.fill(문자들, lled * (uchder - 1), 문자들.length, ' ');
        Ar_i_fyny_safle = uchder - 1;
    }

    private void dilysu_safle(int 가로, int Ar_i_fyny_safle) {
        if (가로 < 0 || 가로 >= lled || Ar_i_fyny_safle < 0 || Ar_i_fyny_safle >= uchder) {
            throw new IllegalArgumentException("Sgrin 위치가 올바르지 않습니다.");
        }
    }
}

