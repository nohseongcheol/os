// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 문자 화면. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int barwa = 7;

    static void 준비() {
        rěd.입출력바이트쓰기(0x3f9, 0);
        rěd.입출력바이트쓰기(0x3fb, 0x80);
        rěd.입출력바이트쓰기(0x3f8, 1);
        rěd.입출력바이트쓰기(0x3f9, 0);
        rěd.입출력바이트쓰기(0x3fb, 3);
        rěd.입출력바이트쓰기(0x3fa, 0xc7);
        rěd.입출력바이트쓰기(0x3fc, 0x0b);
        Lašowaś();
    }

    static void 직렬바이트(int Gódnota) {
        int 횟수 = 100000;
        while ((rěd.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) rěd.입출력바이트쓰기(0x3f8, Gódnota);
    }

    static void Lašowaś() {
        for (int 번호 = 0; 번호 < 2000; 번호++) {
            rěd.기억쓰기(0xb8000 + 번호 * 2, 32);
            rěd.기억쓰기(0xb8001 + 번호 * 2, barwa);
        }
        칸 = 0;
        커서();
    }

    static void 커서() {
        rěd.입출력바이트쓰기(0x3d4, 14);
        rěd.입출력바이트쓰기(0x3d5, 칸 >> 8);
        rěd.입출력바이트쓰기(0x3d4, 15);
        rěd.입출력바이트쓰기(0x3d5, 칸 & 255);
    }

    static void 화면문자(int Gódnota) {
        if (Gódnota == 13) return;
        if (Gódnota == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (Gódnota == 8) {
            if (칸 > 0) {
                칸--;
                rěd.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            rěd.기억쓰기(0xb8000 + 칸 * 2, Gódnota < 128 ? Gódnota : '?');
            rěd.기억쓰기(0xb8001 + 칸 * 2, barwa);
            칸++;
        }
        if (칸 >= 2000) {
            for (int 번호 = 0; 번호 < 3840; 번호++)
                rěd.기억쓰기(0xb8000 + 번호, rěd.기억읽기(0xb80a0 + 번호));
            for (int 번호 = 1920; 번호 < 2000; 번호++) {
                rěd.기억쓰기(0xb8000 + 번호 * 2, 32);
                rěd.기억쓰기(0xb8001 + 번호 * 2, barwa);
            }
            칸 = 1920;
        }
        커서();
    }

    static void 문자(int Gódnota) {
        if (Gódnota < 128) {
            if (Gódnota == 10) 직렬바이트(13);
            직렬바이트(Gódnota);
        } else if (Gódnota < 2048) {
            직렬바이트(0xc0 | (Gódnota >> 6));
            직렬바이트(0x80 | (Gódnota & 63));
        } else {
            직렬바이트(0xe0 | (Gódnota >> 12));
            직렬바이트(0x80 | ((Gódnota >> 6) & 63));
            직렬바이트(0x80 | (Gódnota & 63));
        }
        화면문자(Gódnota);
    }

    static void 쓰기(String Wopśimjeśe) {
        for (int 번호 = 0; 번호 < Wopśimjeśe.length(); 번호++) 문자(Wopśimjeśe.charAt(번호));
    }

    static void 수쓰기(int Gódnota) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (Gódnota < 0) 문자('-');
        else Gódnota = -Gódnota;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Gódnota / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) {
                문자('0' + 숫자);
                시작 = true;
            }
            Gódnota %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((rěd.입출력바이트읽기(0x3fd) & 1) != 0) return rěd.입출력바이트읽기(0x3f8);
        return -1;
    }
}
