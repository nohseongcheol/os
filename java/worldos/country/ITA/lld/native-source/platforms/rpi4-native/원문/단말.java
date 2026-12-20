// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Valur) {
        if (Valur < 0x80) 보드.직렬쓰기(Valur);
        else if (Valur < 0x800) {
            보드.직렬쓰기(0xc0 | (Valur >> 6)); 보드.직렬쓰기(0x80 | (Valur & 63));
        } else if (Valur < 0x10000) {
            보드.직렬쓰기(0xe0 | (Valur >> 12)); 보드.직렬쓰기(0x80 | ((Valur >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valur & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Valur >> 18)); 보드.직렬쓰기(0x80 | ((Valur >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Valur >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valur & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Valur = 글.charAt(번호);
            if (Valur >= 0xd800 && Valur <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Valur = 0x10000 + ((Valur - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Valur >= 0xd800 && Valur <= 0xdfff) Valur = 0xfffd;
            문자(Valur);
        }
    }
    static void numer(int Valur) {
        if (Valur < 0) 문자('-'); else Valur = -Valur;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Valur / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Valur %= 자리; 자리 /= 10;
        }
    }
}
