// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Meeshaalee 공통 출력 및 ASCII Faayila maqaa 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int dheerina) {
        int 읽기 = 0, 쓰기 = 0;
        if (dheerina >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < dheerina) {
            int Duudhaa = 자료[읽기++], 수 = 0, Gadaantoo = 0;
            if (Duudhaa >= 194 && Duudhaa <= 223) { 수 = 1; Gadaantoo = 128; Duudhaa &= 31; }
            else if (Duudhaa >= 224 && Duudhaa <= 239) { 수 = 2; Gadaantoo = 2048; Duudhaa &= 15; }
            else if (Duudhaa >= 240 && Duudhaa <= 244) { 수 = 3; Gadaantoo = 65536; Duudhaa &= 7; }
            else if (Duudhaa >= 128 || Duudhaa < 0) return -1;
            if (수 > dheerina - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int Kan_itti_aanu = 자료[읽기++]; if ((Kan_itti_aanu & 192) != 128) return -1;
                Duudhaa = (Duudhaa << 6) | (Kan_itti_aanu & 63);
            }
            if (Duudhaa < Gadaantoo || Duudhaa > 0x10ffff || (Duudhaa >= 0xd800 && Duudhaa <= 0xdfff)) return -1;
            if (Duudhaa >= 65536) { Duudhaa -= 65536; 자료[쓰기++] = 0xd800 | (Duudhaa >> 10); 자료[쓰기++] = 0xdc00 | (Duudhaa & 1023); }
            else 자료[쓰기++] = Duudhaa;
        }
        return 쓰기;
    }
    static void 수쓰기(int Duudhaa) {
        if (Duudhaa < 0) 사용자.문자쓰기('-'); else Duudhaa = -Duudhaa;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Duudhaa / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            Duudhaa %= 자리; 자리 /= 10;
        }
    }
    static int maqaa(int[] 목적, String 원본) {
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
