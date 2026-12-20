// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Ifecka 공통 tuffɣa 및 ASCII Afaylu Isem 처리. */
public final class 자바도구 {
    /** UTF-8 aṭamdan 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 Agi. */
    static int 원문해독(int[] 자료, int Tanzagt) {
        int 읽기 = 0, 쓰기 = 0;
        if (Tanzagt >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < Tanzagt) {
            int Azal = 자료[읽기++], 수 = 0, Adday = 0;
            if (Azal >= 194 && Azal <= 223) { 수 = 1; Adday = 128; Azal &= 31; }
            else if (Azal >= 224 && Azal <= 239) { 수 = 2; Adday = 2048; Azal &= 15; }
            else if (Azal >= 240 && Azal <= 244) { 수 = 3; Adday = 65536; Azal &= 7; }
            else if (Azal >= 128 || Azal < 0) return -1;
            if (수 > Tanzagt - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int Ɣer_zdat = 자료[읽기++]; if ((Ɣer_zdat & 192) != 128) return -1;
                Azal = (Azal << 6) | (Ɣer_zdat & 63);
            }
            if (Azal < Adday || Azal > 0x10ffff || (Azal >= 0xd800 && Azal <= 0xdfff)) return -1;
            if (Azal >= 65536) { Azal -= 65536; 자료[쓰기++] = 0xd800 | (Azal >> 10); 자료[쓰기++] = 0xdc00 | (Azal & 1023); }
            else 자료[쓰기++] = Azal;
        }
        return 쓰기;
    }
    static void 수쓰기(int Azal) {
        if (Azal < 0) Aseqdac.문자쓰기('-'); else Azal = -Azal;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Azal / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { Aseqdac.문자쓰기('0' + 수); 시작 = true; }
            Azal %= 자리; 자리 /= 10;
        }
    }
    static int Isem(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int 수 = 0; 수 < 목적.length; 수++) 목적[수] = 수 < 원본.length() ? 원본.charAt(수) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int 수 = 0; 수 < 가.length(); 수++) if (가.charAt(수) != 나.charAt(수)) return false;
        return true;
    }
}
