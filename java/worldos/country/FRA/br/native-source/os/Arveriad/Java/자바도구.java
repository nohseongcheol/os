// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Ostilhoù 공통 Ec_hankad 및 ASCII Restr Anv 처리. */
public final class 자바도구 {
    /** UTF-8 okted 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 Nac_hañ. */
    static int 원문해독(int[] 자료, int hed) {
        int Lenn = 0, Skrivañ = 0;
        if (hed >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Lenn = 3;
        while (Lenn < hed) {
            int Talvoud = 자료[Lenn++], niver = 0, Izek = 0;
            if (Talvoud >= 194 && Talvoud <= 223) { niver = 1; Izek = 128; Talvoud &= 31; }
            else if (Talvoud >= 224 && Talvoud <= 239) { niver = 2; Izek = 2048; Talvoud &= 15; }
            else if (Talvoud >= 240 && Talvoud <= 244) { niver = 3; Izek = 65536; Talvoud &= 7; }
            else if (Talvoud >= 128 || Talvoud < 0) return -1;
            if (niver > hed - Lenn) return -1;
            for (int i = 0; i < niver; i++) {
                int War_lerc_h = 자료[Lenn++]; if ((War_lerc_h & 192) != 128) return -1;
                Talvoud = (Talvoud << 6) | (War_lerc_h & 63);
            }
            if (Talvoud < Izek || Talvoud > 0x10ffff || (Talvoud >= 0xd800 && Talvoud <= 0xdfff)) return -1;
            if (Talvoud >= 65536) { Talvoud -= 65536; 자료[Skrivañ++] = 0xd800 | (Talvoud >> 10); 자료[Skrivañ++] = 0xdc00 | (Talvoud & 1023); }
            else 자료[Skrivañ++] = Talvoud;
        }
        return Skrivañ;
    }
    static void 수쓰기(int Talvoud) {
        if (Talvoud < 0) Arveriad.문자쓰기('-'); else Talvoud = -Talvoud;
        int 자리 = 1000000000;
        boolean Seveniñ_2 = false;
        while (자리 != 0) {
            int niver = -(Talvoud / 자리);
            if (niver != 0 || Seveniñ_2 || 자리 == 1) { Arveriad.문자쓰기('0' + niver); Seveniñ_2 = true; }
            Talvoud %= 자리; 자리 /= 10;
        }
    }
    static int Anv(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int niver = 0; niver < 목적.length; niver++) 목적[niver] = niver < 원본.length() ? 원본.charAt(niver) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int niver = 0; niver < 가.length(); niver++) if (가.charAt(niver) != 나.charAt(niver)) return false;
        return true;
    }
}
