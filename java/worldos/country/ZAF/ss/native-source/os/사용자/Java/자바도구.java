// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Libhokisi_Lemathulusi 공통 출력 및 ASCII Lifayela libito 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int Budze) {
        int 읽기 = 0, 쓰기 = 0;
        if (Budze >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < Budze) {
            int Sisindvo = 자료[읽기++], 수 = 0, Iminimamu = 0;
            if (Sisindvo >= 194 && Sisindvo <= 223) { 수 = 1; Iminimamu = 128; Sisindvo &= 31; }
            else if (Sisindvo >= 224 && Sisindvo <= 239) { 수 = 2; Iminimamu = 2048; Sisindvo &= 15; }
            else if (Sisindvo >= 240 && Sisindvo <= 244) { 수 = 3; Iminimamu = 65536; Sisindvo &= 7; }
            else if (Sisindvo >= 128 || Sisindvo < 0) return -1;
            if (수 > Budze - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int Lokulandzelako = 자료[읽기++]; if ((Lokulandzelako & 192) != 128) return -1;
                Sisindvo = (Sisindvo << 6) | (Lokulandzelako & 63);
            }
            if (Sisindvo < Iminimamu || Sisindvo > 0x10ffff || (Sisindvo >= 0xd800 && Sisindvo <= 0xdfff)) return -1;
            if (Sisindvo >= 65536) { Sisindvo -= 65536; 자료[쓰기++] = 0xd800 | (Sisindvo >> 10); 자료[쓰기++] = 0xdc00 | (Sisindvo & 1023); }
            else 자료[쓰기++] = Sisindvo;
        }
        return 쓰기;
    }
    static void 수쓰기(int Sisindvo) {
        if (Sisindvo < 0) 사용자.문자쓰기('-'); else Sisindvo = -Sisindvo;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Sisindvo / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            Sisindvo %= 자리; 자리 /= 10;
        }
    }
    static int libito(int[] 목적, String 원본) {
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
