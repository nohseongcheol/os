// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 imprescj 공통 Jessude 및 ASCII Figure Nom 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int 길이) {
        int Lei = 0, Scrivi = 0;
        if (길이 >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Lei = 3;
        while (Lei < 길이) {
            int Valôr = 자료[Lei++], numar = 0, 최소 = 0;
            if (Valôr >= 194 && Valôr <= 223) { numar = 1; 최소 = 128; Valôr &= 31; }
            else if (Valôr >= 224 && Valôr <= 239) { numar = 2; 최소 = 2048; Valôr &= 15; }
            else if (Valôr >= 240 && Valôr <= 244) { numar = 3; 최소 = 65536; Valôr &= 7; }
            else if (Valôr >= 128 || Valôr < 0) return -1;
            if (numar > 길이 - Lei) return -1;
            for (int i = 0; i < numar; i++) {
                int 다음 = 자료[Lei++]; if ((다음 & 192) != 128) return -1;
                Valôr = (Valôr << 6) | (다음 & 63);
            }
            if (Valôr < 최소 || Valôr > 0x10ffff || (Valôr >= 0xd800 && Valôr <= 0xdfff)) return -1;
            if (Valôr >= 65536) { Valôr -= 65536; 자료[Scrivi++] = 0xd800 | (Valôr >> 10); 자료[Scrivi++] = 0xdc00 | (Valôr & 1023); }
            else 자료[Scrivi++] = Valôr;
        }
        return Scrivi;
    }
    static void 수쓰기(int Valôr) {
        if (Valôr < 0) 사용자.문자쓰기('-'); else Valôr = -Valôr;
        int 자리 = 1000000000;
        boolean Eseguis = false;
        while (자리 != 0) {
            int numar = -(Valôr / 자리);
            if (numar != 0 || Eseguis || 자리 == 1) { 사용자.문자쓰기('0' + numar); Eseguis = true; }
            Valôr %= 자리; 자리 /= 10;
        }
    }
    static int Nom(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int numar = 0; numar < 목적.length; numar++) 목적[numar] = numar < 원본.length() ? 원본.charAt(numar) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int numar = 0; numar < 가.length(); numar++) if (가.charAt(numar) != 나.charAt(numar)) return false;
        return true;
    }
}
