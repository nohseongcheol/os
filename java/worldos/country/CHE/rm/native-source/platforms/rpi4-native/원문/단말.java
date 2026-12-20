// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Valuta) {
        if (Valuta < 0x80) 보드.직렬쓰기(Valuta);
        else if (Valuta < 0x800) {
            보드.직렬쓰기(0xc0 | (Valuta >> 6)); 보드.직렬쓰기(0x80 | (Valuta & 63));
        } else if (Valuta < 0x10000) {
            보드.직렬쓰기(0xe0 | (Valuta >> 12)); 보드.직렬쓰기(0x80 | ((Valuta >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valuta & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Valuta >> 18)); 보드.직렬쓰기(0x80 | ((Valuta >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Valuta >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valuta & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Valuta = 글.charAt(번호);
            if (Valuta >= 0xd800 && Valuta <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Valuta = 0x10000 + ((Valuta - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Valuta >= 0xd800 && Valuta <= 0xdfff) Valuta = 0xfffd;
            문자(Valuta);
        }
    }
    static void numer(int Valuta) {
        if (Valuta < 0) 문자('-'); else Valuta = -Valuta;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Valuta / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Valuta %= 자리; 자리 /= 10;
        }
    }
}
