// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 문자 ekrano. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int koloro = 7;

    static void 준비() {
        aparato.입출력바이트쓰기(0x3f9, 0);
        aparato.입출력바이트쓰기(0x3fb, 0x80);
        aparato.입출력바이트쓰기(0x3f8, 1);
        aparato.입출력바이트쓰기(0x3f9, 0);
        aparato.입출력바이트쓰기(0x3fb, 3);
        aparato.입출력바이트쓰기(0x3fa, 0xc7);
        aparato.입출력바이트쓰기(0x3fc, 0x0b);
        Forigi();
    }

    static void 직렬바이트(int Valoro) {
        int 횟수 = 100000;
        while ((aparato.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) aparato.입출력바이트쓰기(0x3f8, Valoro);
    }

    static void Forigi() {
        for (int indekso = 0; indekso < 2000; indekso++) {
            aparato.기억쓰기(0xb8000 + indekso * 2, 32);
            aparato.기억쓰기(0xb8001 + indekso * 2, koloro);
        }
        칸 = 0;
        Kursoro();
    }

    static void Kursoro() {
        aparato.입출력바이트쓰기(0x3d4, 14);
        aparato.입출력바이트쓰기(0x3d5, 칸 >> 8);
        aparato.입출력바이트쓰기(0x3d4, 15);
        aparato.입출력바이트쓰기(0x3d5, 칸 & 255);
    }

    static void 화면문자(int Valoro) {
        if (Valoro == 13) return;
        if (Valoro == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (Valoro == 8) {
            if (칸 > 0) {
                칸--;
                aparato.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            aparato.기억쓰기(0xb8000 + 칸 * 2, Valoro < 128 ? Valoro : '?');
            aparato.기억쓰기(0xb8001 + 칸 * 2, koloro);
            칸++;
        }
        if (칸 >= 2000) {
            for (int indekso = 0; indekso < 3840; indekso++)
                aparato.기억쓰기(0xb8000 + indekso, aparato.기억읽기(0xb80a0 + indekso));
            for (int indekso = 1920; indekso < 2000; indekso++) {
                aparato.기억쓰기(0xb8000 + indekso * 2, 32);
                aparato.기억쓰기(0xb8001 + indekso * 2, koloro);
            }
            칸 = 1920;
        }
        Kursoro();
    }

    static void 문자(int Valoro) {
        if (Valoro < 128) {
            if (Valoro == 10) 직렬바이트(13);
            직렬바이트(Valoro);
        } else if (Valoro < 2048) {
            직렬바이트(0xc0 | (Valoro >> 6));
            직렬바이트(0x80 | (Valoro & 63));
        } else {
            직렬바이트(0xe0 | (Valoro >> 12));
            직렬바이트(0x80 | ((Valoro >> 6) & 63));
            직렬바이트(0x80 | (Valoro & 63));
        }
        화면문자(Valoro);
    }

    static void Skribo(String enhavo) {
        for (int indekso = 0; indekso < enhavo.length(); indekso++) 문자(enhavo.charAt(indekso));
    }

    static void 수쓰기(int Valoro) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (Valoro < 0) 문자('-');
        else Valoro = -Valoro;
        int 자리 = 1000000000;
        boolean Ruli = false;
        while (자리 > 0) {
            int 숫자 = -(Valoro / 자리);
            if (숫자 != 0 || Ruli || 자리 == 1) {
                문자('0' + 숫자);
                Ruli = true;
            }
            Valoro %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((aparato.입출력바이트읽기(0x3fd) & 1) != 0) return aparato.입출력바이트읽기(0x3f8);
        return -1;
    }
}
