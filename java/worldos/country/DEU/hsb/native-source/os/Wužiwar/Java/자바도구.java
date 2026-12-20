// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Nastroje 공통 Wudaće 및 ASCII Dataja Mjeno 처리. */
public final class 자바도구 {
    /** UTF-8 byteow 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 Wotpokazać. */
    static int 원문해독(int[] 자료, int dołhota) {
        int Čitać = 0, Pisać = 0;
        if (dołhota >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Čitać = 3;
        while (Čitać < dołhota) {
            int Hódnota = 자료[Čitać++], čisło = 0, Minimum = 0;
            if (Hódnota >= 194 && Hódnota <= 223) { čisło = 1; Minimum = 128; Hódnota &= 31; }
            else if (Hódnota >= 224 && Hódnota <= 239) { čisło = 2; Minimum = 2048; Hódnota &= 15; }
            else if (Hódnota >= 240 && Hódnota <= 244) { čisło = 3; Minimum = 65536; Hódnota &= 7; }
            else if (Hódnota >= 128 || Hódnota < 0) return -1;
            if (čisło > dołhota - Čitać) return -1;
            for (int i = 0; i < čisło; i++) {
                int 다음 = 자료[Čitać++]; if ((다음 & 192) != 128) return -1;
                Hódnota = (Hódnota << 6) | (다음 & 63);
            }
            if (Hódnota < Minimum || Hódnota > 0x10ffff || (Hódnota >= 0xd800 && Hódnota <= 0xdfff)) return -1;
            if (Hódnota >= 65536) { Hódnota -= 65536; 자료[Pisać++] = 0xd800 | (Hódnota >> 10); 자료[Pisać++] = 0xdc00 | (Hódnota & 1023); }
            else 자료[Pisać++] = Hódnota;
        }
        return Pisać;
    }
    static void 수쓰기(int Hódnota) {
        if (Hódnota < 0) Wužiwar.문자쓰기('-'); else Hódnota = -Hódnota;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int čisło = -(Hódnota / 자리);
            if (čisło != 0 || 시작 || 자리 == 1) { Wužiwar.문자쓰기('0' + čisło); 시작 = true; }
            Hódnota %= 자리; 자리 /= 10;
        }
    }
    static int Mjeno(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int čisło = 0; čisło < 목적.length; čisło++) 목적[čisło] = čisło < 원본.length() ? 원본.charAt(čisło) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int čisło = 0; čisło < 가.length(); čisło++) if (가.charAt(čisło) != 나.charAt(čisło)) return false;
        return true;
    }
}
