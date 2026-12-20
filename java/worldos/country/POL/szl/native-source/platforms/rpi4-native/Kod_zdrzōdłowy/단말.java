// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Werta) {
        if (Werta < 0x80) 보드.직렬쓰기(Werta);
        else if (Werta < 0x800) {
            보드.직렬쓰기(0xc0 | (Werta >> 6)); 보드.직렬쓰기(0x80 | (Werta & 63));
        } else if (Werta < 0x10000) {
            보드.직렬쓰기(0xe0 | (Werta >> 12)); 보드.직렬쓰기(0x80 | ((Werta >> 6) & 63)); 보드.직렬쓰기(0x80 | (Werta & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Werta >> 18)); 보드.직렬쓰기(0x80 | ((Werta >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Werta >> 6) & 63)); 보드.직렬쓰기(0x80 | (Werta & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Werta = 글.charAt(번호);
            if (Werta >= 0xd800 && Werta <= 0xdbff && 번호 + 1 < 글.length()) {
                int Spodek = 글.charAt(번호 + 1);
                if (Spodek >= 0xdc00 && Spodek <= 0xdfff) {
                    Werta = 0x10000 + ((Werta - 0xd800) << 10) + Spodek - 0xdc00; 번호++;
                }
            }
            if (Werta >= 0xd800 && Werta <= 0xdfff) Werta = 0xfffd;
            문자(Werta);
        }
    }
    static void ličba(int Werta) {
        if (Werta < 0) 문자('-'); else Werta = -Werta;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Werta / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Werta %= 자리; 자리 /= 10;
        }
    }
}
