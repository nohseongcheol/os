// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 家生 공통 출력 및 ASCII 计算机文件 名称 처리. */
public final class 자바도구 {
    /** UTF-8 字节 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int 길이) {
        int 읽기 = 0, 쓰기 = 0;
        if (길이 >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < 길이) {
            int 值 = 자료[읽기++], 수 = 0, 최소 = 0;
            if (值 >= 194 && 值 <= 223) { 수 = 1; 최소 = 128; 值 &= 31; }
            else if (值 >= 224 && 值 <= 239) { 수 = 2; 최소 = 2048; 值 &= 15; }
            else if (值 >= 240 && 值 <= 244) { 수 = 3; 최소 = 65536; 值 &= 7; }
            else if (值 >= 128 || 值 < 0) return -1;
            if (수 > 길이 - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                值 = (值 << 6) | (다음 & 63);
            }
            if (值 < 최소 || 值 > 0x10ffff || (值 >= 0xd800 && 值 <= 0xdfff)) return -1;
            if (值 >= 65536) { 值 -= 65536; 자료[쓰기++] = 0xd800 | (值 >> 10); 자료[쓰기++] = 0xdc00 | (值 & 1023); }
            else 자료[쓰기++] = 值;
        }
        return 쓰기;
    }
    static void 수쓰기(int 值) {
        if (值 < 0) 사용자.문자쓰기('-'); else 值 = -值;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(值 / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            值 %= 자리; 자리 /= 10;
        }
    }
    static int 名称(int[] 목적, String 원본) {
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
