// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Instrumentad 공통 출력 및 ASCII Fail Nimi 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int piduzʹ) {
        int 읽기 = 0, 쓰기 = 0;
        if (piduzʹ >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < piduzʹ) {
            int Znamoičend = 자료[읽기++], nomer = 0, 최소 = 0;
            if (Znamoičend >= 194 && Znamoičend <= 223) { nomer = 1; 최소 = 128; Znamoičend &= 31; }
            else if (Znamoičend >= 224 && Znamoičend <= 239) { nomer = 2; 최소 = 2048; Znamoičend &= 15; }
            else if (Znamoičend >= 240 && Znamoičend <= 244) { nomer = 3; 최소 = 65536; Znamoičend &= 7; }
            else if (Znamoičend >= 128 || Znamoičend < 0) return -1;
            if (nomer > piduzʹ - 읽기) return -1;
            for (int i = 0; i < nomer; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Znamoičend = (Znamoičend << 6) | (다음 & 63);
            }
            if (Znamoičend < 최소 || Znamoičend > 0x10ffff || (Znamoičend >= 0xd800 && Znamoičend <= 0xdfff)) return -1;
            if (Znamoičend >= 65536) { Znamoičend -= 65536; 자료[쓰기++] = 0xd800 | (Znamoičend >> 10); 자료[쓰기++] = 0xdc00 | (Znamoičend & 1023); }
            else 자료[쓰기++] = Znamoičend;
        }
        return 쓰기;
    }
    static void 수쓰기(int Znamoičend) {
        if (Znamoičend < 0) 사용자.문자쓰기('-'); else Znamoičend = -Znamoičend;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int nomer = -(Znamoičend / 자리);
            if (nomer != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + nomer); 시작 = true; }
            Znamoičend %= 자리; 자리 /= 10;
        }
    }
    static int Nimi(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int nomer = 0; nomer < 목적.length; nomer++) 목적[nomer] = nomer < 원본.length() ? 원본.charAt(nomer) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int nomer = 0; nomer < 가.length(); nomer++) if (가.charAt(nomer) != 나.charAt(nomer)) return false;
        return true;
    }
}
