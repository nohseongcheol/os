// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Stigghi 공통 출력 및 ASCII 파일 Nomu 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int lunghizza) {
        int 읽기 = 0, 쓰기 = 0;
        if (lunghizza >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < lunghizza) {
            int Cu_valuri = 자료[읽기++], nummuru = 0, 최소 = 0;
            if (Cu_valuri >= 194 && Cu_valuri <= 223) { nummuru = 1; 최소 = 128; Cu_valuri &= 31; }
            else if (Cu_valuri >= 224 && Cu_valuri <= 239) { nummuru = 2; 최소 = 2048; Cu_valuri &= 15; }
            else if (Cu_valuri >= 240 && Cu_valuri <= 244) { nummuru = 3; 최소 = 65536; Cu_valuri &= 7; }
            else if (Cu_valuri >= 128 || Cu_valuri < 0) return -1;
            if (nummuru > lunghizza - 읽기) return -1;
            for (int i = 0; i < nummuru; i++) {
                int Avanti = 자료[읽기++]; if ((Avanti & 192) != 128) return -1;
                Cu_valuri = (Cu_valuri << 6) | (Avanti & 63);
            }
            if (Cu_valuri < 최소 || Cu_valuri > 0x10ffff || (Cu_valuri >= 0xd800 && Cu_valuri <= 0xdfff)) return -1;
            if (Cu_valuri >= 65536) { Cu_valuri -= 65536; 자료[쓰기++] = 0xd800 | (Cu_valuri >> 10); 자료[쓰기++] = 0xdc00 | (Cu_valuri & 1023); }
            else 자료[쓰기++] = Cu_valuri;
        }
        return 쓰기;
    }
    static void 수쓰기(int Cu_valuri) {
        if (Cu_valuri < 0) 사용자.문자쓰기('-'); else Cu_valuri = -Cu_valuri;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int nummuru = -(Cu_valuri / 자리);
            if (nummuru != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + nummuru); 시작 = true; }
            Cu_valuri %= 자리; 자리 /= 10;
        }
    }
    static int Nomu(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int nummuru = 0; nummuru < 목적.length; nummuru++) 목적[nummuru] = nummuru < 원본.length() ? 원본.charAt(nummuru) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int nummuru = 0; nummuru < 가.length(); nummuru++) if (가.charAt(nummuru) != 나.charAt(nummuru)) return false;
        return true;
    }
}
