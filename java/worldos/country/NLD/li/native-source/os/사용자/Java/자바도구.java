// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Gereidsjapskis 공통 출력 및 ASCII Besjtandj Naam 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int 길이) {
        int Laeze = 0, Sjrieve = 0;
        if (길이 >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Laeze = 3;
        while (Laeze < 길이) {
            int Waerd = 자료[Laeze++], nómmer = 0, 최소 = 0;
            if (Waerd >= 194 && Waerd <= 223) { nómmer = 1; 최소 = 128; Waerd &= 31; }
            else if (Waerd >= 224 && Waerd <= 239) { nómmer = 2; 최소 = 2048; Waerd &= 15; }
            else if (Waerd >= 240 && Waerd <= 244) { nómmer = 3; 최소 = 65536; Waerd &= 7; }
            else if (Waerd >= 128 || Waerd < 0) return -1;
            if (nómmer > 길이 - Laeze) return -1;
            for (int i = 0; i < nómmer; i++) {
                int 다음 = 자료[Laeze++]; if ((다음 & 192) != 128) return -1;
                Waerd = (Waerd << 6) | (다음 & 63);
            }
            if (Waerd < 최소 || Waerd > 0x10ffff || (Waerd >= 0xd800 && Waerd <= 0xdfff)) return -1;
            if (Waerd >= 65536) { Waerd -= 65536; 자료[Sjrieve++] = 0xd800 | (Waerd >> 10); 자료[Sjrieve++] = 0xdc00 | (Waerd & 1023); }
            else 자료[Sjrieve++] = Waerd;
        }
        return Sjrieve;
    }
    static void 수쓰기(int Waerd) {
        if (Waerd < 0) 사용자.문자쓰기('-'); else Waerd = -Waerd;
        int 자리 = 1000000000;
        boolean Oetveure = false;
        while (자리 != 0) {
            int nómmer = -(Waerd / 자리);
            if (nómmer != 0 || Oetveure || 자리 == 1) { 사용자.문자쓰기('0' + nómmer); Oetveure = true; }
            Waerd %= 자리; 자리 /= 10;
        }
    }
    static int Naam(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int nómmer = 0; nómmer < 목적.length; nómmer++) 목적[nómmer] = nómmer < 원본.length() ? 원본.charAt(nómmer) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int nómmer = 0; nómmer < 가.length(); nómmer++) if (가.charAt(nómmer) != 나.charAt(nómmer)) return false;
        return true;
    }
}
