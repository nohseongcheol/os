// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Atortut 공통 출력 및 ASCII Assiliaq ateq 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int 길이) {
        int 읽기 = 0, 쓰기 = 0;
        if (길이 >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < 길이) {
            int Nalinga = 자료[읽기++], normoru = 0, 최소 = 0;
            if (Nalinga >= 194 && Nalinga <= 223) { normoru = 1; 최소 = 128; Nalinga &= 31; }
            else if (Nalinga >= 224 && Nalinga <= 239) { normoru = 2; 최소 = 2048; Nalinga &= 15; }
            else if (Nalinga >= 240 && Nalinga <= 244) { normoru = 3; 최소 = 65536; Nalinga &= 7; }
            else if (Nalinga >= 128 || Nalinga < 0) return -1;
            if (normoru > 길이 - 읽기) return -1;
            for (int i = 0; i < normoru; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Nalinga = (Nalinga << 6) | (다음 & 63);
            }
            if (Nalinga < 최소 || Nalinga > 0x10ffff || (Nalinga >= 0xd800 && Nalinga <= 0xdfff)) return -1;
            if (Nalinga >= 65536) { Nalinga -= 65536; 자료[쓰기++] = 0xd800 | (Nalinga >> 10); 자료[쓰기++] = 0xdc00 | (Nalinga & 1023); }
            else 자료[쓰기++] = Nalinga;
        }
        return 쓰기;
    }
    static void 수쓰기(int Nalinga) {
        if (Nalinga < 0) 사용자.문자쓰기('-'); else Nalinga = -Nalinga;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int normoru = -(Nalinga / 자리);
            if (normoru != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + normoru); 시작 = true; }
            Nalinga %= 자리; 자리 /= 10;
        }
    }
    static int ateq(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int normoru = 0; normoru < 목적.length; normoru++) 목적[normoru] = normoru < 원본.length() ? 원본.charAt(normoru) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int normoru = 0; normoru < 가.length(); normoru++) if (가.charAt(normoru) != 나.charAt(normoru)) return false;
        return true;
    }
}
