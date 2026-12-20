// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Lisebelisoa 공통 출력 및 ASCII Faele lebitso 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int Botelele) {
        int 읽기 = 0, 쓰기 = 0;
        if (Botelele >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < Botelele) {
            int Boleng = 자료[읽기++], 수 = 0, Bonnyane = 0;
            if (Boleng >= 194 && Boleng <= 223) { 수 = 1; Bonnyane = 128; Boleng &= 31; }
            else if (Boleng >= 224 && Boleng <= 239) { 수 = 2; Bonnyane = 2048; Boleng &= 15; }
            else if (Boleng >= 240 && Boleng <= 244) { 수 = 3; Bonnyane = 65536; Boleng &= 7; }
            else if (Boleng >= 128 || Boleng < 0) return -1;
            if (수 > Botelele - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int E_latelang = 자료[읽기++]; if ((E_latelang & 192) != 128) return -1;
                Boleng = (Boleng << 6) | (E_latelang & 63);
            }
            if (Boleng < Bonnyane || Boleng > 0x10ffff || (Boleng >= 0xd800 && Boleng <= 0xdfff)) return -1;
            if (Boleng >= 65536) { Boleng -= 65536; 자료[쓰기++] = 0xd800 | (Boleng >> 10); 자료[쓰기++] = 0xdc00 | (Boleng & 1023); }
            else 자료[쓰기++] = Boleng;
        }
        return 쓰기;
    }
    static void 수쓰기(int Boleng) {
        if (Boleng < 0) 사용자.문자쓰기('-'); else Boleng = -Boleng;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Boleng / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            Boleng %= 자리; 자리 /= 10;
        }
    }
    static int lebitso(int[] 목적, String 원본) {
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
