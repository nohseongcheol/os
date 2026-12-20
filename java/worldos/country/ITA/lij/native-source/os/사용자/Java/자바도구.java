// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Struménti 공통 출력 및 ASCII 파일 Nómme 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int Longhixe) {
        int 읽기 = 0, 쓰기 = 0;
        if (Longhixe >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < Longhixe) {
            int Valô = 자료[읽기++], 수 = 0, 최소 = 0;
            if (Valô >= 194 && Valô <= 223) { 수 = 1; 최소 = 128; Valô &= 31; }
            else if (Valô >= 224 && Valô <= 239) { 수 = 2; 최소 = 2048; Valô &= 15; }
            else if (Valô >= 240 && Valô <= 244) { 수 = 3; 최소 = 65536; Valô &= 7; }
            else if (Valô >= 128 || Valô < 0) return -1;
            if (수 > Longhixe - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int Avanti = 자료[읽기++]; if ((Avanti & 192) != 128) return -1;
                Valô = (Valô << 6) | (Avanti & 63);
            }
            if (Valô < 최소 || Valô > 0x10ffff || (Valô >= 0xd800 && Valô <= 0xdfff)) return -1;
            if (Valô >= 65536) { Valô -= 65536; 자료[쓰기++] = 0xd800 | (Valô >> 10); 자료[쓰기++] = 0xdc00 | (Valô & 1023); }
            else 자료[쓰기++] = Valô;
        }
        return 쓰기;
    }
    static void 수쓰기(int Valô) {
        if (Valô < 0) 사용자.문자쓰기('-'); else Valô = -Valô;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Valô / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            Valô %= 자리; 자리 /= 10;
        }
    }
    static int Nómme(int[] 목적, String 원본) {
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
