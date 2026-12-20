// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.scherm;

import java.util.Arrays;

/** VGA Tekens 방식과 같은 80x25 Tekens scherm 모형이다. */
public final class teken_weergeven {
    public static final int breedte = 80;
    public static final int hoogte_WAARDE = 25;
    private final char[] tekenwaarden = new char[breedte * hoogte_WAARDE];
    private int horizontalePositie;
    private int Verticaal_functie;

    public teken_weergeven() {
        wissen_invoer();
    }

    public void tekstuitvoer(String Inhoud_WAARDE) {
        for (int INDEX = 0; INDEX < Inhoud_WAARDE.length(); INDEX++) {
            char Tekens = Inhoud_WAARDE.charAt(INDEX);
            if (Tekens == '\n') {
                horizontalePositie = 0;
                Verticaal_functie++;
            } else {
                afdrukken_teken(horizontalePositie++, Verticaal_functie, Tekens);
            }
            if (horizontalePositie >= breedte) {
                horizontalePositie = 0;
                Verticaal_functie++;
            }
            if (Verticaal_functie >= hoogte_WAARDE) {
                schuifOmhoog();
            }
        }
    }

    public char Tekens(int horizontalePositie, int Verticaal_functie) {
        bevestigen_functie(horizontalePositie, Verticaal_functie);
        return tekenwaarden[Verticaal_functie * breedte + horizontalePositie];
    }

    public void wissen_invoer() {
        Arrays.fill(tekenwaarden, ' ');
        horizontalePositie = 0;
        Verticaal_functie = 0;
    }

    private void afdrukken_teken(int horizontalePositie, int Verticaal_functie, char Tekens) {
        bevestigen_functie(horizontalePositie, Verticaal_functie);
        tekenwaarden[Verticaal_functie * breedte + horizontalePositie] = Tekens;
    }

    private void schuifOmhoog() {
        System.arraycopy(tekenwaarden, breedte, tekenwaarden, 0, breedte * (hoogte_WAARDE - 1));
        Arrays.fill(tekenwaarden, breedte * (hoogte_WAARDE - 1), tekenwaarden.length, ' ');
        Verticaal_functie = hoogte_WAARDE - 1;
    }

    private void bevestigen_functie(int horizontalePositie, int Verticaal_functie) {
        if (horizontalePositie < 0 || horizontalePositie >= breedte || Verticaal_functie < 0 || Verticaal_functie >= hoogte_WAARDE) {
            throw new IllegalArgumentException("scherm 위치가 올바르지 않습니다.");
        }
    }
}

