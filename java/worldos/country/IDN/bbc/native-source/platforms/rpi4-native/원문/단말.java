// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Arga) {
        if (Arga < 0x80) 보드.직렬쓰기(Arga);
        else if (Arga < 0x800) {
            보드.직렬쓰기(0xc0 | (Arga >> 6)); 보드.직렬쓰기(0x80 | (Arga & 63));
        } else if (Arga < 0x10000) {
            보드.직렬쓰기(0xe0 | (Arga >> 12)); 보드.직렬쓰기(0x80 | ((Arga >> 6) & 63)); 보드.직렬쓰기(0x80 | (Arga & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Arga >> 18)); 보드.직렬쓰기(0x80 | ((Arga >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Arga >> 6) & 63)); 보드.직렬쓰기(0x80 | (Arga & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Arga = 글.charAt(번호);
            if (Arga >= 0xd800 && Arga <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Arga = 0x10000 + ((Arga - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Arga >= 0xd800 && Arga <= 0xdfff) Arga = 0xfffd;
            문자(Arga);
        }
    }
    static void 수(int Arga) {
        if (Arga < 0) 문자('-'); else Arga = -Arga;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Arga / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Arga %= 자리; 자리 /= 10;
        }
    }
}
