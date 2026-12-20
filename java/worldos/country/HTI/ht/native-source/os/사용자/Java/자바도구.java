// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Bwat_zouti 공통 출력 및 ASCII Fichye Non 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int longè) {
        int 읽기 = 0, 쓰기 = 0;
        if (longè >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < longè) {
            int Valè = 자료[읽기++], nimewo = 0, 최소 = 0;
            if (Valè >= 194 && Valè <= 223) { nimewo = 1; 최소 = 128; Valè &= 31; }
            else if (Valè >= 224 && Valè <= 239) { nimewo = 2; 최소 = 2048; Valè &= 15; }
            else if (Valè >= 240 && Valè <= 244) { nimewo = 3; 최소 = 65536; Valè &= 7; }
            else if (Valè >= 128 || Valè < 0) return -1;
            if (nimewo > longè - 읽기) return -1;
            for (int i = 0; i < nimewo; i++) {
                int Pwochen = 자료[읽기++]; if ((Pwochen & 192) != 128) return -1;
                Valè = (Valè << 6) | (Pwochen & 63);
            }
            if (Valè < 최소 || Valè > 0x10ffff || (Valè >= 0xd800 && Valè <= 0xdfff)) return -1;
            if (Valè >= 65536) { Valè -= 65536; 자료[쓰기++] = 0xd800 | (Valè >> 10); 자료[쓰기++] = 0xdc00 | (Valè & 1023); }
            else 자료[쓰기++] = Valè;
        }
        return 쓰기;
    }
    static void 수쓰기(int Valè) {
        if (Valè < 0) 사용자.문자쓰기('-'); else Valè = -Valè;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int nimewo = -(Valè / 자리);
            if (nimewo != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + nimewo); 시작 = true; }
            Valè %= 자리; 자리 /= 10;
        }
    }
    static int Non(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int nimewo = 0; nimewo < 목적.length; nimewo++) 목적[nimewo] = nimewo < 원본.length() ? 원본.charAt(nimewo) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int nimewo = 0; nimewo < 가.length(); nimewo++) if (가.charAt(nimewo) != 나.charAt(nimewo)) return false;
        return true;
    }
}
