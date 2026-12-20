// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Reaiddut 공통 출력 및 ASCII Fiila Namma 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int guhkkodat) {
        int Loga = 0, Čále = 0;
        if (guhkkodat >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Loga = 3;
        while (Loga < guhkkodat) {
            int Árvu = 자료[Loga++], nummar = 0, 최소 = 0;
            if (Árvu >= 194 && Árvu <= 223) { nummar = 1; 최소 = 128; Árvu &= 31; }
            else if (Árvu >= 224 && Árvu <= 239) { nummar = 2; 최소 = 2048; Árvu &= 15; }
            else if (Árvu >= 240 && Árvu <= 244) { nummar = 3; 최소 = 65536; Árvu &= 7; }
            else if (Árvu >= 128 || Árvu < 0) return -1;
            if (nummar > guhkkodat - Loga) return -1;
            for (int i = 0; i < nummar; i++) {
                int 다음 = 자료[Loga++]; if ((다음 & 192) != 128) return -1;
                Árvu = (Árvu << 6) | (다음 & 63);
            }
            if (Árvu < 최소 || Árvu > 0x10ffff || (Árvu >= 0xd800 && Árvu <= 0xdfff)) return -1;
            if (Árvu >= 65536) { Árvu -= 65536; 자료[Čále++] = 0xd800 | (Árvu >> 10); 자료[Čále++] = 0xdc00 | (Árvu & 1023); }
            else 자료[Čále++] = Árvu;
        }
        return Čále;
    }
    static void 수쓰기(int Árvu) {
        if (Árvu < 0) 사용자.문자쓰기('-'); else Árvu = -Árvu;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int nummar = -(Árvu / 자리);
            if (nummar != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + nummar); 시작 = true; }
            Árvu %= 자리; 자리 /= 10;
        }
    }
    static int Namma(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int nummar = 0; nummar < 목적.length; nummar++) 목적[nummar] = nummar < 원본.length() ? 원본.charAt(nummar) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int nummar = 0; nummar < 가.length(); nummar++) if (가.charAt(nummar) != 나.charAt(nummar)) return false;
        return true;
    }
}
