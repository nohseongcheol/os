// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Strumënc 공통 출력 및 ASCII Documënt inom 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int 길이) {
        int 읽기 = 0, 쓰기 = 0;
        if (길이 >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < 길이) {
            int Valur = 자료[읽기++], numer = 0, 최소 = 0;
            if (Valur >= 194 && Valur <= 223) { numer = 1; 최소 = 128; Valur &= 31; }
            else if (Valur >= 224 && Valur <= 239) { numer = 2; 최소 = 2048; Valur &= 15; }
            else if (Valur >= 240 && Valur <= 244) { numer = 3; 최소 = 65536; Valur &= 7; }
            else if (Valur >= 128 || Valur < 0) return -1;
            if (numer > 길이 - 읽기) return -1;
            for (int i = 0; i < numer; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Valur = (Valur << 6) | (다음 & 63);
            }
            if (Valur < 최소 || Valur > 0x10ffff || (Valur >= 0xd800 && Valur <= 0xdfff)) return -1;
            if (Valur >= 65536) { Valur -= 65536; 자료[쓰기++] = 0xd800 | (Valur >> 10); 자료[쓰기++] = 0xdc00 | (Valur & 1023); }
            else 자료[쓰기++] = Valur;
        }
        return 쓰기;
    }
    static void 수쓰기(int Valur) {
        if (Valur < 0) 사용자.문자쓰기('-'); else Valur = -Valur;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int numer = -(Valur / 자리);
            if (numer != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + numer); 시작 = true; }
            Valur %= 자리; 자리 /= 10;
        }
    }
    static int inom(int[] 목적, String 원본) {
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
