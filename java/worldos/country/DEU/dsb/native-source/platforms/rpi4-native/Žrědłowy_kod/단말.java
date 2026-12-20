// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Gódnota) {
        if (Gódnota < 0x80) 보드.직렬쓰기(Gódnota);
        else if (Gódnota < 0x800) {
            보드.직렬쓰기(0xc0 | (Gódnota >> 6)); 보드.직렬쓰기(0x80 | (Gódnota & 63));
        } else if (Gódnota < 0x10000) {
            보드.직렬쓰기(0xe0 | (Gódnota >> 12)); 보드.직렬쓰기(0x80 | ((Gódnota >> 6) & 63)); 보드.직렬쓰기(0x80 | (Gódnota & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Gódnota >> 18)); 보드.직렬쓰기(0x80 | ((Gódnota >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Gódnota >> 6) & 63)); 보드.직렬쓰기(0x80 | (Gódnota & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Gódnota = 글.charAt(번호);
            if (Gódnota >= 0xd800 && Gódnota <= 0xdbff && 번호 + 1 < 글.length()) {
                int Dołojce = 글.charAt(번호 + 1);
                if (Dołojce >= 0xdc00 && Dołojce <= 0xdfff) {
                    Gódnota = 0x10000 + ((Gódnota - 0xd800) << 10) + Dołojce - 0xdc00; 번호++;
                }
            }
            if (Gódnota >= 0xd800 && Gódnota <= 0xdfff) Gódnota = 0xfffd;
            문자(Gódnota);
        }
    }
    static void numer(int Gódnota) {
        if (Gódnota < 0) 문자('-'); else Gódnota = -Gódnota;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Gódnota / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Gódnota %= 자리; 자리 /= 10;
        }
    }
}
