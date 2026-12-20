// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Hinna) {
        if (Hinna < 0x80) 보드.직렬쓰기(Hinna);
        else if (Hinna < 0x800) {
            보드.직렬쓰기(0xc0 | (Hinna >> 6)); 보드.직렬쓰기(0x80 | (Hinna & 63));
        } else if (Hinna < 0x10000) {
            보드.직렬쓰기(0xe0 | (Hinna >> 12)); 보드.직렬쓰기(0x80 | ((Hinna >> 6) & 63)); 보드.직렬쓰기(0x80 | (Hinna & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Hinna >> 18)); 보드.직렬쓰기(0x80 | ((Hinna >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Hinna >> 6) & 63)); 보드.직렬쓰기(0x80 | (Hinna & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Hinna = 글.charAt(번호);
            if (Hinna >= 0xd800 && Hinna <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Hinna = 0x10000 + ((Hinna - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Hinna >= 0xd800 && Hinna <= 0xdfff) Hinna = 0xfffd;
            문자(Hinna);
        }
    }
    static void 수(int Hinna) {
        if (Hinna < 0) 문자('-'); else Hinna = -Hinna;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Hinna / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Hinna %= 자리; 자리 /= 10;
        }
    }
}
