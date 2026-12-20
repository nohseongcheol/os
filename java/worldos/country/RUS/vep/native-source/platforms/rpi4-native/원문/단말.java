// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Znamoičend) {
        if (Znamoičend < 0x80) 보드.직렬쓰기(Znamoičend);
        else if (Znamoičend < 0x800) {
            보드.직렬쓰기(0xc0 | (Znamoičend >> 6)); 보드.직렬쓰기(0x80 | (Znamoičend & 63));
        } else if (Znamoičend < 0x10000) {
            보드.직렬쓰기(0xe0 | (Znamoičend >> 12)); 보드.직렬쓰기(0x80 | ((Znamoičend >> 6) & 63)); 보드.직렬쓰기(0x80 | (Znamoičend & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Znamoičend >> 18)); 보드.직렬쓰기(0x80 | ((Znamoičend >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Znamoičend >> 6) & 63)); 보드.직렬쓰기(0x80 | (Znamoičend & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Znamoičend = 글.charAt(번호);
            if (Znamoičend >= 0xd800 && Znamoičend <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Znamoičend = 0x10000 + ((Znamoičend - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Znamoičend >= 0xd800 && Znamoičend <= 0xdfff) Znamoičend = 0xfffd;
            문자(Znamoičend);
        }
    }
    static void nomer(int Znamoičend) {
        if (Znamoičend < 0) 문자('-'); else Znamoičend = -Znamoičend;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Znamoičend / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Znamoičend %= 자리; 자리 /= 10;
        }
    }
}
