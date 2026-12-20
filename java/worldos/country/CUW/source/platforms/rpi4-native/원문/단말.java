// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Balor) {
        if (Balor < 0x80) 보드.직렬쓰기(Balor);
        else if (Balor < 0x800) {
            보드.직렬쓰기(0xc0 | (Balor >> 6)); 보드.직렬쓰기(0x80 | (Balor & 63));
        } else if (Balor < 0x10000) {
            보드.직렬쓰기(0xe0 | (Balor >> 12)); 보드.직렬쓰기(0x80 | ((Balor >> 6) & 63)); 보드.직렬쓰기(0x80 | (Balor & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Balor >> 18)); 보드.직렬쓰기(0x80 | ((Balor >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Balor >> 6) & 63)); 보드.직렬쓰기(0x80 | (Balor & 63));
        }
    }
    static void 쓰기(String teksto) {
        for (int 번호 = 0; 번호 < teksto.length(); 번호++) {
            int Balor = teksto.charAt(번호);
            if (Balor >= 0xd800 && Balor <= 0xdbff && 번호 + 1 < teksto.length()) {
                int 아래 = teksto.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Balor = 0x10000 + ((Balor - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Balor >= 0xd800 && Balor <= 0xdfff) Balor = 0xfffd;
            문자(Balor);
        }
    }
    static void 수(int Balor) {
        if (Balor < 0) 문자('-'); else Balor = -Balor;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Balor / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Balor %= 자리; 자리 /= 10;
        }
    }
}
