// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 도구 공통 출력 및 ASCII Fayle suʼma 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 Adhitooti. */
    static int 원문해독(int[] 자료, int Seendille) {
        int 읽기 = 0, 쓰기 = 0;
        if (Seendille >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < Seendille) {
            int Hornyo = 자료[읽기++], 수 = 0, manaado = 0;
            if (Hornyo >= 194 && Hornyo <= 223) { 수 = 1; manaado = 128; Hornyo &= 31; }
            else if (Hornyo >= 224 && Hornyo <= 239) { 수 = 2; manaado = 2048; Hornyo &= 15; }
            else if (Hornyo >= 240 && Hornyo <= 244) { 수 = 3; manaado = 65536; Hornyo &= 7; }
            else if (Hornyo >= 128 || Hornyo < 0) return -1;
            if (수 > Seendille - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Hornyo = (Hornyo << 6) | (다음 & 63);
            }
            if (Hornyo < manaado || Hornyo > 0x10ffff || (Hornyo >= 0xd800 && Hornyo <= 0xdfff)) return -1;
            if (Hornyo >= 65536) { Hornyo -= 65536; 자료[쓰기++] = 0xd800 | (Hornyo >> 10); 자료[쓰기++] = 0xdc00 | (Hornyo & 1023); }
            else 자료[쓰기++] = Hornyo;
        }
        return 쓰기;
    }
    static void 수쓰기(int Hornyo) {
        if (Hornyo < 0) Horonsiraancho.문자쓰기('-'); else Hornyo = -Hornyo;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Hornyo / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { Horonsiraancho.문자쓰기('0' + 수); 시작 = true; }
            Hornyo %= 자리; 자리 /= 10;
        }
    }
    static int suʼma(int[] 목적, String 원본) {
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
