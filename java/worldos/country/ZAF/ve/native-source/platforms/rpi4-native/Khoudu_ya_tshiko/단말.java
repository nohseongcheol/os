// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Ndeme) {
        if (Ndeme < 0x80) 보드.직렬쓰기(Ndeme);
        else if (Ndeme < 0x800) {
            보드.직렬쓰기(0xc0 | (Ndeme >> 6)); 보드.직렬쓰기(0x80 | (Ndeme & 63));
        } else if (Ndeme < 0x10000) {
            보드.직렬쓰기(0xe0 | (Ndeme >> 12)); 보드.직렬쓰기(0x80 | ((Ndeme >> 6) & 63)); 보드.직렬쓰기(0x80 | (Ndeme & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Ndeme >> 18)); 보드.직렬쓰기(0x80 | ((Ndeme >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Ndeme >> 6) & 63)); 보드.직렬쓰기(0x80 | (Ndeme & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Ndeme = 글.charAt(번호);
            if (Ndeme >= 0xd800 && Ndeme <= 0xdbff && 번호 + 1 < 글.length()) {
                int Fhasi = 글.charAt(번호 + 1);
                if (Fhasi >= 0xdc00 && Fhasi <= 0xdfff) {
                    Ndeme = 0x10000 + ((Ndeme - 0xd800) << 10) + Fhasi - 0xdc00; 번호++;
                }
            }
            if (Ndeme >= 0xd800 && Ndeme <= 0xdfff) Ndeme = 0xfffd;
            문자(Ndeme);
        }
    }
    static void 수(int Ndeme) {
        if (Ndeme < 0) 문자('-'); else Ndeme = -Ndeme;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Ndeme / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Ndeme %= 자리; 자리 /= 10;
        }
    }
}
