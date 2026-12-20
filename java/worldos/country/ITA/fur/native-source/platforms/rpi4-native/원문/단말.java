// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Valôr) {
        if (Valôr < 0x80) 보드.직렬쓰기(Valôr);
        else if (Valôr < 0x800) {
            보드.직렬쓰기(0xc0 | (Valôr >> 6)); 보드.직렬쓰기(0x80 | (Valôr & 63));
        } else if (Valôr < 0x10000) {
            보드.직렬쓰기(0xe0 | (Valôr >> 12)); 보드.직렬쓰기(0x80 | ((Valôr >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valôr & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Valôr >> 18)); 보드.직렬쓰기(0x80 | ((Valôr >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Valôr >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valôr & 63));
        }
    }
    static void Scrivi(String Test) {
        for (int 번호 = 0; 번호 < Test.length(); 번호++) {
            int Valôr = Test.charAt(번호);
            if (Valôr >= 0xd800 && Valôr <= 0xdbff && 번호 + 1 < Test.length()) {
                int 아래 = Test.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Valôr = 0x10000 + ((Valôr - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Valôr >= 0xd800 && Valôr <= 0xdfff) Valôr = 0xfffd;
            문자(Valôr);
        }
    }
    static void numar(int Valôr) {
        if (Valôr < 0) 문자('-'); else Valôr = -Valôr;
        int 자리 = 1000000000;
        boolean Eseguis = false;
        while (자리 > 0) {
            int 숫자 = -(Valôr / 자리);
            if (숫자 != 0 || Eseguis || 자리 == 1) { 문자('0' + 숫자); Eseguis = true; }
            Valôr %= 자리; 자리 /= 10;
        }
    }
}
