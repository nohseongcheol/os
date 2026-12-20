// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Instrumenti 공통 출력 및 ASCII File nome 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 Rejeta. */
    static int 원문해독(int[] 자료, int longhesa) {
        int 읽기 = 0, 쓰기 = 0;
        if (longhesa >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < longhesa) {
            int Vałore = 자료[읽기++], nùmaro = 0, Mìnimo = 0;
            if (Vałore >= 194 && Vałore <= 223) { nùmaro = 1; Mìnimo = 128; Vałore &= 31; }
            else if (Vałore >= 224 && Vałore <= 239) { nùmaro = 2; Mìnimo = 2048; Vałore &= 15; }
            else if (Vałore >= 240 && Vałore <= 244) { nùmaro = 3; Mìnimo = 65536; Vałore &= 7; }
            else if (Vałore >= 128 || Vałore < 0) return -1;
            if (nùmaro > longhesa - 읽기) return -1;
            for (int i = 0; i < nùmaro; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Vałore = (Vałore << 6) | (다음 & 63);
            }
            if (Vałore < Mìnimo || Vałore > 0x10ffff || (Vałore >= 0xd800 && Vałore <= 0xdfff)) return -1;
            if (Vałore >= 65536) { Vałore -= 65536; 자료[쓰기++] = 0xd800 | (Vałore >> 10); 자료[쓰기++] = 0xdc00 | (Vałore & 1023); }
            else 자료[쓰기++] = Vałore;
        }
        return 쓰기;
    }
    static void 수쓰기(int Vałore) {
        if (Vałore < 0) Utente.문자쓰기('-'); else Vałore = -Vałore;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int nùmaro = -(Vałore / 자리);
            if (nùmaro != 0 || 시작 || 자리 == 1) { Utente.문자쓰기('0' + nùmaro); 시작 = true; }
            Vałore %= 자리; 자리 /= 10;
        }
    }
    static int nome(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int nùmaro = 0; nùmaro < 목적.length; nùmaro++) 목적[nùmaro] = nùmaro < 원본.length() ? 원본.charAt(nùmaro) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int nùmaro = 0; nùmaro < 가.length(); nùmaro++) if (가.charAt(nùmaro) != 나.charAt(nùmaro)) return false;
        return true;
    }
}
