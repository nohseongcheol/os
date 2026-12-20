// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Boleng) {
        if (Boleng < 0x80) 보드.직렬쓰기(Boleng);
        else if (Boleng < 0x800) {
            보드.직렬쓰기(0xc0 | (Boleng >> 6)); 보드.직렬쓰기(0x80 | (Boleng & 63));
        } else if (Boleng < 0x10000) {
            보드.직렬쓰기(0xe0 | (Boleng >> 12)); 보드.직렬쓰기(0x80 | ((Boleng >> 6) & 63)); 보드.직렬쓰기(0x80 | (Boleng & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Boleng >> 18)); 보드.직렬쓰기(0x80 | ((Boleng >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Boleng >> 6) & 63)); 보드.직렬쓰기(0x80 | (Boleng & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Boleng = 글.charAt(번호);
            if (Boleng >= 0xd800 && Boleng <= 0xdbff && 번호 + 1 < 글.length()) {
                int Tlase = 글.charAt(번호 + 1);
                if (Tlase >= 0xdc00 && Tlase <= 0xdfff) {
                    Boleng = 0x10000 + ((Boleng - 0xd800) << 10) + Tlase - 0xdc00; 번호++;
                }
            }
            if (Boleng >= 0xd800 && Boleng <= 0xdfff) Boleng = 0xfffd;
            문자(Boleng);
        }
    }
    static void 수(int Boleng) {
        if (Boleng < 0) 문자('-'); else Boleng = -Boleng;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Boleng / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Boleng %= 자리; 자리 /= 10;
        }
    }
}
