// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 געצייג 공통 출력 및 ASCII טעקע נאָמען 처리. */
public final class 자바도구 {
    /** UTF-8 בײַט 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] דאַטן, int לענג) {
        int 읽기 = 0, 쓰기 = 0;
        if (לענג >= 3 && דאַטן[0] == 239 && דאַטן[1] == 187 && דאַטן[2] == 191) 읽기 = 3;
        while (읽기 < לענג) {
            int ווערט = דאַטן[읽기++], 수 = 0, 최소 = 0;
            if (ווערט >= 194 && ווערט <= 223) { 수 = 1; 최소 = 128; ווערט &= 31; }
            else if (ווערט >= 224 && ווערט <= 239) { 수 = 2; 최소 = 2048; ווערט &= 15; }
            else if (ווערט >= 240 && ווערט <= 244) { 수 = 3; 최소 = 65536; ווערט &= 7; }
            else if (ווערט >= 128 || ווערט < 0) return -1;
            if (수 > לענג - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int קומענדיגע = דאַטן[읽기++]; if ((קומענדיגע & 192) != 128) return -1;
                ווערט = (ווערט << 6) | (קומענדיגע & 63);
            }
            if (ווערט < 최소 || ווערט > 0x10ffff || (ווערט >= 0xd800 && ווערט <= 0xdfff)) return -1;
            if (ווערט >= 65536) { ווערט -= 65536; דאַטן[쓰기++] = 0xd800 | (ווערט >> 10); דאַטן[쓰기++] = 0xdc00 | (ווערט & 1023); }
            else דאַטן[쓰기++] = ווערט;
        }
        return 쓰기;
    }
    static void 수쓰기(int ווערט) {
        if (ווערט < 0) 사용자.문자쓰기('-'); else ווערט = -ווערט;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(ווערט / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            ווערט %= 자리; 자리 /= 10;
        }
    }
    static int נאָמען(int[] 목적, String 원본) {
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
