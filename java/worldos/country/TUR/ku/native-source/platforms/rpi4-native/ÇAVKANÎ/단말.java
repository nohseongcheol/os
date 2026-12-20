// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Nirx) {
        if (Nirx < 0x80) 보드.직렬쓰기(Nirx);
        else if (Nirx < 0x800) {
            보드.직렬쓰기(0xc0 | (Nirx >> 6)); 보드.직렬쓰기(0x80 | (Nirx & 63));
        } else if (Nirx < 0x10000) {
            보드.직렬쓰기(0xe0 | (Nirx >> 12)); 보드.직렬쓰기(0x80 | ((Nirx >> 6) & 63)); 보드.직렬쓰기(0x80 | (Nirx & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Nirx >> 18)); 보드.직렬쓰기(0x80 | ((Nirx >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Nirx >> 6) & 63)); 보드.직렬쓰기(0x80 | (Nirx & 63));
        }
    }
    static void Binivîse(String Nivîs) {
        for (int 번호 = 0; 번호 < Nivîs.length(); 번호++) {
            int Nirx = Nivîs.charAt(번호);
            if (Nirx >= 0xd800 && Nirx <= 0xdbff && 번호 + 1 < Nivîs.length()) {
                int 아래 = Nivîs.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Nirx = 0x10000 + ((Nirx - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Nirx >= 0xd800 && Nirx <= 0xdfff) Nirx = 0xfffd;
            문자(Nirx);
        }
    }
    static void 수(int Nirx) {
        if (Nirx < 0) 문자('-'); else Nirx = -Nirx;
        int 자리 = 1000000000;
        boolean Bimeşîne = false;
        while (자리 > 0) {
            int 숫자 = -(Nirx / 자리);
            if (숫자 != 0 || Bimeşîne || 자리 == 1) { 문자('0' + 숫자); Bimeşîne = true; }
            Nirx %= 자리; 자리 /= 10;
        }
    }
}
