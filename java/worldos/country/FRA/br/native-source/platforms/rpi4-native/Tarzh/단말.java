// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Talvoud) {
        if (Talvoud < 0x80) 보드.직렬쓰기(Talvoud);
        else if (Talvoud < 0x800) {
            보드.직렬쓰기(0xc0 | (Talvoud >> 6)); 보드.직렬쓰기(0x80 | (Talvoud & 63));
        } else if (Talvoud < 0x10000) {
            보드.직렬쓰기(0xe0 | (Talvoud >> 12)); 보드.직렬쓰기(0x80 | ((Talvoud >> 6) & 63)); 보드.직렬쓰기(0x80 | (Talvoud & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Talvoud >> 18)); 보드.직렬쓰기(0x80 | ((Talvoud >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Talvoud >> 6) & 63)); 보드.직렬쓰기(0x80 | (Talvoud & 63));
        }
    }
    static void Skrivañ(String Testenn) {
        for (int 번호 = 0; 번호 < Testenn.length(); 번호++) {
            int Talvoud = Testenn.charAt(번호);
            if (Talvoud >= 0xd800 && Talvoud <= 0xdbff && 번호 + 1 < Testenn.length()) {
                int En_traoñ = Testenn.charAt(번호 + 1);
                if (En_traoñ >= 0xdc00 && En_traoñ <= 0xdfff) {
                    Talvoud = 0x10000 + ((Talvoud - 0xd800) << 10) + En_traoñ - 0xdc00; 번호++;
                }
            }
            if (Talvoud >= 0xd800 && Talvoud <= 0xdfff) Talvoud = 0xfffd;
            문자(Talvoud);
        }
    }
    static void niver(int Talvoud) {
        if (Talvoud < 0) 문자('-'); else Talvoud = -Talvoud;
        int 자리 = 1000000000;
        boolean Seveniñ_2 = false;
        while (자리 > 0) {
            int 숫자 = -(Talvoud / 자리);
            if (숫자 != 0 || Seveniñ_2 || 자리 == 1) { 문자('0' + 숫자); Seveniñ_2 = true; }
            Talvoud %= 자리; 자리 /= 10;
        }
    }
}
