// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Valè) {
        if (Valè < 0x80) 보드.직렬쓰기(Valè);
        else if (Valè < 0x800) {
            보드.직렬쓰기(0xc0 | (Valè >> 6)); 보드.직렬쓰기(0x80 | (Valè & 63));
        } else if (Valè < 0x10000) {
            보드.직렬쓰기(0xe0 | (Valè >> 12)); 보드.직렬쓰기(0x80 | ((Valè >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valè & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Valè >> 18)); 보드.직렬쓰기(0x80 | ((Valè >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Valè >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valè & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Valè = 글.charAt(번호);
            if (Valè >= 0xd800 && Valè <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Valè = 0x10000 + ((Valè - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Valè >= 0xd800 && Valè <= 0xdfff) Valè = 0xfffd;
            문자(Valè);
        }
    }
    static void nimewo(int Valè) {
        if (Valè < 0) 문자('-'); else Valè = -Valè;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Valè / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Valè %= 자리; 자리 /= 10;
        }
    }
}
