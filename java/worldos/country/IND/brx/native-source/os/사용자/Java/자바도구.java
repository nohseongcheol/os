// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 도구 공통 출력 및 ASCII फाइल मुं 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int गोलावथि) {
        int 읽기 = 0, 쓰기 = 0;
        if (गोलावथि >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < गोलावथि) {
            int बेसेन = 자료[읽기++], 수 = 0, खम_बिबां = 0;
            if (बेसेन >= 194 && बेसेन <= 223) { 수 = 1; खम_बिबां = 128; बेसेन &= 31; }
            else if (बेसेन >= 224 && बेसेन <= 239) { 수 = 2; खम_बिबां = 2048; बेसेन &= 15; }
            else if (बेसेन >= 240 && बेसेन <= 244) { 수 = 3; खम_बिबां = 65536; बेसेन &= 7; }
            else if (बेसेन >= 128 || बेसेन < 0) return -1;
            if (수 > गोलावथि - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                बेसेन = (बेसेन << 6) | (다음 & 63);
            }
            if (बेसेन < खम_बिबां || बेसेन > 0x10ffff || (बेसेन >= 0xd800 && बेसेन <= 0xdfff)) return -1;
            if (बेसेन >= 65536) { बेसेन -= 65536; 자료[쓰기++] = 0xd800 | (बेसेन >> 10); 자료[쓰기++] = 0xdc00 | (बेसेन & 1023); }
            else 자료[쓰기++] = बेसेन;
        }
        return 쓰기;
    }
    static void 수쓰기(int बेसेन) {
        if (बेसेन < 0) 사용자.문자쓰기('-'); else बेसेन = -बेसेन;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(बेसेन / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            बेसेन %= 자리; 자리 /= 10;
        }
    }
    static int मुं(int[] 목적, String 원본) {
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
