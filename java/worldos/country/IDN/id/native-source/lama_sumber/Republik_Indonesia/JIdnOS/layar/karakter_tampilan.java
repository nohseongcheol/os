// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Republik_Indonesia.JIdnOS.layar;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 layar 모형이다. */
public final class karakter_tampilan {
    public static final int lebar = 80;
    public static final int tinggi = 25;
    private final char[] 문자들 = new char[lebar * tinggi];
    private int 가로;
    private int Vertikal_posisi;

    public karakter_tampilan() {
        hapus_entri_c8dbc399();
    }

    public void keluaranTeks(String Isi_VALUE) {
        for (int INDEX = 0; INDEX < Isi_VALUE.length(); INDEX++) {
            char 문자 = Isi_VALUE.charAt(INDEX);
            if (문자 == '\n') {
                가로 = 0;
                Vertikal_posisi++;
            } else {
                cetak_karakter(가로++, Vertikal_posisi, 문자);
            }
            if (가로 >= lebar) {
                가로 = 0;
                Vertikal_posisi++;
            }
            if (Vertikal_posisi >= tinggi) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int Vertikal_posisi) {
        periksa_posisi(가로, Vertikal_posisi);
        return 문자들[Vertikal_posisi * lebar + 가로];
    }

    public void hapus_entri_c8dbc399() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        Vertikal_posisi = 0;
    }

    private void cetak_karakter(int 가로, int Vertikal_posisi, char 문자) {
        periksa_posisi(가로, Vertikal_posisi);
        문자들[Vertikal_posisi * lebar + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, lebar, 문자들, 0, lebar * (tinggi - 1));
        Arrays.fill(문자들, lebar * (tinggi - 1), 문자들.length, ' ');
        Vertikal_posisi = tinggi - 1;
    }

    private void periksa_posisi(int 가로, int Vertikal_posisi) {
        if (가로 < 0 || 가로 >= lebar || Vertikal_posisi < 0 || Vertikal_posisi >= tinggi) {
            throw new IllegalArgumentException("layar 위치가 올바르지 않습니다.");
        }
    }
}

