// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 도구 공통 출력 및 ASCII Faila dzina 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int Vhulapfu) {
        int 읽기 = 0, 쓰기 = 0;
        if (Vhulapfu >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < Vhulapfu) {
            int Ndeme = 자료[읽기++], 수 = 0, Minimamu = 0;
            if (Ndeme >= 194 && Ndeme <= 223) { 수 = 1; Minimamu = 128; Ndeme &= 31; }
            else if (Ndeme >= 224 && Ndeme <= 239) { 수 = 2; Minimamu = 2048; Ndeme &= 15; }
            else if (Ndeme >= 240 && Ndeme <= 244) { 수 = 3; Minimamu = 65536; Ndeme &= 7; }
            else if (Ndeme >= 128 || Ndeme < 0) return -1;
            if (수 > Vhulapfu - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int Tevhela = 자료[읽기++]; if ((Tevhela & 192) != 128) return -1;
                Ndeme = (Ndeme << 6) | (Tevhela & 63);
            }
            if (Ndeme < Minimamu || Ndeme > 0x10ffff || (Ndeme >= 0xd800 && Ndeme <= 0xdfff)) return -1;
            if (Ndeme >= 65536) { Ndeme -= 65536; 자료[쓰기++] = 0xd800 | (Ndeme >> 10); 자료[쓰기++] = 0xdc00 | (Ndeme & 1023); }
            else 자료[쓰기++] = Ndeme;
        }
        return 쓰기;
    }
    static void 수쓰기(int Ndeme) {
        if (Ndeme < 0) 사용자.문자쓰기('-'); else Ndeme = -Ndeme;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Ndeme / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            Ndeme %= 자리; 자리 /= 10;
        }
    }
    static int dzina(int[] 목적, String 원본) {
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
