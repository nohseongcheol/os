// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Tuilkist 공통 출력 및 ASCII Eemage name 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int lenth) {
        int 읽기 = 0, 쓰기 = 0;
        if (lenth >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < lenth) {
            int Value = 자료[읽기++], nummer = 0, 최소 = 0;
            if (Value >= 194 && Value <= 223) { nummer = 1; 최소 = 128; Value &= 31; }
            else if (Value >= 224 && Value <= 239) { nummer = 2; 최소 = 2048; Value &= 15; }
            else if (Value >= 240 && Value <= 244) { nummer = 3; 최소 = 65536; Value &= 7; }
            else if (Value >= 128 || Value < 0) return -1;
            if (nummer > lenth - 읽기) return -1;
            for (int i = 0; i < nummer; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Value = (Value << 6) | (다음 & 63);
            }
            if (Value < 최소 || Value > 0x10ffff || (Value >= 0xd800 && Value <= 0xdfff)) return -1;
            if (Value >= 65536) { Value -= 65536; 자료[쓰기++] = 0xd800 | (Value >> 10); 자료[쓰기++] = 0xdc00 | (Value & 1023); }
            else 자료[쓰기++] = Value;
        }
        return 쓰기;
    }
    static void 수쓰기(int Value) {
        if (Value < 0) 사용자.문자쓰기('-'); else Value = -Value;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int nummer = -(Value / 자리);
            if (nummer != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + nummer); 시작 = true; }
            Value %= 자리; 자리 /= 10;
        }
    }
    static int name(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int nummer = 0; nummer < 목적.length; nummer++) 목적[nummer] = nummer < 원본.length() ? 원본.charAt(nummer) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int nummer = 0; nummer < 가.length(); nummer++) if (가.charAt(nummer) != 나.charAt(nummer)) return false;
        return true;
    }
}
