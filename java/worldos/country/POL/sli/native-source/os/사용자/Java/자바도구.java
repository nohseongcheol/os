// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Werkzeuge 공통 출력 및 ASCII Datei 이름 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int 길이) {
        int 읽기 = 0, 쓰기 = 0;
        if (길이 >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < 길이) {
            int Kennung_oder_Dateinoame = 자료[읽기++], 수 = 0, 최소 = 0;
            if (Kennung_oder_Dateinoame >= 194 && Kennung_oder_Dateinoame <= 223) { 수 = 1; 최소 = 128; Kennung_oder_Dateinoame &= 31; }
            else if (Kennung_oder_Dateinoame >= 224 && Kennung_oder_Dateinoame <= 239) { 수 = 2; 최소 = 2048; Kennung_oder_Dateinoame &= 15; }
            else if (Kennung_oder_Dateinoame >= 240 && Kennung_oder_Dateinoame <= 244) { 수 = 3; 최소 = 65536; Kennung_oder_Dateinoame &= 7; }
            else if (Kennung_oder_Dateinoame >= 128 || Kennung_oder_Dateinoame < 0) return -1;
            if (수 > 길이 - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Kennung_oder_Dateinoame = (Kennung_oder_Dateinoame << 6) | (다음 & 63);
            }
            if (Kennung_oder_Dateinoame < 최소 || Kennung_oder_Dateinoame > 0x10ffff || (Kennung_oder_Dateinoame >= 0xd800 && Kennung_oder_Dateinoame <= 0xdfff)) return -1;
            if (Kennung_oder_Dateinoame >= 65536) { Kennung_oder_Dateinoame -= 65536; 자료[쓰기++] = 0xd800 | (Kennung_oder_Dateinoame >> 10); 자료[쓰기++] = 0xdc00 | (Kennung_oder_Dateinoame & 1023); }
            else 자료[쓰기++] = Kennung_oder_Dateinoame;
        }
        return 쓰기;
    }
    static void 수쓰기(int Kennung_oder_Dateinoame) {
        if (Kennung_oder_Dateinoame < 0) 사용자.문자쓰기('-'); else Kennung_oder_Dateinoame = -Kennung_oder_Dateinoame;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Kennung_oder_Dateinoame / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            Kennung_oder_Dateinoame %= 자리; 자리 /= 10;
        }
    }
    static int 이름(int[] 목적, String 원본) {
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
