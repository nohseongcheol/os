// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Duudhaa) {
        if (Duudhaa < 0x80) 보드.직렬쓰기(Duudhaa);
        else if (Duudhaa < 0x800) {
            보드.직렬쓰기(0xc0 | (Duudhaa >> 6)); 보드.직렬쓰기(0x80 | (Duudhaa & 63));
        } else if (Duudhaa < 0x10000) {
            보드.직렬쓰기(0xe0 | (Duudhaa >> 12)); 보드.직렬쓰기(0x80 | ((Duudhaa >> 6) & 63)); 보드.직렬쓰기(0x80 | (Duudhaa & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Duudhaa >> 18)); 보드.직렬쓰기(0x80 | ((Duudhaa >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Duudhaa >> 6) & 63)); 보드.직렬쓰기(0x80 | (Duudhaa & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Duudhaa = 글.charAt(번호);
            if (Duudhaa >= 0xd800 && Duudhaa <= 0xdbff && 번호 + 1 < 글.length()) {
                int Jala = 글.charAt(번호 + 1);
                if (Jala >= 0xdc00 && Jala <= 0xdfff) {
                    Duudhaa = 0x10000 + ((Duudhaa - 0xd800) << 10) + Jala - 0xdc00; 번호++;
                }
            }
            if (Duudhaa >= 0xd800 && Duudhaa <= 0xdfff) Duudhaa = 0xfffd;
            문자(Duudhaa);
        }
    }
    static void 수(int Duudhaa) {
        if (Duudhaa < 0) 문자('-'); else Duudhaa = -Duudhaa;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Duudhaa / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Duudhaa %= 자리; 자리 /= 10;
        }
    }
}
