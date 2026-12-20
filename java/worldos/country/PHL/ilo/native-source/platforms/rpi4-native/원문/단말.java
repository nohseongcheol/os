// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Pateg) {
        if (Pateg < 0x80) 보드.직렬쓰기(Pateg);
        else if (Pateg < 0x800) {
            보드.직렬쓰기(0xc0 | (Pateg >> 6)); 보드.직렬쓰기(0x80 | (Pateg & 63));
        } else if (Pateg < 0x10000) {
            보드.직렬쓰기(0xe0 | (Pateg >> 12)); 보드.직렬쓰기(0x80 | ((Pateg >> 6) & 63)); 보드.직렬쓰기(0x80 | (Pateg & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Pateg >> 18)); 보드.직렬쓰기(0x80 | ((Pateg >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Pateg >> 6) & 63)); 보드.직렬쓰기(0x80 | (Pateg & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Pateg = 글.charAt(번호);
            if (Pateg >= 0xd800 && Pateg <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Pateg = 0x10000 + ((Pateg - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Pateg >= 0xd800 && Pateg <= 0xdfff) Pateg = 0xfffd;
            문자(Pateg);
        }
    }
    static void 수(int Pateg) {
        if (Pateg < 0) 문자('-'); else Pateg = -Pateg;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Pateg / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Pateg %= 자리; 자리 /= 10;
        }
    }
}
