// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Parabot 공통 출력 및 ASCII Gambar Ngaran 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] data, int Panjangna) {
        int 읽기 = 0, 쓰기 = 0;
        if (Panjangna >= 3 && data[0] == 239 && data[1] == 187 && data[2] == 191) 읽기 = 3;
        while (읽기 < Panjangna) {
            int Ajén = data[읽기++], 수 = 0, 최소 = 0;
            if (Ajén >= 194 && Ajén <= 223) { 수 = 1; 최소 = 128; Ajén &= 31; }
            else if (Ajén >= 224 && Ajén <= 239) { 수 = 2; 최소 = 2048; Ajén &= 15; }
            else if (Ajén >= 240 && Ajén <= 244) { 수 = 3; 최소 = 65536; Ajén &= 7; }
            else if (Ajén >= 128 || Ajén < 0) return -1;
            if (수 > Panjangna - 읽기) return -1;
            for (int i = 0; i < 수; i++) {
                int Teras = data[읽기++]; if ((Teras & 192) != 128) return -1;
                Ajén = (Ajén << 6) | (Teras & 63);
            }
            if (Ajén < 최소 || Ajén > 0x10ffff || (Ajén >= 0xd800 && Ajén <= 0xdfff)) return -1;
            if (Ajén >= 65536) { Ajén -= 65536; data[쓰기++] = 0xd800 | (Ajén >> 10); data[쓰기++] = 0xdc00 | (Ajén & 1023); }
            else data[쓰기++] = Ajén;
        }
        return 쓰기;
    }
    static void 수쓰기(int Ajén) {
        if (Ajén < 0) 사용자.문자쓰기('-'); else Ajén = -Ajén;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 != 0) {
            int 수 = -(Ajén / 자리);
            if (수 != 0 || 시작 || 자리 == 1) { 사용자.문자쓰기('0' + 수); 시작 = true; }
            Ajén %= 자리; 자리 /= 10;
        }
    }
    static int Ngaran(int[] 목적, String 원본) {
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
