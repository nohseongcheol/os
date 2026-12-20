// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Tibesum) {
        if (Tibesum < 0x80) 보드.직렬쓰기(Tibesum);
        else if (Tibesum < 0x800) {
            보드.직렬쓰기(0xc0 | (Tibesum >> 6)); 보드.직렬쓰기(0x80 | (Tibesum & 63));
        } else if (Tibesum < 0x10000) {
            보드.직렬쓰기(0xe0 | (Tibesum >> 12)); 보드.직렬쓰기(0x80 | ((Tibesum >> 6) & 63)); 보드.직렬쓰기(0x80 | (Tibesum & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Tibesum >> 18)); 보드.직렬쓰기(0x80 | ((Tibesum >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Tibesum >> 6) & 63)); 보드.직렬쓰기(0x80 | (Tibesum & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Tibesum = 글.charAt(번호);
            if (Tibesum >= 0xd800 && Tibesum <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Tibesum = 0x10000 + ((Tibesum - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Tibesum >= 0xd800 && Tibesum <= 0xdfff) Tibesum = 0xfffd;
            문자(Tibesum);
        }
    }
    static void 수(int Tibesum) {
        if (Tibesum < 0) 문자('-'); else Tibesum = -Tibesum;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Tibesum / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Tibesum %= 자리; 자리 /= 10;
        }
    }
}
