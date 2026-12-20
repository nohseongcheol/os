// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Rědy 공통 Wudaśe 및 ASCII Dataja mě 처리. */
public final class 자바도구 {
    /** UTF-8 byteow 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 Wótpokazaś. */
    static int 원문해독(int[] 자료, int dłujkosć) {
        int 읽기 = 0, 쓰기 = 0;
        if (dłujkosć >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < dłujkosć) {
            int Gódnota = 자료[읽기++], numer = 0, Minimum = 0;
            if (Gódnota >= 194 && Gódnota <= 223) { numer = 1; Minimum = 128; Gódnota &= 31; }
            else if (Gódnota >= 224 && Gódnota <= 239) { numer = 2; Minimum = 2048; Gódnota &= 15; }
            else if (Gódnota >= 240 && Gódnota <= 244) { numer = 3; Minimum = 65536; Gódnota &= 7; }
            else if (Gódnota >= 128 || Gódnota < 0) return -1;
            if (numer > dłujkosć - 읽기) return -1;
            for (int i = 0; i < numer; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Gódnota = (Gódnota << 6) | (다음 & 63);
            }
            if (Gódnota < Minimum || Gódnota > 0x10ffff || (Gódnota >= 0xd800 && Gódnota <= 0xdfff)) return -1;
            if (Gódnota >= 65536) { Gódnota -= 65536; 자료[쓰기++] = 0xd800 | (Gódnota >> 10); 자료[쓰기++] = 0xdc00 | (Gódnota & 1023); }
            else 자료[쓰기++] = Gódnota;
        }
        return 쓰기;
    }
    static void 수쓰기(int Gódnota) {
        if (Gódnota < 0) Wužywaŕ.문자쓰기('-'); else Gódnota = -Gódnota;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int numer = -(Gódnota / 자리);
            if (numer != 0 || 시작 || 자리 == 1) { Wužywaŕ.문자쓰기('0' + numer); 시작 = true; }
            Gódnota %= 자리; 자리 /= 10;
        }
    }
    static int mě(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int numer = 0; numer < 목적.length; numer++) 목적[numer] = numer < 원본.length() ? 원본.charAt(numer) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int numer = 0; numer < 가.length(); numer++) if (가.charAt(numer) != 나.charAt(numer)) return false;
        return true;
    }
}
