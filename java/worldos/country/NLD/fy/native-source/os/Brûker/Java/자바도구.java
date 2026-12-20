// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Ark 공통 Utkomst 및 ASCII Bestân Namme 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 Ofkarre. */
    static int 원문해독(int[] 자료, int lingtemaat) {
        int Lêze = 0, Skriuwe = 0;
        if (lingtemaat >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Lêze = 3;
        while (Lêze < lingtemaat) {
            int Wearde = 자료[Lêze++], nûmer = 0, Minimum = 0;
            if (Wearde >= 194 && Wearde <= 223) { nûmer = 1; Minimum = 128; Wearde &= 31; }
            else if (Wearde >= 224 && Wearde <= 239) { nûmer = 2; Minimum = 2048; Wearde &= 15; }
            else if (Wearde >= 240 && Wearde <= 244) { nûmer = 3; Minimum = 65536; Wearde &= 7; }
            else if (Wearde >= 128 || Wearde < 0) return -1;
            if (nûmer > lingtemaat - Lêze) return -1;
            for (int i = 0; i < nûmer; i++) {
                int 다음 = 자료[Lêze++]; if ((다음 & 192) != 128) return -1;
                Wearde = (Wearde << 6) | (다음 & 63);
            }
            if (Wearde < Minimum || Wearde > 0x10ffff || (Wearde >= 0xd800 && Wearde <= 0xdfff)) return -1;
            if (Wearde >= 65536) { Wearde -= 65536; 자료[Skriuwe++] = 0xd800 | (Wearde >> 10); 자료[Skriuwe++] = 0xdc00 | (Wearde & 1023); }
            else 자료[Skriuwe++] = Wearde;
        }
        return Skriuwe;
    }
    static void 수쓰기(int Wearde) {
        if (Wearde < 0) Brûker.문자쓰기('-'); else Wearde = -Wearde;
        int 자리 = 1000000000;
        boolean Start = false;
        while (자리 != 0) {
            int nûmer = -(Wearde / 자리);
            if (nûmer != 0 || Start || 자리 == 1) { Brûker.문자쓰기('0' + nûmer); Start = true; }
            Wearde %= 자리; 자리 /= 10;
        }
    }
    static int Namme(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int nûmer = 0; nûmer < 목적.length; nûmer++) 목적[nûmer] = nûmer < 원본.length() ? 원본.charAt(nûmer) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int nûmer = 0; nûmer < 가.length(); nûmer++) if (가.charAt(nûmer) != 나.charAt(nûmer)) return false;
        return true;
    }
}
