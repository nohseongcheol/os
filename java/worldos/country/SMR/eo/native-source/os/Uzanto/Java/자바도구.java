// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 Iloj 공통 Eligo 및 ASCII Dosiero Nomo 처리. */
public final class 자바도구 {
    /** UTF-8 bitoko 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 Malakcepti. */
    static int 원문해독(int[] datumo, int longo) {
        int Lego = 0, Skribo = 0;
        if (longo >= 3 && datumo[0] == 239 && datumo[1] == 187 && datumo[2] == 191) Lego = 3;
        while (Lego < longo) {
            int Valoro = datumo[Lego++], nombro = 0, minimumo = 0;
            if (Valoro >= 194 && Valoro <= 223) { nombro = 1; minimumo = 128; Valoro &= 31; }
            else if (Valoro >= 224 && Valoro <= 239) { nombro = 2; minimumo = 2048; Valoro &= 15; }
            else if (Valoro >= 240 && Valoro <= 244) { nombro = 3; minimumo = 65536; Valoro &= 7; }
            else if (Valoro >= 128 || Valoro < 0) return -1;
            if (nombro > longo - Lego) return -1;
            for (int i = 0; i < nombro; i++) {
                int Antaŭen = datumo[Lego++]; if ((Antaŭen & 192) != 128) return -1;
                Valoro = (Valoro << 6) | (Antaŭen & 63);
            }
            if (Valoro < minimumo || Valoro > 0x10ffff || (Valoro >= 0xd800 && Valoro <= 0xdfff)) return -1;
            if (Valoro >= 65536) { Valoro -= 65536; datumo[Skribo++] = 0xd800 | (Valoro >> 10); datumo[Skribo++] = 0xdc00 | (Valoro & 1023); }
            else datumo[Skribo++] = Valoro;
        }
        return Skribo;
    }
    static void 수쓰기(int Valoro) {
        if (Valoro < 0) Uzanto.문자쓰기('-'); else Valoro = -Valoro;
        int 자리 = 1000000000;
        boolean Ruli = false;
        while (자리 != 0) {
            int nombro = -(Valoro / 자리);
            if (nombro != 0 || Ruli || 자리 == 1) { Uzanto.문자쓰기('0' + nombro); Ruli = true; }
            Valoro %= 자리; 자리 /= 10;
        }
    }
    static int Nomo(int[] 목적, String 원본) {
        if (원본.length() >= 목적.length) return -1;
        for (int nombro = 0; nombro < 목적.length; nombro++) 목적[nombro] = nombro < 원본.length() ? 원본.charAt(nombro) : 0;
        return 원본.length();
    }
    static boolean 같음(String 가, String 나) {
        if (가.length() != 나.length()) return false;
        for (int nombro = 0; nombro < 가.length(); nombro++) if (가.charAt(nombro) != 나.charAt(nombro)) return false;
        return true;
    }
}
