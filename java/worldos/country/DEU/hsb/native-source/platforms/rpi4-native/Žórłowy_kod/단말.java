// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Hódnota) {
        if (Hódnota < 0x80) 보드.직렬쓰기(Hódnota);
        else if (Hódnota < 0x800) {
            보드.직렬쓰기(0xc0 | (Hódnota >> 6)); 보드.직렬쓰기(0x80 | (Hódnota & 63));
        } else if (Hódnota < 0x10000) {
            보드.직렬쓰기(0xe0 | (Hódnota >> 12)); 보드.직렬쓰기(0x80 | ((Hódnota >> 6) & 63)); 보드.직렬쓰기(0x80 | (Hódnota & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Hódnota >> 18)); 보드.직렬쓰기(0x80 | ((Hódnota >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Hódnota >> 6) & 63)); 보드.직렬쓰기(0x80 | (Hódnota & 63));
        }
    }
    static void Pisać(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Hódnota = 글.charAt(번호);
            if (Hódnota >= 0xd800 && Hódnota <= 0xdbff && 번호 + 1 < 글.length()) {
                int Deleka = 글.charAt(번호 + 1);
                if (Deleka >= 0xdc00 && Deleka <= 0xdfff) {
                    Hódnota = 0x10000 + ((Hódnota - 0xd800) << 10) + Deleka - 0xdc00; 번호++;
                }
            }
            if (Hódnota >= 0xd800 && Hódnota <= 0xdfff) Hódnota = 0xfffd;
            문자(Hódnota);
        }
    }
    static void čisło(int Hódnota) {
        if (Hódnota < 0) 문자('-'); else Hódnota = -Hódnota;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Hódnota / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Hódnota %= 자리; 자리 /= 10;
        }
    }
}
