// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Fitaovana 공통 출력 및 ASCII Rakitra Anarana 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int halavana) {
        int Mamaky = 0, Manoratra = 0;
        if (halavana >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Mamaky = 3;
        while (Mamaky < halavana) {
            int Sanda = 자료[Mamaky++], nomerao = 0, 최소 = 0;
            if (Sanda >= 194 && Sanda <= 223) { nomerao = 1; 최소 = 128; Sanda &= 31; }
            else if (Sanda >= 224 && Sanda <= 239) { nomerao = 2; 최소 = 2048; Sanda &= 15; }
            else if (Sanda >= 240 && Sanda <= 244) { nomerao = 3; 최소 = 65536; Sanda &= 7; }
            else if (Sanda >= 128 || Sanda < 0) return -1;
            if (nomerao > halavana - Mamaky) return -1;
            for (int i = 0; i < nomerao; i++) {
                int 다음 = 자료[Mamaky++]; if ((다음 & 192) != 128) return -1;
                Sanda = (Sanda << 6) | (다음 & 63);
            }
            if (Sanda < 최소 || Sanda > 0x10ffff || (Sanda >= 0xd800 && Sanda <= 0xdfff)) return -1;
            if (Sanda >= 65536) { Sanda -= 65536; 자료[Manoratra++] = 0xd800 | (Sanda >> 10); 자료[Manoratra++] = 0xdc00 | (Sanda & 1023); }
            else 자료[Manoratra++] = Sanda;
        }
        return Manoratra;
    }
    static void 수쓰기(int Sanda) {
        if (Sanda < 0) 사용자.문자쓰기('-'); else Sanda = -Sanda;
        int 자리 = 1000000000;
        boolean Alefaso = false;
        while (자리 != 0) {
            int nomerao = -(Sanda / 자리);
            if (nomerao != 0 || Alefaso || 자리 == 1) { 사용자.문자쓰기('0' + nomerao); Alefaso = true; }
            Sanda %= 자리; 자리 /= 10;
        }
    }
    static int Anarana(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int nomerao = 0; nomerao < 목적.length; nomerao++) 목적[nomerao] = nomerao < 원본.length() ? 원본.charAt(nomerao) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int nomerao = 0; nomerao < 가.length(); nomerao++) if (가.charAt(nomerao) != 나.charAt(nomerao)) return false;
        return true;
    }
}
