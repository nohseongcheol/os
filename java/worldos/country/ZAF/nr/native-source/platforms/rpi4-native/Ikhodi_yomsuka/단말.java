// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Ivelu) {
        if (Ivelu < 0x80) 보드.직렬쓰기(Ivelu);
        else if (Ivelu < 0x800) {
            보드.직렬쓰기(0xc0 | (Ivelu >> 6)); 보드.직렬쓰기(0x80 | (Ivelu & 63));
        } else if (Ivelu < 0x10000) {
            보드.직렬쓰기(0xe0 | (Ivelu >> 12)); 보드.직렬쓰기(0x80 | ((Ivelu >> 6) & 63)); 보드.직렬쓰기(0x80 | (Ivelu & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Ivelu >> 18)); 보드.직렬쓰기(0x80 | ((Ivelu >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Ivelu >> 6) & 63)); 보드.직렬쓰기(0x80 | (Ivelu & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Ivelu = 글.charAt(번호);
            if (Ivelu >= 0xd800 && Ivelu <= 0xdbff && 번호 + 1 < 글.length()) {
                int Phasi = 글.charAt(번호 + 1);
                if (Phasi >= 0xdc00 && Phasi <= 0xdfff) {
                    Ivelu = 0x10000 + ((Ivelu - 0xd800) << 10) + Phasi - 0xdc00; 번호++;
                }
            }
            if (Ivelu >= 0xd800 && Ivelu <= 0xdfff) Ivelu = 0xfffd;
            문자(Ivelu);
        }
    }
    static void 수(int Ivelu) {
        if (Ivelu < 0) 문자('-'); else Ivelu = -Ivelu;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Ivelu / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Ivelu %= 자리; 자리 /= 10;
        }
    }
}
