// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 도구 공통 출력 및 ASCII Ifayili ibizo 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int Ubude) {
        int 읽기 = 0, 쓰기 = 0;
        if (Ubude >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < Ubude) {
            int Ivelu = 자료[읽기++], 수 = 0, Ubuncani = 0;
            if (Ivelu >= 194 && Ivelu <= 223) { 수 = 1; Ubuncani = 128; Ivelu &= 31; }
            else if (Ivelu >= 224 && Ivelu <= 239) { 수 = 2; Ubuncani = 2048; Ivelu &= 15; }
            else if (Ivelu >= 240 && Ivelu <= 244) { 수 = 3; Ubuncani = 65536; Ivelu &= 7; }
            else if (Ivelu >= 128 || Ivelu < 0) return -1;
            if (수 > Ubude - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int Okulandelako = 자료[읽기++]; if ((Okulandelako & 192) != 128) return -1;
                Ivelu = (Ivelu << 6) | (Okulandelako & 63);
            }
            if (Ivelu < Ubuncani || Ivelu > 0x10ffff || (Ivelu >= 0xd800 && Ivelu <= 0xdfff)) return -1;
            if (Ivelu >= 65536) { Ivelu -= 65536; 자료[쓰기++] = 0xd800 | (Ivelu >> 10); 자료[쓰기++] = 0xdc00 | (Ivelu & 1023); }
            else 자료[쓰기++] = Ivelu;
        }
        return 쓰기;
    }
    static void 수쓰기(int Ivelu) {
        if (Ivelu < 0) 사용자.문자쓰기('-'); else Ivelu = -Ivelu;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Ivelu / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            Ivelu %= 자리; 자리 /= 10;
        }
    }
    static int ibizo(int[] 목적, String 원본) {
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
