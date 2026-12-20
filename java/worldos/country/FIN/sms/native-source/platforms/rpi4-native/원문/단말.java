// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Ärvv) {
        if (Ärvv < 0x80) 보드.직렬쓰기(Ärvv);
        else if (Ärvv < 0x800) {
            보드.직렬쓰기(0xc0 | (Ärvv >> 6)); 보드.직렬쓰기(0x80 | (Ärvv & 63));
        } else if (Ärvv < 0x10000) {
            보드.직렬쓰기(0xe0 | (Ärvv >> 12)); 보드.직렬쓰기(0x80 | ((Ärvv >> 6) & 63)); 보드.직렬쓰기(0x80 | (Ärvv & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Ärvv >> 18)); 보드.직렬쓰기(0x80 | ((Ärvv >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Ärvv >> 6) & 63)); 보드.직렬쓰기(0x80 | (Ärvv & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Ärvv = 글.charAt(번호);
            if (Ärvv >= 0xd800 && Ärvv <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Ärvv = 0x10000 + ((Ärvv - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Ärvv >= 0xd800 && Ärvv <= 0xdfff) Ärvv = 0xfffd;
            문자(Ärvv);
        }
    }
    static void nââmar(int Ärvv) {
        if (Ärvv < 0) 문자('-'); else Ärvv = -Ärvv;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Ärvv / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Ärvv %= 자리; 자리 /= 10;
        }
    }
}
