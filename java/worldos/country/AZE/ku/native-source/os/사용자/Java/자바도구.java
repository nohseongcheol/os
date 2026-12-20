// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Qutiya_amûran 공통 출력 및 ASCII Pel Nav 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int dirêjahî) {
        int Bixwîne = 0, Binivîse = 0;
        if (dirêjahî >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Bixwîne = 3;
        while (Bixwîne < dirêjahî) {
            int Nirx = 자료[Bixwîne++], 수 = 0, 최소 = 0;
            if (Nirx >= 194 && Nirx <= 223) { 수 = 1; 최소 = 128; Nirx &= 31; }
            else if (Nirx >= 224 && Nirx <= 239) { 수 = 2; 최소 = 2048; Nirx &= 15; }
            else if (Nirx >= 240 && Nirx <= 244) { 수 = 3; 최소 = 65536; Nirx &= 7; }
            else if (Nirx >= 128 || Nirx < 0) return -1;
            if (수 > dirêjahî - Bixwîne) return -1;
            for (int i = 0; i < 수; i++) {
                int 다음 = 자료[Bixwîne++]; if ((다음 & 192) != 128) return -1;
                Nirx = (Nirx << 6) | (다음 & 63);
            }
            if (Nirx < 최소 || Nirx > 0x10ffff || (Nirx >= 0xd800 && Nirx <= 0xdfff)) return -1;
            if (Nirx >= 65536) { Nirx -= 65536; 자료[Binivîse++] = 0xd800 | (Nirx >> 10); 자료[Binivîse++] = 0xdc00 | (Nirx & 1023); }
            else 자료[Binivîse++] = Nirx;
        }
        return Binivîse;
    }
    static void 수쓰기(int Nirx) {
        if (Nirx < 0) 사용자.문자쓰기('-'); else Nirx = -Nirx;
        int 자리 = 1000000000;
        boolean Bimeşîne = false;
        while (자리 != 0) {
            int 수 = -(Nirx / 자리);
            if (수 != 0 || Bimeşîne || 자리 == 1) { 사용자.문자쓰기('0' + 수); Bimeşîne = true; }
            Nirx %= 자리; 자리 /= 10;
        }
    }
    static int Nav(int[] 목적, String 원본) {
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
