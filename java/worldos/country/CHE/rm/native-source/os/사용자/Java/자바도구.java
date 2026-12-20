// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Utensils 공통 출력 및 ASCII Datoteca num 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int 길이) {
        int 읽기 = 0, 쓰기 = 0;
        if (길이 >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < 길이) {
            int Valuta = 자료[읽기++], numer = 0, 최소 = 0;
            if (Valuta >= 194 && Valuta <= 223) { numer = 1; 최소 = 128; Valuta &= 31; }
            else if (Valuta >= 224 && Valuta <= 239) { numer = 2; 최소 = 2048; Valuta &= 15; }
            else if (Valuta >= 240 && Valuta <= 244) { numer = 3; 최소 = 65536; Valuta &= 7; }
            else if (Valuta >= 128 || Valuta < 0) return -1;
            if (numer > 길이 - 읽기) return -1;
            for (int i = 0; i < numer; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Valuta = (Valuta << 6) | (다음 & 63);
            }
            if (Valuta < 최소 || Valuta > 0x10ffff || (Valuta >= 0xd800 && Valuta <= 0xdfff)) return -1;
            if (Valuta >= 65536) { Valuta -= 65536; 자료[쓰기++] = 0xd800 | (Valuta >> 10); 자료[쓰기++] = 0xdc00 | (Valuta & 1023); }
            else 자료[쓰기++] = Valuta;
        }
        return 쓰기;
    }
    static void 수쓰기(int Valuta) {
        if (Valuta < 0) 사용자.문자쓰기('-'); else Valuta = -Valuta;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int numer = -(Valuta / 자리);
            if (numer != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + numer); 시작 = true; }
            Valuta %= 자리; 자리 /= 10;
        }
    }
    static int num(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int numer = 0; numer < 목적.length; numer++) 목적[numer] = numer < 원본.length() ? 원본.charAt(numer) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int numer = 0; numer < 가.length(); numer++) if (가.charAt(numer) != 나.charAt(numer)) return false;
        return true;
    }
}
