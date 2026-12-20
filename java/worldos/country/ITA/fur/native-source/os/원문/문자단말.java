// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 문자 Schermi. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int colôr = 7;

    static void 준비() {
        Dispositîf.입출력바이트쓰기(0x3f9, 0);
        Dispositîf.입출력바이트쓰기(0x3fb, 0x80);
        Dispositîf.입출력바이트쓰기(0x3f8, 1);
        Dispositîf.입출력바이트쓰기(0x3f9, 0);
        Dispositîf.입출력바이트쓰기(0x3fb, 3);
        Dispositîf.입출력바이트쓰기(0x3fa, 0xc7);
        Dispositîf.입출력바이트쓰기(0x3fc, 0x0b);
        지우기();
    }

    static void 직렬바이트(int Valôr) {
        int 횟수 = 100000;
        while ((Dispositîf.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) Dispositîf.입출력바이트쓰기(0x3f8, Valôr);
    }

    static void 지우기() {
        for (int 번호 = 0; 번호 < 2000; 번호++) {
            Dispositîf.기억쓰기(0xb8000 + 번호 * 2, 32);
            Dispositîf.기억쓰기(0xb8001 + 번호 * 2, colôr);
        }
        칸 = 0;
        Cursôr();
    }

    static void Cursôr() {
        Dispositîf.입출력바이트쓰기(0x3d4, 14);
        Dispositîf.입출력바이트쓰기(0x3d5, 칸 >> 8);
        Dispositîf.입출력바이트쓰기(0x3d4, 15);
        Dispositîf.입출력바이트쓰기(0x3d5, 칸 & 255);
    }

    static void 화면문자(int Valôr) {
        if (Valôr == 13) return;
        if (Valôr == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (Valôr == 8) {
            if (칸 > 0) {
                칸--;
                Dispositîf.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            Dispositîf.기억쓰기(0xb8000 + 칸 * 2, Valôr < 128 ? Valôr : '?');
            Dispositîf.기억쓰기(0xb8001 + 칸 * 2, colôr);
            칸++;
        }
        if (칸 >= 2000) {
            for (int 번호 = 0; 번호 < 3840; 번호++)
                Dispositîf.기억쓰기(0xb8000 + 번호, Dispositîf.기억읽기(0xb80a0 + 번호));
            for (int 번호 = 1920; 번호 < 2000; 번호++) {
                Dispositîf.기억쓰기(0xb8000 + 번호 * 2, 32);
                Dispositîf.기억쓰기(0xb8001 + 번호 * 2, colôr);
            }
            칸 = 1920;
        }
        Cursôr();
    }

    static void 문자(int Valôr) {
        if (Valôr < 128) {
            if (Valôr == 10) 직렬바이트(13);
            직렬바이트(Valôr);
        } else if (Valôr < 2048) {
            직렬바이트(0xc0 | (Valôr >> 6));
            직렬바이트(0x80 | (Valôr & 63));
        } else {
            직렬바이트(0xe0 | (Valôr >> 12));
            직렬바이트(0x80 | ((Valôr >> 6) & 63));
            직렬바이트(0x80 | (Valôr & 63));
        }
        화면문자(Valôr);
    }

    static void Scrivi(String 내용) {
        for (int 번호 = 0; 번호 < 내용.length(); 번호++) 문자(내용.charAt(번호));
    }

    static void 수쓰기(int Valôr) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (Valôr < 0) 문자('-');
        else Valôr = -Valôr;
        int 자리 = 1000000000;
        boolean Eseguis = false;
        while (자리 > 0) {
            int 숫자 = -(Valôr / 자리);
            if (숫자 != 0 || Eseguis || 자리 == 1) {
                문자('0' + 숫자);
                Eseguis = true;
            }
            Valôr %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((Dispositîf.입출력바이트읽기(0x3fd) & 1) != 0) return Dispositîf.입출력바이트읽기(0x3f8);
        return -1;
    }
}
