// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 문자 화면. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int barba = 7;

    static void 준비() {
        grat.입출력바이트쓰기(0x3f9, 0);
        grat.입출력바이트쓰기(0x3fb, 0x80);
        grat.입출력바이트쓰기(0x3f8, 1);
        grat.입출력바이트쓰기(0x3f9, 0);
        grat.입출력바이트쓰기(0x3fb, 3);
        grat.입출력바이트쓰기(0x3fa, 0xc7);
        grat.입출력바이트쓰기(0x3fc, 0x0b);
        Zhašeć();
    }

    static void 직렬바이트(int Hódnota) {
        int 횟수 = 100000;
        while ((grat.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) grat.입출력바이트쓰기(0x3f8, Hódnota);
    }

    static void Zhašeć() {
        for (int 번호 = 0; 번호 < 2000; 번호++) {
            grat.기억쓰기(0xb8000 + 번호 * 2, 32);
            grat.기억쓰기(0xb8001 + 번호 * 2, barba);
        }
        칸 = 0;
        커서();
    }

    static void 커서() {
        grat.입출력바이트쓰기(0x3d4, 14);
        grat.입출력바이트쓰기(0x3d5, 칸 >> 8);
        grat.입출력바이트쓰기(0x3d4, 15);
        grat.입출력바이트쓰기(0x3d5, 칸 & 255);
    }

    static void 화면문자(int Hódnota) {
        if (Hódnota == 13) return;
        if (Hódnota == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (Hódnota == 8) {
            if (칸 > 0) {
                칸--;
                grat.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            grat.기억쓰기(0xb8000 + 칸 * 2, Hódnota < 128 ? Hódnota : '?');
            grat.기억쓰기(0xb8001 + 칸 * 2, barba);
            칸++;
        }
        if (칸 >= 2000) {
            for (int 번호 = 0; 번호 < 3840; 번호++)
                grat.기억쓰기(0xb8000 + 번호, grat.기억읽기(0xb80a0 + 번호));
            for (int 번호 = 1920; 번호 < 2000; 번호++) {
                grat.기억쓰기(0xb8000 + 번호 * 2, 32);
                grat.기억쓰기(0xb8001 + 번호 * 2, barba);
            }
            칸 = 1920;
        }
        커서();
    }

    static void 문자(int Hódnota) {
        if (Hódnota < 128) {
            if (Hódnota == 10) 직렬바이트(13);
            직렬바이트(Hódnota);
        } else if (Hódnota < 2048) {
            직렬바이트(0xc0 | (Hódnota >> 6));
            직렬바이트(0x80 | (Hódnota & 63));
        } else {
            직렬바이트(0xe0 | (Hódnota >> 12));
            직렬바이트(0x80 | ((Hódnota >> 6) & 63));
            직렬바이트(0x80 | (Hódnota & 63));
        }
        화면문자(Hódnota);
    }

    static void Pisać(String Wobsah) {
        for (int 번호 = 0; 번호 < Wobsah.length(); 번호++) 문자(Wobsah.charAt(번호));
    }

    static void 수쓰기(int Hódnota) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (Hódnota < 0) 문자('-');
        else Hódnota = -Hódnota;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Hódnota / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) {
                문자('0' + 숫자);
                시작 = true;
            }
            Hódnota %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((grat.입출력바이트읽기(0x3fd) & 1) != 0) return grat.입출력바이트읽기(0x3f8);
        return -1;
    }
}
