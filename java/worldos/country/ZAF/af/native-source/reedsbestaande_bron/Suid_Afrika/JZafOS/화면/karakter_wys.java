// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Suid_Afrika.JZafOS.화면;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 화면 모형이다. */
public final class karakter_wys {
    public static final int breedte = 80;
    public static final int hoogte = 25;
    private final char[] 문자들 = new char[breedte * hoogte];
    private int 가로;
    private int Vertikaal_plaas;

    public karakter_wys() {
        vee_uit_inskrywing();
    }

    public void Afvoer(String Inhoud_VALUE) {
        for (int INDEX = 0; INDEX < Inhoud_VALUE.length(); INDEX++) {
            char 문자 = Inhoud_VALUE.charAt(INDEX);
            if (문자 == '\n') {
                가로 = 0;
                Vertikaal_plaas++;
            } else {
                문자출력(가로++, Vertikaal_plaas, 문자);
            }
            if (가로 >= breedte) {
                가로 = 0;
                Vertikaal_plaas++;
            }
            if (Vertikaal_plaas >= hoogte) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int Vertikaal_plaas) {
        verifieer_plaas(가로, Vertikaal_plaas);
        return 문자들[Vertikaal_plaas * breedte + 가로];
    }

    public void vee_uit_inskrywing() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        Vertikaal_plaas = 0;
    }

    private void 문자출력(int 가로, int Vertikaal_plaas, char 문자) {
        verifieer_plaas(가로, Vertikaal_plaas);
        문자들[Vertikaal_plaas * breedte + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, breedte, 문자들, 0, breedte * (hoogte - 1));
        Arrays.fill(문자들, breedte * (hoogte - 1), 문자들.length, ' ');
        Vertikaal_plaas = hoogte - 1;
    }

    private void verifieer_plaas(int 가로, int Vertikaal_plaas) {
        if (가로 < 0 || 가로 >= breedte || Vertikaal_plaas < 0 || Vertikaal_plaas >= hoogte) {
            throw new IllegalArgumentException("화면 위치가 올바르지 않습니다.");
        }
    }
}

