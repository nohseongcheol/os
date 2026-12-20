// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Ainas 공통 출력 및 ASCII archìviu Nùmene 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int Longària) {
        int 읽기 = 0, 쓰기 = 0;
        if (Longària >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < Longària) {
            int Valore = 자료[읽기++], numeru = 0, 최소 = 0;
            if (Valore >= 194 && Valore <= 223) { numeru = 1; 최소 = 128; Valore &= 31; }
            else if (Valore >= 224 && Valore <= 239) { numeru = 2; 최소 = 2048; Valore &= 15; }
            else if (Valore >= 240 && Valore <= 244) { numeru = 3; 최소 = 65536; Valore &= 7; }
            else if (Valore >= 128 || Valore < 0) return -1;
            if (numeru > Longària - 읽기) return -1;
            for (int i = 0; i < numeru; i++) {
                int Imbeniente = 자료[읽기++]; if ((Imbeniente & 192) != 128) return -1;
                Valore = (Valore << 6) | (Imbeniente & 63);
            }
            if (Valore < 최소 || Valore > 0x10ffff || (Valore >= 0xd800 && Valore <= 0xdfff)) return -1;
            if (Valore >= 65536) { Valore -= 65536; 자료[쓰기++] = 0xd800 | (Valore >> 10); 자료[쓰기++] = 0xdc00 | (Valore & 1023); }
            else 자료[쓰기++] = Valore;
        }
        return 쓰기;
    }
    static void 수쓰기(int Valore) {
        if (Valore < 0) 사용자.문자쓰기('-'); else Valore = -Valore;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int numeru = -(Valore / 자리);
            if (numeru != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + numeru); 시작 = true; }
            Valore %= 자리; 자리 /= 10;
        }
    }
    static int Nùmene(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int numeru = 0; numeru < 목적.length; numeru++) 목적[numeru] = numeru < 원본.length() ? 원본.charAt(numeru) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int numeru = 0; numeru < 가.length(); numeru++) if (가.charAt(numeru) != 나.charAt(numeru)) return false;
        return true;
    }
}
