// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Käänang_of_dateinööm) {
        if (Käänang_of_dateinööm < 0x80) 보드.직렬쓰기(Käänang_of_dateinööm);
        else if (Käänang_of_dateinööm < 0x800) {
            보드.직렬쓰기(0xc0 | (Käänang_of_dateinööm >> 6)); 보드.직렬쓰기(0x80 | (Käänang_of_dateinööm & 63));
        } else if (Käänang_of_dateinööm < 0x10000) {
            보드.직렬쓰기(0xe0 | (Käänang_of_dateinööm >> 12)); 보드.직렬쓰기(0x80 | ((Käänang_of_dateinööm >> 6) & 63)); 보드.직렬쓰기(0x80 | (Käänang_of_dateinööm & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Käänang_of_dateinööm >> 18)); 보드.직렬쓰기(0x80 | ((Käänang_of_dateinööm >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Käänang_of_dateinööm >> 6) & 63)); 보드.직렬쓰기(0x80 | (Käänang_of_dateinööm & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Käänang_of_dateinööm = 글.charAt(번호);
            if (Käänang_of_dateinööm >= 0xd800 && Käänang_of_dateinööm <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Käänang_of_dateinööm = 0x10000 + ((Käänang_of_dateinööm - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Käänang_of_dateinööm >= 0xd800 && Käänang_of_dateinööm <= 0xdfff) Käänang_of_dateinööm = 0xfffd;
            문자(Käänang_of_dateinööm);
        }
    }
    static void 수(int Käänang_of_dateinööm) {
        if (Käänang_of_dateinööm < 0) 문자('-'); else Käänang_of_dateinööm = -Käänang_of_dateinööm;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Käänang_of_dateinööm / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Käänang_of_dateinööm %= 자리; 자리 /= 10;
        }
    }
}
