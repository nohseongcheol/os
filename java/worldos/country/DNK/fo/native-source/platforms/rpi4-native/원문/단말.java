// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Virði) {
        if (Virði < 0x80) 보드.직렬쓰기(Virði);
        else if (Virði < 0x800) {
            보드.직렬쓰기(0xc0 | (Virði >> 6)); 보드.직렬쓰기(0x80 | (Virði & 63));
        } else if (Virði < 0x10000) {
            보드.직렬쓰기(0xe0 | (Virði >> 12)); 보드.직렬쓰기(0x80 | ((Virði >> 6) & 63)); 보드.직렬쓰기(0x80 | (Virði & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Virði >> 18)); 보드.직렬쓰기(0x80 | ((Virði >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Virði >> 6) & 63)); 보드.직렬쓰기(0x80 | (Virði & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Virði = 글.charAt(번호);
            if (Virði >= 0xd800 && Virði <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Virði = 0x10000 + ((Virði - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Virði >= 0xd800 && Virði <= 0xdfff) Virði = 0xfffd;
            문자(Virði);
        }
    }
    static void tal(int Virði) {
        if (Virði < 0) 문자('-'); else Virði = -Virði;
        int 자리 = 1000000000;
        boolean Koyr = false;
        while (자리 > 0) {
            int 숫자 = -(Virði / 자리);
            if (숫자 != 0 || Koyr || 자리 == 1) { 문자('0' + 숫자); Koyr = true; }
            Virði %= 자리; 자리 /= 10;
        }
    }
}
