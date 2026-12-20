// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Instrumentos 공통 Exito 및 ASCII File Nomine 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int longitude) {
        int Lege = 0, Scribe = 0;
        if (longitude >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Lege = 3;
        while (Lege < longitude) {
            int Valor = 자료[Lege++], numero = 0, minimo = 0;
            if (Valor >= 194 && Valor <= 223) { numero = 1; minimo = 128; Valor &= 31; }
            else if (Valor >= 224 && Valor <= 239) { numero = 2; minimo = 2048; Valor &= 15; }
            else if (Valor >= 240 && Valor <= 244) { numero = 3; minimo = 65536; Valor &= 7; }
            else if (Valor >= 128 || Valor < 0) return -1;
            if (numero > longitude - Lege) return -1;
            for (int i = 0; i < numero; i++) {
                int Sequente = 자료[Lege++]; if ((Sequente & 192) != 128) return -1;
                Valor = (Valor << 6) | (Sequente & 63);
            }
            if (Valor < minimo || Valor > 0x10ffff || (Valor >= 0xd800 && Valor <= 0xdfff)) return -1;
            if (Valor >= 65536) { Valor -= 65536; 자료[Scribe++] = 0xd800 | (Valor >> 10); 자료[Scribe++] = 0xdc00 | (Valor & 1023); }
            else 자료[Scribe++] = Valor;
        }
        return Scribe;
    }
    static void 수쓰기(int Valor) {
        if (Valor < 0) 사용자.문자쓰기('-'); else Valor = -Valor;
        int 자리 = 1000000000;
        boolean Exeque = false;
        while (자리 != 0) {
            int numero = -(Valor / 자리);
            if (numero != 0 || Exeque || 자리 == 1) { 사용자.문자쓰기('0' + numero); Exeque = true; }
            Valor %= 자리; 자리 /= 10;
        }
    }
    static int Nomine(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int numero = 0; numero < 목적.length; numero++) 목적[numero] = numero < 원본.length() ? 원본.charAt(numero) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int numero = 0; numero < 가.length(); numero++) if (가.charAt(numero) != 나.charAt(numero)) return false;
        return true;
    }
}
