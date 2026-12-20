// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Utensili 공통 출력 및 ASCII Dokumento Nomo 처리. */
public final class 자바도구 {
    /** UTF-8 bicoko 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] datumi, int longeso) {
        int 읽기 = 0, 쓰기 = 0;
        if (longeso >= 3 && datumi[0] == 239 && datumi[1] == 187 && datumi[2] == 191) 읽기 = 3;
        while (읽기 < longeso) {
            int Valoro = datumi[읽기++], 수 = 0, minimo = 0;
            if (Valoro >= 194 && Valoro <= 223) { 수 = 1; minimo = 128; Valoro &= 31; }
            else if (Valoro >= 224 && Valoro <= 239) { 수 = 2; minimo = 2048; Valoro &= 15; }
            else if (Valoro >= 240 && Valoro <= 244) { 수 = 3; minimo = 65536; Valoro &= 7; }
            else if (Valoro >= 128 || Valoro < 0) return -1;
            if (수 > longeso - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int 다음 = datumi[읽기++]; if ((다음 & 192) != 128) return -1;
                Valoro = (Valoro << 6) | (다음 & 63);
            }
            if (Valoro < minimo || Valoro > 0x10ffff || (Valoro >= 0xd800 && Valoro <= 0xdfff)) return -1;
            if (Valoro >= 65536) { Valoro -= 65536; datumi[쓰기++] = 0xd800 | (Valoro >> 10); datumi[쓰기++] = 0xdc00 | (Valoro & 1023); }
            else datumi[쓰기++] = Valoro;
        }
        return 쓰기;
    }
    static void 수쓰기(int Valoro) {
        if (Valoro < 0) 사용자.문자쓰기('-'); else Valoro = -Valoro;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Valoro / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            Valoro %= 자리; 자리 /= 10;
        }
    }
    static int Nomo(int[] 목적, String 원본) {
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
