// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Wearde) {
        if (Wearde < 0x80) 보드.직렬쓰기(Wearde);
        else if (Wearde < 0x800) {
            보드.직렬쓰기(0xc0 | (Wearde >> 6)); 보드.직렬쓰기(0x80 | (Wearde & 63));
        } else if (Wearde < 0x10000) {
            보드.직렬쓰기(0xe0 | (Wearde >> 12)); 보드.직렬쓰기(0x80 | ((Wearde >> 6) & 63)); 보드.직렬쓰기(0x80 | (Wearde & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Wearde >> 18)); 보드.직렬쓰기(0x80 | ((Wearde >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Wearde >> 6) & 63)); 보드.직렬쓰기(0x80 | (Wearde & 63));
        }
    }
    static void Skriuwe(String Tekst) {
        for (int 번호 = 0; 번호 < Tekst.length(); 번호++) {
            int Wearde = Tekst.charAt(번호);
            if (Wearde >= 0xd800 && Wearde <= 0xdbff && 번호 + 1 < Tekst.length()) {
                int Under = Tekst.charAt(번호 + 1);
                if (Under >= 0xdc00 && Under <= 0xdfff) {
                    Wearde = 0x10000 + ((Wearde - 0xd800) << 10) + Under - 0xdc00; 번호++;
                }
            }
            if (Wearde >= 0xd800 && Wearde <= 0xdfff) Wearde = 0xfffd;
            문자(Wearde);
        }
    }
    static void nûmer(int Wearde) {
        if (Wearde < 0) 문자('-'); else Wearde = -Wearde;
        int 자리 = 1000000000;
        boolean Start = false;
        while (자리 > 0) {
            int 숫자 = -(Wearde / 자리);
            if (숫자 != 0 || Start || 자리 == 1) { 문자('0' + 숫자); Start = true; }
            Wearde %= 자리; 자리 /= 10;
        }
    }
}
