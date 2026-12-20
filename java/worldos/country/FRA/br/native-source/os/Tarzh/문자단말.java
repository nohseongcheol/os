// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 문자 Skramm. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int liv = 7;

    static void 준비() {
        Trobarzhell.입출력바이트쓰기(0x3f9, 0);
        Trobarzhell.입출력바이트쓰기(0x3fb, 0x80);
        Trobarzhell.입출력바이트쓰기(0x3f8, 1);
        Trobarzhell.입출력바이트쓰기(0x3f9, 0);
        Trobarzhell.입출력바이트쓰기(0x3fb, 3);
        Trobarzhell.입출력바이트쓰기(0x3fa, 0xc7);
        Trobarzhell.입출력바이트쓰기(0x3fc, 0x0b);
        Dilemel();
    }

    static void 직렬바이트(int Talvoud) {
        int 횟수 = 100000;
        while ((Trobarzhell.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) Trobarzhell.입출력바이트쓰기(0x3f8, Talvoud);
    }

    static void Dilemel() {
        for (int 번호 = 0; 번호 < 2000; 번호++) {
            Trobarzhell.기억쓰기(0xb8000 + 번호 * 2, 32);
            Trobarzhell.기억쓰기(0xb8001 + 번호 * 2, liv);
        }
        칸 = 0;
        커서();
    }

    static void 커서() {
        Trobarzhell.입출력바이트쓰기(0x3d4, 14);
        Trobarzhell.입출력바이트쓰기(0x3d5, 칸 >> 8);
        Trobarzhell.입출력바이트쓰기(0x3d4, 15);
        Trobarzhell.입출력바이트쓰기(0x3d5, 칸 & 255);
    }

    static void 화면문자(int Talvoud) {
        if (Talvoud == 13) return;
        if (Talvoud == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (Talvoud == 8) {
            if (칸 > 0) {
                칸--;
                Trobarzhell.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            Trobarzhell.기억쓰기(0xb8000 + 칸 * 2, Talvoud < 128 ? Talvoud : '?');
            Trobarzhell.기억쓰기(0xb8001 + 칸 * 2, liv);
            칸++;
        }
        if (칸 >= 2000) {
            for (int 번호 = 0; 번호 < 3840; 번호++)
                Trobarzhell.기억쓰기(0xb8000 + 번호, Trobarzhell.기억읽기(0xb80a0 + 번호));
            for (int 번호 = 1920; 번호 < 2000; 번호++) {
                Trobarzhell.기억쓰기(0xb8000 + 번호 * 2, 32);
                Trobarzhell.기억쓰기(0xb8001 + 번호 * 2, liv);
            }
            칸 = 1920;
        }
        커서();
    }

    static void 문자(int Talvoud) {
        if (Talvoud < 128) {
            if (Talvoud == 10) 직렬바이트(13);
            직렬바이트(Talvoud);
        } else if (Talvoud < 2048) {
            직렬바이트(0xc0 | (Talvoud >> 6));
            직렬바이트(0x80 | (Talvoud & 63));
        } else {
            직렬바이트(0xe0 | (Talvoud >> 12));
            직렬바이트(0x80 | ((Talvoud >> 6) & 63));
            직렬바이트(0x80 | (Talvoud & 63));
        }
        화면문자(Talvoud);
    }

    static void Skrivañ(String Endalc_had) {
        for (int 번호 = 0; 번호 < Endalc_had.length(); 번호++) 문자(Endalc_had.charAt(번호));
    }

    static void 수쓰기(int Talvoud) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (Talvoud < 0) 문자('-');
        else Talvoud = -Talvoud;
        int 자리 = 1000000000;
        boolean Seveniñ_2 = false;
        while (자리 > 0) {
            int 숫자 = -(Talvoud / 자리);
            if (숫자 != 0 || Seveniñ_2 || 자리 == 1) {
                문자('0' + 숫자);
                Seveniñ_2 = true;
            }
            Talvoud %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((Trobarzhell.입출력바이트읽기(0x3fd) & 1) != 0) return Trobarzhell.입출력바이트읽기(0x3f8);
        return -1;
    }
}
