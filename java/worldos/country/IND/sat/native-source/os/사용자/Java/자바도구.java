// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 ᱥᱟᱯᱟᱯᱠᱚ 공통 출력 및 ASCII ᱨᱮᱫ ᱧᱩᱛᱩᱢ 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int 길이) {
        int 읽기 = 0, 쓰기 = 0;
        if (길이 >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < 길이) {
            int ᱫᱟᱢ = 자료[읽기++], 수 = 0, 최소 = 0;
            if (ᱫᱟᱢ >= 194 && ᱫᱟᱢ <= 223) { 수 = 1; 최소 = 128; ᱫᱟᱢ &= 31; }
            else if (ᱫᱟᱢ >= 224 && ᱫᱟᱢ <= 239) { 수 = 2; 최소 = 2048; ᱫᱟᱢ &= 15; }
            else if (ᱫᱟᱢ >= 240 && ᱫᱟᱢ <= 244) { 수 = 3; 최소 = 65536; ᱫᱟᱢ &= 7; }
            else if (ᱫᱟᱢ >= 128 || ᱫᱟᱢ < 0) return -1;
            if (수 > 길이 - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int ᱤᱱᱟᱹ_ᱛᱟᱭᱚᱱ = 자료[읽기++]; if ((ᱤᱱᱟᱹ_ᱛᱟᱭᱚᱱ & 192) != 128) return -1;
                ᱫᱟᱢ = (ᱫᱟᱢ << 6) | (ᱤᱱᱟᱹ_ᱛᱟᱭᱚᱱ & 63);
            }
            if (ᱫᱟᱢ < 최소 || ᱫᱟᱢ > 0x10ffff || (ᱫᱟᱢ >= 0xd800 && ᱫᱟᱢ <= 0xdfff)) return -1;
            if (ᱫᱟᱢ >= 65536) { ᱫᱟᱢ -= 65536; 자료[쓰기++] = 0xd800 | (ᱫᱟᱢ >> 10); 자료[쓰기++] = 0xdc00 | (ᱫᱟᱢ & 1023); }
            else 자료[쓰기++] = ᱫᱟᱢ;
        }
        return 쓰기;
    }
    static void 수쓰기(int ᱫᱟᱢ) {
        if (ᱫᱟᱢ < 0) 사용자.문자쓰기('-'); else ᱫᱟᱢ = -ᱫᱟᱢ;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(ᱫᱟᱢ / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            ᱫᱟᱢ %= 자리; 자리 /= 10;
        }
    }
    static int ᱧᱩᱛᱩᱢ(int[] 목적, String 원본) {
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
