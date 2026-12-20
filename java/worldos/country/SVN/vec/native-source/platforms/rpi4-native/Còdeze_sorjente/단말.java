// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Vałore) {
        if (Vałore < 0x80) 보드.직렬쓰기(Vałore);
        else if (Vałore < 0x800) {
            보드.직렬쓰기(0xc0 | (Vałore >> 6)); 보드.직렬쓰기(0x80 | (Vałore & 63));
        } else if (Vałore < 0x10000) {
            보드.직렬쓰기(0xe0 | (Vałore >> 12)); 보드.직렬쓰기(0x80 | ((Vałore >> 6) & 63)); 보드.직렬쓰기(0x80 | (Vałore & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Vałore >> 18)); 보드.직렬쓰기(0x80 | ((Vałore >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Vałore >> 6) & 63)); 보드.직렬쓰기(0x80 | (Vałore & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Vałore = 글.charAt(번호);
            if (Vałore >= 0xd800 && Vałore <= 0xdbff && 번호 + 1 < 글.length()) {
                int Zo = 글.charAt(번호 + 1);
                if (Zo >= 0xdc00 && Zo <= 0xdfff) {
                    Vałore = 0x10000 + ((Vałore - 0xd800) << 10) + Zo - 0xdc00; 번호++;
                }
            }
            if (Vałore >= 0xd800 && Vałore <= 0xdfff) Vałore = 0xfffd;
            문자(Vałore);
        }
    }
    static void nùmaro(int Vałore) {
        if (Vałore < 0) 문자('-'); else Vałore = -Vałore;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Vałore / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Vałore %= 자리; 자리 /= 10;
        }
    }
}
