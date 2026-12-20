// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Јепселдер 공통 출력 및 ASCII Файл Ады 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int узуны) {
        int 읽기 = 0, 쓰기 = 0;
        if (узуны >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) 읽기 = 3;
        while (읽기 < узуны) {
            int Учуры = 자료[읽기++], номер = 0, 최소 = 0;
            if (Учуры >= 194 && Учуры <= 223) { номер = 1; 최소 = 128; Учуры &= 31; }
            else if (Учуры >= 224 && Учуры <= 239) { номер = 2; 최소 = 2048; Учуры &= 15; }
            else if (Учуры >= 240 && Учуры <= 244) { номер = 3; 최소 = 65536; Учуры &= 7; }
            else if (Учуры >= 128 || Учуры < 0) return -1;
            if (номер > узуны - 읽기) return -1;
            for (int i = 0; i < номер; i++) {
                int 다음 = 자료[읽기++]; if ((다음 & 192) != 128) return -1;
                Учуры = (Учуры << 6) | (다음 & 63);
            }
            if (Учуры < 최소 || Учуры > 0x10ffff || (Учуры >= 0xd800 && Учуры <= 0xdfff)) return -1;
            if (Учуры >= 65536) { Учуры -= 65536; 자료[쓰기++] = 0xd800 | (Учуры >> 10); 자료[쓰기++] = 0xdc00 | (Учуры & 1023); }
            else 자료[쓰기++] = Учуры;
        }
        return 쓰기;
    }
    static void 수쓰기(int Учуры) {
        if (Учуры < 0) 사용자.문자쓰기('-'); else Учуры = -Учуры;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int номер = -(Учуры / 자리);
            if (номер != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + номер); 시작 = true; }
            Учуры %= 자리; 자리 /= 10;
        }
    }
    static int Ады(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int номер = 0; номер < 목적.length; номер++) 목적[номер] = номер < 원본.length() ? 원본.charAt(номер) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int номер = 0; номер < 가.length(); номер++) if (가.charAt(номер) != 나.charAt(номер)) return false;
        return true;
    }
}
