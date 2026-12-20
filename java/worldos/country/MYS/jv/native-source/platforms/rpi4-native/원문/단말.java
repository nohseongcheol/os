// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Aji) {
        if (Aji < 0x80) 보드.직렬쓰기(Aji);
        else if (Aji < 0x800) {
            보드.직렬쓰기(0xc0 | (Aji >> 6)); 보드.직렬쓰기(0x80 | (Aji & 63));
        } else if (Aji < 0x10000) {
            보드.직렬쓰기(0xe0 | (Aji >> 12)); 보드.직렬쓰기(0x80 | ((Aji >> 6) & 63)); 보드.직렬쓰기(0x80 | (Aji & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Aji >> 18)); 보드.직렬쓰기(0x80 | ((Aji >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Aji >> 6) & 63)); 보드.직렬쓰기(0x80 | (Aji & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Aji = 글.charAt(번호);
            if (Aji >= 0xd800 && Aji <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Aji = 0x10000 + ((Aji - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Aji >= 0xd800 && Aji <= 0xdfff) Aji = 0xfffd;
            문자(Aji);
        }
    }
    static void 수(int Aji) {
        if (Aji < 0) 문자('-'); else Aji = -Aji;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Aji / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Aji %= 자리; 자리 /= 10;
        }
    }
}
