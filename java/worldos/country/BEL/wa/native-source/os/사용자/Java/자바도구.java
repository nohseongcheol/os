// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Usteyes 공통 출력 및 ASCII Fitchî No 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int 길이) {
        int Lére = 0, Sicrire = 0;
        if (길이 >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Lére = 3;
        while (Lére < 길이) {
            int Valixhance = 자료[Lére++], limero = 0, 최소 = 0;
            if (Valixhance >= 194 && Valixhance <= 223) { limero = 1; 최소 = 128; Valixhance &= 31; }
            else if (Valixhance >= 224 && Valixhance <= 239) { limero = 2; 최소 = 2048; Valixhance &= 15; }
            else if (Valixhance >= 240 && Valixhance <= 244) { limero = 3; 최소 = 65536; Valixhance &= 7; }
            else if (Valixhance >= 128 || Valixhance < 0) return -1;
            if (limero > 길이 - Lére) return -1;
            for (int i = 0; i < limero; i++) {
                int 다음 = 자료[Lére++]; if ((다음 & 192) != 128) return -1;
                Valixhance = (Valixhance << 6) | (다음 & 63);
            }
            if (Valixhance < 최소 || Valixhance > 0x10ffff || (Valixhance >= 0xd800 && Valixhance <= 0xdfff)) return -1;
            if (Valixhance >= 65536) { Valixhance -= 65536; 자료[Sicrire++] = 0xd800 | (Valixhance >> 10); 자료[Sicrire++] = 0xdc00 | (Valixhance & 1023); }
            else 자료[Sicrire++] = Valixhance;
        }
        return Sicrire;
    }
    static void 수쓰기(int Valixhance) {
        if (Valixhance < 0) 사용자.문자쓰기('-'); else Valixhance = -Valixhance;
        int 자리 = 1000000000;
        boolean Enonder_2 = false;
        while (자리 != 0) {
            int limero = -(Valixhance / 자리);
            if (limero != 0 || Enonder_2 || 자리 == 1) { 사용자.문자쓰기('0' + limero); Enonder_2 = true; }
            Valixhance %= 자리; 자리 /= 10;
        }
    }
    static int No(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int limero = 0; limero < 목적.length; limero++) 목적[limero] = limero < 원본.length() ? 원본.charAt(limero) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int limero = 0; limero < 가.length(); limero++) if (가.charAt(limero) != 나.charAt(limero)) return false;
        return true;
    }
}
