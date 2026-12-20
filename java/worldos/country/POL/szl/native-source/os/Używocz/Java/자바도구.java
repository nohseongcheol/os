// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Werkcojgi 공통 Wychōd 및 ASCII Zbiōr miano 처리. */
public final class 자바도구 {
    /** UTF-8 bajta 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int dugość) {
        int 읽기 = 0, 쓰기 = 0;
        if (dugość >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < dugość) {
            int Werta = 자료[읽기++], ličba = 0, Minimum = 0;
            if (Werta >= 194 && Werta <= 223) { ličba = 1; Minimum = 128; Werta &= 31; }
            else if (Werta >= 224 && Werta <= 239) { ličba = 2; Minimum = 2048; Werta &= 15; }
            else if (Werta >= 240 && Werta <= 244) { ličba = 3; Minimum = 65536; Werta &= 7; }
            else if (Werta >= 128 || Werta < 0) return -1;
            if (ličba > dugość - 읽기) return -1;
            for (int i = 0; i < ličba; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Werta = (Werta << 6) | (다음 & 63);
            }
            if (Werta < Minimum || Werta > 0x10ffff || (Werta >= 0xd800 && Werta <= 0xdfff)) return -1;
            if (Werta >= 65536) { Werta -= 65536; 자료[쓰기++] = 0xd800 | (Werta >> 10); 자료[쓰기++] = 0xdc00 | (Werta & 1023); }
            else 자료[쓰기++] = Werta;
        }
        return 쓰기;
    }
    static void 수쓰기(int Werta) {
        if (Werta < 0) Używocz.문자쓰기('-'); else Werta = -Werta;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int ličba = -(Werta / 자리);
            if (ličba != 0 || 시작 || 자리 == 1) { Używocz.문자쓰기('0' + ličba); 시작 = true; }
            Werta %= 자리; 자리 /= 10;
        }
    }
    static int miano(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int ličba = 0; ličba < 목적.length; ličba++) 목적[ličba] = ličba < 원본.length() ? 원본.charAt(ličba) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int ličba = 0; ličba < 가.length(); ličba++) if (가.charAt(ličba) != 나.charAt(ličba)) return false;
        return true;
    }
}
