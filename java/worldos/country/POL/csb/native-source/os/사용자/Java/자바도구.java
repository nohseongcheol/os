// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Nôrzãdza 공통 출력 및 ASCII Lopk miono 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int 길이) {
        int Przeczëtóné = 0, Zapiszë = 0;
        if (길이 >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Przeczëtóné = 3;
        while (Przeczëtóné < 길이) {
            int Wôrtnota = 자료[Przeczëtóné++], lëczba = 0, 최소 = 0;
            if (Wôrtnota >= 194 && Wôrtnota <= 223) { lëczba = 1; 최소 = 128; Wôrtnota &= 31; }
            else if (Wôrtnota >= 224 && Wôrtnota <= 239) { lëczba = 2; 최소 = 2048; Wôrtnota &= 15; }
            else if (Wôrtnota >= 240 && Wôrtnota <= 244) { lëczba = 3; 최소 = 65536; Wôrtnota &= 7; }
            else if (Wôrtnota >= 128 || Wôrtnota < 0) return -1;
            if (lëczba > 길이 - Przeczëtóné) return -1;
            for (int i = 0; i < lëczba; i++) {
                int 다음 = 자료[Przeczëtóné++]; if ((다음 & 192) != 128) return -1;
                Wôrtnota = (Wôrtnota << 6) | (다음 & 63);
            }
            if (Wôrtnota < 최소 || Wôrtnota > 0x10ffff || (Wôrtnota >= 0xd800 && Wôrtnota <= 0xdfff)) return -1;
            if (Wôrtnota >= 65536) { Wôrtnota -= 65536; 자료[Zapiszë++] = 0xd800 | (Wôrtnota >> 10); 자료[Zapiszë++] = 0xdc00 | (Wôrtnota & 1023); }
            else 자료[Zapiszë++] = Wôrtnota;
        }
        return Zapiszë;
    }
    static void 수쓰기(int Wôrtnota) {
        if (Wôrtnota < 0) 사용자.문자쓰기('-'); else Wôrtnota = -Wôrtnota;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int lëczba = -(Wôrtnota / 자리);
            if (lëczba != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + lëczba); 시작 = true; }
            Wôrtnota %= 자리; 자리 /= 10;
        }
    }
    static int miono(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int lëczba = 0; lëczba < 목적.length; lëczba++) 목적[lëczba] = lëczba < 원본.length() ? 원본.charAt(lëczba) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int lëczba = 0; lëczba < 가.length(); lëczba++) if (가.charAt(lëczba) != 나.charAt(lëczba)) return false;
        return true;
    }
}
