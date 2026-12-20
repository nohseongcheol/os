// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Hornyo) {
        if (Hornyo < 0x80) 보드.직렬쓰기(Hornyo);
        else if (Hornyo < 0x800) {
            보드.직렬쓰기(0xc0 | (Hornyo >> 6)); 보드.직렬쓰기(0x80 | (Hornyo & 63));
        } else if (Hornyo < 0x10000) {
            보드.직렬쓰기(0xe0 | (Hornyo >> 12)); 보드.직렬쓰기(0x80 | ((Hornyo >> 6) & 63)); 보드.직렬쓰기(0x80 | (Hornyo & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Hornyo >> 18)); 보드.직렬쓰기(0x80 | ((Hornyo >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Hornyo >> 6) & 63)); 보드.직렬쓰기(0x80 | (Hornyo & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Hornyo = 글.charAt(번호);
            if (Hornyo >= 0xd800 && Hornyo <= 0xdbff && 번호 + 1 < 글.length()) {
                int Hunda = 글.charAt(번호 + 1);
                if (Hunda >= 0xdc00 && Hunda <= 0xdfff) {
                    Hornyo = 0x10000 + ((Hornyo - 0xd800) << 10) + Hunda - 0xdc00; 번호++;
                }
            }
            if (Hornyo >= 0xd800 && Hornyo <= 0xdfff) Hornyo = 0xfffd;
            문자(Hornyo);
        }
    }
    static void 수(int Hornyo) {
        if (Hornyo < 0) 문자('-'); else Hornyo = -Hornyo;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Hornyo / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Hornyo %= 자리; 자리 /= 10;
        }
    }
}
