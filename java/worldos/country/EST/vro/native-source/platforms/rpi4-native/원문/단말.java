// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Väärtüs) {
        if (Väärtüs < 0x80) 보드.직렬쓰기(Väärtüs);
        else if (Väärtüs < 0x800) {
            보드.직렬쓰기(0xc0 | (Väärtüs >> 6)); 보드.직렬쓰기(0x80 | (Väärtüs & 63));
        } else if (Väärtüs < 0x10000) {
            보드.직렬쓰기(0xe0 | (Väärtüs >> 12)); 보드.직렬쓰기(0x80 | ((Väärtüs >> 6) & 63)); 보드.직렬쓰기(0x80 | (Väärtüs & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Väärtüs >> 18)); 보드.직렬쓰기(0x80 | ((Väärtüs >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Väärtüs >> 6) & 63)); 보드.직렬쓰기(0x80 | (Väärtüs & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Väärtüs = 글.charAt(번호);
            if (Väärtüs >= 0xd800 && Väärtüs <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Väärtüs = 0x10000 + ((Väärtüs - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Väärtüs >= 0xd800 && Väärtüs <= 0xdfff) Väärtüs = 0xfffd;
            문자(Väärtüs);
        }
    }
    static void 수(int Väärtüs) {
        if (Väärtüs < 0) 문자('-'); else Väärtüs = -Väärtüs;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Väärtüs / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Väärtüs %= 자리; 자리 /= 10;
        }
    }
}
