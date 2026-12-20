// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 문자 화면. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int Farba = 7;

    static void 준비() {
        Maszina.입출력바이트쓰기(0x3f9, 0);
        Maszina.입출력바이트쓰기(0x3fb, 0x80);
        Maszina.입출력바이트쓰기(0x3f8, 1);
        Maszina.입출력바이트쓰기(0x3f9, 0);
        Maszina.입출력바이트쓰기(0x3fb, 3);
        Maszina.입출력바이트쓰기(0x3fa, 0xc7);
        Maszina.입출력바이트쓰기(0x3fc, 0x0b);
        지우기();
    }

    static void 직렬바이트(int Werta) {
        int 횟수 = 100000;
        while ((Maszina.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) Maszina.입출력바이트쓰기(0x3f8, Werta);
    }

    static void 지우기() {
        for (int 번호 = 0; 번호 < 2000; 번호++) {
            Maszina.기억쓰기(0xb8000 + 번호 * 2, 32);
            Maszina.기억쓰기(0xb8001 + 번호 * 2, Farba);
        }
        칸 = 0;
        커서();
    }

    static void 커서() {
        Maszina.입출력바이트쓰기(0x3d4, 14);
        Maszina.입출력바이트쓰기(0x3d5, 칸 >> 8);
        Maszina.입출력바이트쓰기(0x3d4, 15);
        Maszina.입출력바이트쓰기(0x3d5, 칸 & 255);
    }

    static void 화면문자(int Werta) {
        if (Werta == 13) return;
        if (Werta == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (Werta == 8) {
            if (칸 > 0) {
                칸--;
                Maszina.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            Maszina.기억쓰기(0xb8000 + 칸 * 2, Werta < 128 ? Werta : '?');
            Maszina.기억쓰기(0xb8001 + 칸 * 2, Farba);
            칸++;
        }
        if (칸 >= 2000) {
            for (int 번호 = 0; 번호 < 3840; 번호++)
                Maszina.기억쓰기(0xb8000 + 번호, Maszina.기억읽기(0xb80a0 + 번호));
            for (int 번호 = 1920; 번호 < 2000; 번호++) {
                Maszina.기억쓰기(0xb8000 + 번호 * 2, 32);
                Maszina.기억쓰기(0xb8001 + 번호 * 2, Farba);
            }
            칸 = 1920;
        }
        커서();
    }

    static void 문자(int Werta) {
        if (Werta < 128) {
            if (Werta == 10) 직렬바이트(13);
            직렬바이트(Werta);
        } else if (Werta < 2048) {
            직렬바이트(0xc0 | (Werta >> 6));
            직렬바이트(0x80 | (Werta & 63));
        } else {
            직렬바이트(0xe0 | (Werta >> 12));
            직렬바이트(0x80 | ((Werta >> 6) & 63));
            직렬바이트(0x80 | (Werta & 63));
        }
        화면문자(Werta);
    }

    static void 쓰기(String Zawartość) {
        for (int 번호 = 0; 번호 < Zawartość.length(); 번호++) 문자(Zawartość.charAt(번호));
    }

    static void 수쓰기(int Werta) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (Werta < 0) 문자('-');
        else Werta = -Werta;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Werta / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) {
                문자('0' + 숫자);
                시작 = true;
            }
            Werta %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((Maszina.입출력바이트읽기(0x3fd) & 1) != 0) return Maszina.입출력바이트읽기(0x3f8);
        return -1;
    }
}
