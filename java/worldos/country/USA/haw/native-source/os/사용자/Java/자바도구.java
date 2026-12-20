// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Hāmeʻa 공통 출력 및 ASCII Waihona inoa 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int lōʻihi) {
        int 읽기 = 0, 쓰기 = 0;
        if (lōʻihi >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < lōʻihi) {
            int Helu = 자료[읽기++], helu = 0, 최소 = 0;
            if (Helu >= 194 && Helu <= 223) { helu = 1; 최소 = 128; Helu &= 31; }
            else if (Helu >= 224 && Helu <= 239) { helu = 2; 최소 = 2048; Helu &= 15; }
            else if (Helu >= 240 && Helu <= 244) { helu = 3; 최소 = 65536; Helu &= 7; }
            else if (Helu >= 128 || Helu < 0) return -1;
            if (helu > lōʻihi - 읽기) return -1;
            for (int i = 0; i < helu; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Helu = (Helu << 6) | (다음 & 63);
            }
            if (Helu < 최소 || Helu > 0x10ffff || (Helu >= 0xd800 && Helu <= 0xdfff)) return -1;
            if (Helu >= 65536) { Helu -= 65536; 자료[쓰기++] = 0xd800 | (Helu >> 10); 자료[쓰기++] = 0xdc00 | (Helu & 1023); }
            else 자료[쓰기++] = Helu;
        }
        return 쓰기;
    }
    static void 수쓰기(int Helu) {
        if (Helu < 0) 사용자.문자쓰기('-'); else Helu = -Helu;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int helu = -(Helu / 자리);
            if (helu != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + helu); 시작 = true; }
            Helu %= 자리; 자리 /= 10;
        }
    }
    static int inoa(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int helu = 0; helu < 목적.length; helu++) 목적[helu] = helu < 원본.length() ? 원본.charAt(helu) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int helu = 0; helu < 가.length(); helu++) if (가.charAt(helu) != 나.charAt(helu)) return false;
        return true;
    }
}
