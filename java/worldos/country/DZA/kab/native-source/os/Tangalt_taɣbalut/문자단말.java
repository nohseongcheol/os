// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 asekkil Agdil. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int llun = 7;

    static void 준비() {
        Ibenk.입출력바이트쓰기(0x3f9, 0);
        Ibenk.입출력바이트쓰기(0x3fb, 0x80);
        Ibenk.입출력바이트쓰기(0x3f8, 1);
        Ibenk.입출력바이트쓰기(0x3f9, 0);
        Ibenk.입출력바이트쓰기(0x3fb, 3);
        Ibenk.입출력바이트쓰기(0x3fa, 0xc7);
        Ibenk.입출력바이트쓰기(0x3fc, 0x0b);
        Kkes();
    }

    static void 직렬바이트(int Azal) {
        int 횟수 = 100000;
        while ((Ibenk.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) Ibenk.입출력바이트쓰기(0x3f8, Azal);
    }

    static void Kkes() {
        for (int 번호 = 0; 번호 < 2000; 번호++) {
            Ibenk.기억쓰기(0xb8000 + 번호 * 2, 32);
            Ibenk.기억쓰기(0xb8001 + 번호 * 2, llun);
        }
        칸 = 0;
        Taḥnaccaḍt();
    }

    static void Taḥnaccaḍt() {
        Ibenk.입출력바이트쓰기(0x3d4, 14);
        Ibenk.입출력바이트쓰기(0x3d5, 칸 >> 8);
        Ibenk.입출력바이트쓰기(0x3d4, 15);
        Ibenk.입출력바이트쓰기(0x3d5, 칸 & 255);
    }

    static void 화면문자(int Azal) {
        if (Azal == 13) return;
        if (Azal == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (Azal == 8) {
            if (칸 > 0) {
                칸--;
                Ibenk.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            Ibenk.기억쓰기(0xb8000 + 칸 * 2, Azal < 128 ? Azal : '?');
            Ibenk.기억쓰기(0xb8001 + 칸 * 2, llun);
            칸++;
        }
        if (칸 >= 2000) {
            for (int 번호 = 0; 번호 < 3840; 번호++)
                Ibenk.기억쓰기(0xb8000 + 번호, Ibenk.기억읽기(0xb80a0 + 번호));
            for (int 번호 = 1920; 번호 < 2000; 번호++) {
                Ibenk.기억쓰기(0xb8000 + 번호 * 2, 32);
                Ibenk.기억쓰기(0xb8001 + 번호 * 2, llun);
            }
            칸 = 1920;
        }
        Taḥnaccaḍt();
    }

    static void asekkil(int Azal) {
        if (Azal < 128) {
            if (Azal == 10) 직렬바이트(13);
            직렬바이트(Azal);
        } else if (Azal < 2048) {
            직렬바이트(0xc0 | (Azal >> 6));
            직렬바이트(0x80 | (Azal & 63));
        } else {
            직렬바이트(0xe0 | (Azal >> 12));
            직렬바이트(0x80 | ((Azal >> 6) & 63));
            직렬바이트(0x80 | (Azal & 63));
        }
        화면문자(Azal);
    }

    static void 쓰기(String Agbur) {
        for (int 번호 = 0; 번호 < Agbur.length(); 번호++) asekkil(Agbur.charAt(번호));
    }

    static void 수쓰기(int Azal) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (Azal < 0) asekkil('-');
        else Azal = -Azal;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Azal / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) {
                asekkil('0' + 숫자);
                시작 = true;
            }
            Azal %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((Ibenk.입출력바이트읽기(0x3fd) & 1) != 0) return Ibenk.입출력바이트읽기(0x3f8);
        return -1;
    }
}
