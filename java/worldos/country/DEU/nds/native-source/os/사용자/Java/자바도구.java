// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Warktüüch 공통 Utgaav 및 ASCII Datei Naam 처리. */
public final class 자바도구 {
    /** UTF-8 바이트 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 거부. */
    static int 원문해독(int[] 자료, int Längd) {
        int Lesen = 0, Schrieven = 0;
        if (Längd >= 3 && 자료[0] == 239 && 자료[1] == 187 && 자료[2] == 191) Lesen = 3;
        while (Lesen < Längd) {
            int Wert = 자료[Lesen++], Nummer = 0, 최소 = 0;
            if (Wert >= 194 && Wert <= 223) { Nummer = 1; 최소 = 128; Wert &= 31; }
            else if (Wert >= 224 && Wert <= 239) { Nummer = 2; 최소 = 2048; Wert &= 15; }
            else if (Wert >= 240 && Wert <= 244) { Nummer = 3; 최소 = 65536; Wert &= 7; }
            else if (Wert >= 128 || Wert < 0) return -1;
            if (Nummer > Längd - Lesen) return -1;
            for (int i = 0; i < Nummer; i++) {
                int 다음 = 자료[Lesen++]; if ((다음 & 192) != 128) return -1;
                Wert = (Wert << 6) | (다음 & 63);
            }
            if (Wert < 최소 || Wert > 0x10ffff || (Wert >= 0xd800 && Wert <= 0xdfff)) return -1;
            if (Wert >= 65536) { Wert -= 65536; 자료[Schrieven++] = 0xd800 | (Wert >> 10); 자료[Schrieven++] = 0xdc00 | (Wert & 1023); }
            else 자료[Schrieven++] = Wert;
        }
        return Schrieven;
    }
    static void 수쓰기(int Wert) {
        if (Wert < 0) 사용자.문자쓰기('-'); else Wert = -Wert;
        int 자리 = 1000000000;
        boolean Starte = false;
        while (자리 != 0) {
            int Nummer = -(Wert / 자리);
            if (Nummer != 0 || Starte || 자리 == 1) { 사용자.문자쓰기('0' + Nummer); Starte = true; }
            Wert %= 자리; 자리 /= 10;
        }
    }
    static int Naam(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int Nummer = 0; Nummer < 목적.length; Nummer++) 목적[Nummer] = Nummer < 원본.length() ? 원본.charAt(Nummer) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int Nummer = 0; Nummer < 가.length(); Nummer++) if (가.charAt(Nummer) != 나.charAt(Nummer)) return false;
        return true;
    }
}
