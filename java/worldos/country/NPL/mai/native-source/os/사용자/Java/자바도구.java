// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 उपकरण 공통 आउटपुट 및 ASCII फाइल नाम 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int लंबाई) {
        int पढ़ू = 0, लिखू = 0;
        if (लंबाई >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) पढ़ू = 3;
        while (पढ़ू < लंबाई) {
            int मूल्य = 자료[पढ़ू++], 수 = 0, न्यूनतम = 0;
            if (मूल्य >= 194 && मूल्य <= 223) { 수 = 1; न्यूनतम = 128; मूल्य &= 31; }
            else if (मूल्य >= 224 && मूल्य <= 239) { 수 = 2; न्यूनतम = 2048; मूल्य &= 15; }
            else if (मूल्य >= 240 && मूल्य <= 244) { 수 = 3; न्यूनतम = 65536; मूल्य &= 7; }
            else if (मूल्य >= 128 || मूल्य < 0) return -1;
            if (수 > लंबाई - पढ़ू) return -1;
            for (int i = 0; i < 수; i++) {
                int 다음 = 자료[पढ़ू++]; if ((다음 & 192) != 128) return -1;
                मूल्य = (मूल्य << 6) | (다음 & 63);
            }
            if (मूल्य < न्यूनतम || मूल्य > 0x10ffff || (मूल्य >= 0xd800 && मूल्य <= 0xdfff)) return -1;
            if (मूल्य >= 65536) { मूल्य -= 65536; 자료[लिखू++] = 0xd800 | (मूल्य >> 10); 자료[लिखू++] = 0xdc00 | (मूल्य & 1023); }
            else 자료[लिखू++] = मूल्य;
        }
        return लिखू;
    }
    static void 수쓰기(int मूल्य) {
        if (मूल्य < 0) 사용자.문자쓰기('-'); else मूल्य = -मूल्य;
        int 자리 = 1000000000;
        boolean चलाबू = false;
        while (자리 != 0) {
            int 수 = -(मूल्य / 자리);
            if (수 != 0 || चलाबू || 자리 == 1) { 사용자.문자쓰기('0' + 수); चलाबू = true; }
            मूल्य %= 자리; 자리 /= 10;
        }
    }
    static int नाम(int[] 목적, String 원본) {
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
