// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Aisinas 공통 Sortida 및 ASCII Fichièr Nom 처리. */
public final class 자바도구 {
    /** UTF-8 octets 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 Refusar. */
    static int 원문해독(int[] 자료, int longor) {
        int Lectura = 0, Escritura = 0;
        if (longor >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Lectura = 3;
        while (Lectura < longor) {
            int Valor = 자료[Lectura++], 수 = 0, Minimum = 0;
            if (Valor >= 194 && Valor <= 223) { 수 = 1; Minimum = 128; Valor &= 31; }
            else if (Valor >= 224 && Valor <= 239) { 수 = 2; Minimum = 2048; Valor &= 15; }
            else if (Valor >= 240 && Valor <= 244) { 수 = 3; Minimum = 65536; Valor &= 7; }
            else if (Valor >= 128 || Valor < 0) return -1;
            if (수 > longor - Lectura) return -1;
            for (int i = 0; i < 수; i++) {
                int Següent = 자료[Lectura++]; if ((Següent & 192) != 128) return -1;
                Valor = (Valor << 6) | (Següent & 63);
            }
            if (Valor < Minimum || Valor > 0x10ffff || (Valor >= 0xd800 && Valor <= 0xdfff)) return -1;
            if (Valor >= 65536) { Valor -= 65536; 자료[Escritura++] = 0xd800 | (Valor >> 10); 자료[Escritura++] = 0xdc00 | (Valor & 1023); }
            else 자료[Escritura++] = Valor;
        }
        return Escritura;
    }
    static void 수쓰기(int Valor) {
        if (Valor < 0) Utilizaire.문자쓰기('-'); else Valor = -Valor;
        int 자리 = 1000000000;
        boolean Executar_2 = false;
        while (자리 != 0) {
            int 수 = -(Valor / 자리);
            if (수 != 0 || Executar_2 || 자리 == 1) { Utilizaire.문자쓰기('0' + 수); Executar_2 = true; }
            Valor %= 자리; 자리 /= 10;
        }
    }
    static int Nom(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int 수 = 0; 수 < 목적.length; 수++) 목적[수] = 수 < 원본.length() ? 원본.charAt(수) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int 수 = 0; 수 < 가.length(); 수++) if (가.charAt(수) != 나.charAt(수)) return false;
        return true;
    }
}
