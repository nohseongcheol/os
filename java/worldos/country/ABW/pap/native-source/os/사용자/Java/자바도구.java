// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Hermentnan 공통 출력 및 ASCII Fail nomber 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int largura) {
        int 읽기 = 0, 쓰기 = 0;
        if (largura >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < largura) {
            int Balor = 자료[읽기++], 수 = 0, 최소 = 0;
            if (Balor >= 194 && Balor <= 223) { 수 = 1; 최소 = 128; Balor &= 31; }
            else if (Balor >= 224 && Balor <= 239) { 수 = 2; 최소 = 2048; Balor &= 15; }
            else if (Balor >= 240 && Balor <= 244) { 수 = 3; 최소 = 65536; Balor &= 7; }
            else if (Balor >= 128 || Balor < 0) return -1;
            if (수 > largura - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Balor = (Balor << 6) | (다음 & 63);
            }
            if (Balor < 최소 || Balor > 0x10ffff || (Balor >= 0xd800 && Balor <= 0xdfff)) return -1;
            if (Balor >= 65536) { Balor -= 65536; 자료[쓰기++] = 0xd800 | (Balor >> 10); 자료[쓰기++] = 0xdc00 | (Balor & 1023); }
            else 자료[쓰기++] = Balor;
        }
        return 쓰기;
    }
    static void 수쓰기(int Balor) {
        if (Balor < 0) 사용자.문자쓰기('-'); else Balor = -Balor;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Balor / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            Balor %= 자리; 자리 /= 10;
        }
    }
    static int nomber(int[] 목적, String 원본) {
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
