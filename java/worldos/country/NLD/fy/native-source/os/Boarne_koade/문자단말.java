// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 문자 화면. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int kleur = 7;

    static void 준비() {
        Apparaat.입출력바이트쓰기(0x3f9, 0);
        Apparaat.입출력바이트쓰기(0x3fb, 0x80);
        Apparaat.입출력바이트쓰기(0x3f8, 1);
        Apparaat.입출력바이트쓰기(0x3f9, 0);
        Apparaat.입출력바이트쓰기(0x3fb, 3);
        Apparaat.입출력바이트쓰기(0x3fa, 0xc7);
        Apparaat.입출력바이트쓰기(0x3fc, 0x0b);
        지우기();
    }

    static void 직렬바이트(int Wearde) {
        int 횟수 = 100000;
        while ((Apparaat.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) Apparaat.입출력바이트쓰기(0x3f8, Wearde);
    }

    static void 지우기() {
        for (int 번호 = 0; 번호 < 2000; 번호++) {
            Apparaat.기억쓰기(0xb8000 + 번호 * 2, 32);
            Apparaat.기억쓰기(0xb8001 + 번호 * 2, kleur);
        }
        칸 = 0;
        커서();
    }

    static void 커서() {
        Apparaat.입출력바이트쓰기(0x3d4, 14);
        Apparaat.입출력바이트쓰기(0x3d5, 칸 >> 8);
        Apparaat.입출력바이트쓰기(0x3d4, 15);
        Apparaat.입출력바이트쓰기(0x3d5, 칸 & 255);
    }

    static void 화면문자(int Wearde) {
        if (Wearde == 13) return;
        if (Wearde == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (Wearde == 8) {
            if (칸 > 0) {
                칸--;
                Apparaat.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            Apparaat.기억쓰기(0xb8000 + 칸 * 2, Wearde < 128 ? Wearde : '?');
            Apparaat.기억쓰기(0xb8001 + 칸 * 2, kleur);
            칸++;
        }
        if (칸 >= 2000) {
            for (int 번호 = 0; 번호 < 3840; 번호++)
                Apparaat.기억쓰기(0xb8000 + 번호, Apparaat.기억읽기(0xb80a0 + 번호));
            for (int 번호 = 1920; 번호 < 2000; 번호++) {
                Apparaat.기억쓰기(0xb8000 + 번호 * 2, 32);
                Apparaat.기억쓰기(0xb8001 + 번호 * 2, kleur);
            }
            칸 = 1920;
        }
        커서();
    }

    static void 문자(int Wearde) {
        if (Wearde < 128) {
            if (Wearde == 10) 직렬바이트(13);
            직렬바이트(Wearde);
        } else if (Wearde < 2048) {
            직렬바이트(0xc0 | (Wearde >> 6));
            직렬바이트(0x80 | (Wearde & 63));
        } else {
            직렬바이트(0xe0 | (Wearde >> 12));
            직렬바이트(0x80 | ((Wearde >> 6) & 63));
            직렬바이트(0x80 | (Wearde & 63));
        }
        화면문자(Wearde);
    }

    static void Skriuwe(String Ynhâld) {
        for (int 번호 = 0; 번호 < Ynhâld.length(); 번호++) 문자(Ynhâld.charAt(번호));
    }

    static void 수쓰기(int Wearde) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (Wearde < 0) 문자('-');
        else Wearde = -Wearde;
        int 자리 = 1000000000;
        boolean Start = false;
        while (자리 > 0) {
            int 숫자 = -(Wearde / 자리);
            if (숫자 != 0 || Start || 자리 == 1) {
                문자('0' + 숫자);
                Start = true;
            }
            Wearde %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((Apparaat.입출력바이트읽기(0x3fd) & 1) != 0) return Apparaat.입출력바이트읽기(0x3f8);
        return -1;
    }
}
