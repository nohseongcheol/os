// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 čálamearka šearbma. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int ivdni = 7;

    static void 준비() {
        장치.입출력바이트쓰기(0x3f9, 0);
        장치.입출력바이트쓰기(0x3fb, 0x80);
        장치.입출력바이트쓰기(0x3f8, 1);
        장치.입출력바이트쓰기(0x3f9, 0);
        장치.입출력바이트쓰기(0x3fb, 3);
        장치.입출력바이트쓰기(0x3fa, 0xc7);
        장치.입출력바이트쓰기(0x3fc, 0x0b);
        지우기();
    }

    static void 직렬바이트(int Árvu) {
        int 횟수 = 100000;
        while ((장치.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) 장치.입출력바이트쓰기(0x3f8, Árvu);
    }

    static void 지우기() {
        for (int 번호 = 0; 번호 < 2000; 번호++) {
            장치.기억쓰기(0xb8000 + 번호 * 2, 32);
            장치.기억쓰기(0xb8001 + 번호 * 2, ivdni);
        }
        칸 = 0;
        커서();
    }

    static void 커서() {
        장치.입출력바이트쓰기(0x3d4, 14);
        장치.입출력바이트쓰기(0x3d5, 칸 >> 8);
        장치.입출력바이트쓰기(0x3d4, 15);
        장치.입출력바이트쓰기(0x3d5, 칸 & 255);
    }

    static void 화면문자(int Árvu) {
        if (Árvu == 13) return;
        if (Árvu == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (Árvu == 8) {
            if (칸 > 0) {
                칸--;
                장치.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            장치.기억쓰기(0xb8000 + 칸 * 2, Árvu < 128 ? Árvu : '?');
            장치.기억쓰기(0xb8001 + 칸 * 2, ivdni);
            칸++;
        }
        if (칸 >= 2000) {
            for (int 번호 = 0; 번호 < 3840; 번호++)
                장치.기억쓰기(0xb8000 + 번호, 장치.기억읽기(0xb80a0 + 번호));
            for (int 번호 = 1920; 번호 < 2000; 번호++) {
                장치.기억쓰기(0xb8000 + 번호 * 2, 32);
                장치.기억쓰기(0xb8001 + 번호 * 2, ivdni);
            }
            칸 = 1920;
        }
        커서();
    }

    static void čálamearka(int Árvu) {
        if (Árvu < 128) {
            if (Árvu == 10) 직렬바이트(13);
            직렬바이트(Árvu);
        } else if (Árvu < 2048) {
            직렬바이트(0xc0 | (Árvu >> 6));
            직렬바이트(0x80 | (Árvu & 63));
        } else {
            직렬바이트(0xe0 | (Árvu >> 12));
            직렬바이트(0x80 | ((Árvu >> 6) & 63));
            직렬바이트(0x80 | (Árvu & 63));
        }
        화면문자(Árvu);
    }

    static void Čále(String sisdoallu) {
        for (int 번호 = 0; 번호 < sisdoallu.length(); 번호++) čálamearka(sisdoallu.charAt(번호));
    }

    static void 수쓰기(int Árvu) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (Árvu < 0) čálamearka('-');
        else Árvu = -Árvu;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Árvu / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) {
                čálamearka('0' + 숫자);
                시작 = true;
            }
            Árvu %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((장치.입출력바이트읽기(0x3fd) & 1) != 0) return 장치.입출력바이트읽기(0x3f8);
        return -1;
    }
}
