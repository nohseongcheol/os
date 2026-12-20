// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 직렬 출력과 VGA 80x25 문자 Pantalla. 한글은 직렬 단말에 UTF-8로 출력한다. */
public final class 문자단말 {
    static int 칸 = 0;
    static int color = 7;

    static void 준비() {
        Preséu.입출력바이트쓰기(0x3f9, 0);
        Preséu.입출력바이트쓰기(0x3fb, 0x80);
        Preséu.입출력바이트쓰기(0x3f8, 1);
        Preséu.입출력바이트쓰기(0x3f9, 0);
        Preséu.입출력바이트쓰기(0x3fb, 3);
        Preséu.입출력바이트쓰기(0x3fa, 0xc7);
        Preséu.입출력바이트쓰기(0x3fc, 0x0b);
        지우기();
    }

    static void 직렬바이트(int Valor) {
        int 횟수 = 100000;
        while ((Preséu.입출력바이트읽기(0x3fd) & 0x20) == 0 && 횟수 > 0) 횟수--;
        if (횟수 > 0) Preséu.입출력바이트쓰기(0x3f8, Valor);
    }

    static void 지우기() {
        for (int 번호 = 0; 번호 < 2000; 번호++) {
            Preséu.기억쓰기(0xb8000 + 번호 * 2, 32);
            Preséu.기억쓰기(0xb8001 + 번호 * 2, color);
        }
        칸 = 0;
        Cursor();
    }

    static void Cursor() {
        Preséu.입출력바이트쓰기(0x3d4, 14);
        Preséu.입출력바이트쓰기(0x3d5, 칸 >> 8);
        Preséu.입출력바이트쓰기(0x3d4, 15);
        Preséu.입출력바이트쓰기(0x3d5, 칸 & 255);
    }

    static void 화면문자(int Valor) {
        if (Valor == 13) return;
        if (Valor == 10) {
            칸 = (칸 / 80 + 1) * 80;
        } else if (Valor == 8) {
            if (칸 > 0) {
                칸--;
                Preséu.기억쓰기(0xb8000 + 칸 * 2, 32);
            }
        } else {
            Preséu.기억쓰기(0xb8000 + 칸 * 2, Valor < 128 ? Valor : '?');
            Preséu.기억쓰기(0xb8001 + 칸 * 2, color);
            칸++;
        }
        if (칸 >= 2000) {
            for (int 번호 = 0; 번호 < 3840; 번호++)
                Preséu.기억쓰기(0xb8000 + 번호, Preséu.기억읽기(0xb80a0 + 번호));
            for (int 번호 = 1920; 번호 < 2000; 번호++) {
                Preséu.기억쓰기(0xb8000 + 번호 * 2, 32);
                Preséu.기억쓰기(0xb8001 + 번호 * 2, color);
            }
            칸 = 1920;
        }
        Cursor();
    }

    static void 문자(int Valor) {
        if (Valor < 128) {
            if (Valor == 10) 직렬바이트(13);
            직렬바이트(Valor);
        } else if (Valor < 2048) {
            직렬바이트(0xc0 | (Valor >> 6));
            직렬바이트(0x80 | (Valor & 63));
        } else {
            직렬바이트(0xe0 | (Valor >> 12));
            직렬바이트(0x80 | ((Valor >> 6) & 63));
            직렬바이트(0x80 | (Valor & 63));
        }
        화면문자(Valor);
    }

    static void Escritura(String Conteníu) {
        for (int 번호 = 0; 번호 < Conteníu.length(); 번호++) 문자(Conteníu.charAt(번호));
    }

    static void 수쓰기(int Valor) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (Valor < 0) 문자('-');
        else Valor = -Valor;
        int 자리 = 1000000000;
        boolean Executar_2 = false;
        while (자리 > 0) {
            int 숫자 = -(Valor / 자리);
            if (숫자 != 0 || Executar_2 || 자리 == 1) {
                문자('0' + 숫자);
                Executar_2 = true;
            }
            Valor %= 자리;
            자리 /= 10;
        }
    }

    static int 직렬읽기() {
        if ((Preséu.입출력바이트읽기(0x3fd) & 1) != 0) return Preséu.입출력바이트읽기(0x3f8);
        return -1;
    }
}
