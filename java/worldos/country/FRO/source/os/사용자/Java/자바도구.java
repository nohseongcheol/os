// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Tól 공통 출력 및 ASCII Fíla Navn 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] dáta, int longd) {
        int 읽기 = 0, 쓰기 = 0;
        if (longd >= 3 && dáta[0] == 239 && dáta[1] == 187 && dáta[2] == 191) 읽기 = 3;
        while (읽기 < longd) {
            int Virði = dáta[읽기++], tal = 0, 최소 = 0;
            if (Virði >= 194 && Virði <= 223) { tal = 1; 최소 = 128; Virði &= 31; }
            else if (Virði >= 224 && Virði <= 239) { tal = 2; 최소 = 2048; Virði &= 15; }
            else if (Virði >= 240 && Virði <= 244) { tal = 3; 최소 = 65536; Virði &= 7; }
            else if (Virði >= 128 || Virði < 0) return -1;
            if (tal > longd - 읽기) return -1;
            for (int i = 0; i < tal; i++) {
                int 다음 = dáta[읽기++]; if ((다음 & 192) != 128) return -1;
                Virði = (Virði << 6) | (다음 & 63);
            }
            if (Virði < 최소 || Virði > 0x10ffff || (Virði >= 0xd800 && Virði <= 0xdfff)) return -1;
            if (Virði >= 65536) { Virði -= 65536; dáta[쓰기++] = 0xd800 | (Virði >> 10); dáta[쓰기++] = 0xdc00 | (Virði & 1023); }
            else dáta[쓰기++] = Virði;
        }
        return 쓰기;
    }
    static void 수쓰기(int Virði) {
        if (Virði < 0) 사용자.문자쓰기('-'); else Virði = -Virði;
        int 자리 = 1000000000;
        boolean Koyr = false;
        while (자리 != 0) {
            int tal = -(Virði / 자리);
            if (tal != 0 || Koyr || 자리 == 1) { 사용자.문자쓰기('0' + tal); Koyr = true; }
            Virði %= 자리; 자리 /= 10;
        }
    }
    static int Navn(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int tal = 0; tal < 목적.length; tal++) 목적[tal] = tal < 원본.length() ? 원본.charAt(tal) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int tal = 0; tal < 가.length(); tal++) if (가.charAt(tal) != 나.charAt(tal)) return false;
        return true;
    }
}
