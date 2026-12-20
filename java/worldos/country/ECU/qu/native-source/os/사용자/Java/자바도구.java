// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Llamk_anakuna 공통 출력 및 ASCII antañiqiq_khipu Suti 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int karu_kay) {
        int 읽기 = 0, 쓰기 = 0;
        if (karu_kay >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < karu_kay) {
            int Chani = 자료[읽기++], yupana = 0, 최소 = 0;
            if (Chani >= 194 && Chani <= 223) { yupana = 1; 최소 = 128; Chani &= 31; }
            else if (Chani >= 224 && Chani <= 239) { yupana = 2; 최소 = 2048; Chani &= 15; }
            else if (Chani >= 240 && Chani <= 244) { yupana = 3; 최소 = 65536; Chani &= 7; }
            else if (Chani >= 128 || Chani < 0) return -1;
            if (yupana > karu_kay - 읽기) return -1;
            for (int i = 0; i < yupana; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Chani = (Chani << 6) | (다음 & 63);
            }
            if (Chani < 최소 || Chani > 0x10ffff || (Chani >= 0xd800 && Chani <= 0xdfff)) return -1;
            if (Chani >= 65536) { Chani -= 65536; 자료[쓰기++] = 0xd800 | (Chani >> 10); 자료[쓰기++] = 0xdc00 | (Chani & 1023); }
            else 자료[쓰기++] = Chani;
        }
        return 쓰기;
    }
    static void 수쓰기(int Chani) {
        if (Chani < 0) 사용자.문자쓰기('-'); else Chani = -Chani;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int yupana = -(Chani / 자리);
            if (yupana != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + yupana); 시작 = true; }
            Chani %= 자리; 자리 /= 10;
        }
    }
    static int Suti(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int yupana = 0; yupana < 목적.length; yupana++) 목적[yupana] = yupana < 원본.length() ? 원본.charAt(yupana) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int yupana = 0; yupana < 가.length(); yupana++) if (가.charAt(yupana) != 나.charAt(yupana)) return false;
        return true;
    }
}
