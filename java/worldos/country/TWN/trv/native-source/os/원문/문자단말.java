// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 문자 화면. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int 색 = 7;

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

    static void 직렬바이트(int brihan_sspug) {
        int 횟수 = 100000;
        while ((장치.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) 장치.입출력바이트쓰기(0x3f8, brihan_sspug);
    }

    static void 지우기() {
        for (int 번호 = 0; 번호 < 2000; 번호++) {
            장치.기억쓰기(0xb8000 + 번호 * 2, 32);
            장치.기억쓰기(0xb8001 + 번호 * 2, 색);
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

    static void 화면문자(int brihan_sspug) {
        if (brihan_sspug == 13) return;
        if (brihan_sspug == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (brihan_sspug == 8) {
            if (칸 > 0) {
                칸--;
                장치.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            장치.기억쓰기(0xb8000 + 칸 * 2, brihan_sspug < 128 ? brihan_sspug : '?');
            장치.기억쓰기(0xb8001 + 칸 * 2, 색);
            칸++;
        }
        if (칸 >= 2000) {
            for (int 번호 = 0; 번호 < 3840; 번호++)
                장치.기억쓰기(0xb8000 + 번호, 장치.기억읽기(0xb80a0 + 번호));
            for (int 번호 = 1920; 번호 < 2000; 번호++) {
                장치.기억쓰기(0xb8000 + 번호 * 2, 32);
                장치.기억쓰기(0xb8001 + 번호 * 2, 색);
            }
            칸 = 1920;
        }
        커서();
    }

    static void 문자(int brihan_sspug) {
        if (brihan_sspug < 128) {
            if (brihan_sspug == 10) 직렬바이트(13);
            직렬바이트(brihan_sspug);
        } else if (brihan_sspug < 2048) {
            직렬바이트(0xc0 | (brihan_sspug >> 6));
            직렬바이트(0x80 | (brihan_sspug & 63));
        } else {
            직렬바이트(0xe0 | (brihan_sspug >> 12));
            직렬바이트(0x80 | ((brihan_sspug >> 6) & 63));
            직렬바이트(0x80 | (brihan_sspug & 63));
        }
        화면문자(brihan_sspug);
    }

    static void 쓰기(String 내용) {
        for (int 번호 = 0; 번호 < 내용.length(); 번호++) 문자(내용.charAt(번호));
    }

    static void 수쓰기(int brihan_sspug) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (brihan_sspug < 0) 문자('-');
        else brihan_sspug = -brihan_sspug;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(brihan_sspug / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) {
                문자('0' + 숫자);
                시작 = true;
            }
            brihan_sspug %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((장치.입출력바이트읽기(0x3fd) & 1) != 0) return 장치.입출력바이트읽기(0x3f8);
        return -1;
    }
}
