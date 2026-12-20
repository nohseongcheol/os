// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Oxmaronepe 공통 출력 및 ASCII Dosya coxo 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int gunbżenoba) {
        int 읽기 = 0, 쓰기 = 0;
        if (gunbżenoba >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < gunbżenoba) {
            int 값 = 자료[읽기++], k_oreʒxala = 0, 최소 = 0;
            if (값 >= 194 && 값 <= 223) { k_oreʒxala = 1; 최소 = 128; 값 &= 31; }
            else if (값 >= 224 && 값 <= 239) { k_oreʒxala = 2; 최소 = 2048; 값 &= 15; }
            else if (값 >= 240 && 값 <= 244) { k_oreʒxala = 3; 최소 = 65536; 값 &= 7; }
            else if (값 >= 128 || 값 < 0) return -1;
            if (k_oreʒxala > gunbżenoba - 읽기) return -1;
            for (int i = 0; i < k_oreʒxala; i++) {
                int Uǩaçxeni = 자료[읽기++]; if ((Uǩaçxeni & 192) != 128) return -1;
                값 = (값 << 6) | (Uǩaçxeni & 63);
            }
            if (값 < 최소 || 값 > 0x10ffff || (값 >= 0xd800 && 값 <= 0xdfff)) return -1;
            if (값 >= 65536) { 값 -= 65536; 자료[쓰기++] = 0xd800 | (값 >> 10); 자료[쓰기++] = 0xdc00 | (값 & 1023); }
            else 자료[쓰기++] = 값;
        }
        return 쓰기;
    }
    static void 수쓰기(int 값) {
        if (값 < 0) 사용자.문자쓰기('-'); else 값 = -값;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int k_oreʒxala = -(값 / 자리);
            if (k_oreʒxala != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + k_oreʒxala); 시작 = true; }
            값 %= 자리; 자리 /= 10;
        }
    }
    static int coxo(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int k_oreʒxala = 0; k_oreʒxala < 목적.length; k_oreʒxala++) 목적[k_oreʒxala] = k_oreʒxala < 원본.length() ? 원본.charAt(k_oreʒxala) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int k_oreʒxala = 0; k_oreʒxala < 가.length(); k_oreʒxala++) if (가.charAt(k_oreʒxala) != 나.charAt(k_oreʒxala)) return false;
        return true;
    }
}
