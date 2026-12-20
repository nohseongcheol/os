// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Wert) {
        if (Wert < 0x80) 보드.직렬쓰기(Wert);
        else if (Wert < 0x800) {
            보드.직렬쓰기(0xc0 | (Wert >> 6)); 보드.직렬쓰기(0x80 | (Wert & 63));
        } else if (Wert < 0x10000) {
            보드.직렬쓰기(0xe0 | (Wert >> 12)); 보드.직렬쓰기(0x80 | ((Wert >> 6) & 63)); 보드.직렬쓰기(0x80 | (Wert & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Wert >> 18)); 보드.직렬쓰기(0x80 | ((Wert >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Wert >> 6) & 63)); 보드.직렬쓰기(0x80 | (Wert & 63));
        }
    }
    static void Schrieven(String Text) {
        for (int 번호 = 0; 번호 < Text.length(); 번호++) {
            int Wert = Text.charAt(번호);
            if (Wert >= 0xd800 && Wert <= 0xdbff && 번호 + 1 < Text.length()) {
                int 아래 = Text.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Wert = 0x10000 + ((Wert - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Wert >= 0xd800 && Wert <= 0xdfff) Wert = 0xfffd;
            문자(Wert);
        }
    }
    static void Nummer(int Wert) {
        if (Wert < 0) 문자('-'); else Wert = -Wert;
        int 자리 = 1000000000;
        boolean Starte = false;
        while (자리 > 0) {
            int 숫자 = -(Wert / 자리);
            if (숫자 != 0 || Starte || 자리 == 1) { 문자('0' + 숫자); Starte = true; }
            Wert %= 자리; 자리 /= 10;
        }
    }
}
