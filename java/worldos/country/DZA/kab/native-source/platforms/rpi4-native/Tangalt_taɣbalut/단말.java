// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void asekkil(int Azal) {
        if (Azal < 0x80) 보드.직렬쓰기(Azal);
        else if (Azal < 0x800) {
            보드.직렬쓰기(0xc0 | (Azal >> 6)); 보드.직렬쓰기(0x80 | (Azal & 63));
        } else if (Azal < 0x10000) {
            보드.직렬쓰기(0xe0 | (Azal >> 12)); 보드.직렬쓰기(0x80 | ((Azal >> 6) & 63)); 보드.직렬쓰기(0x80 | (Azal & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Azal >> 18)); 보드.직렬쓰기(0x80 | ((Azal >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Azal >> 6) & 63)); 보드.직렬쓰기(0x80 | (Azal & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Azal = 글.charAt(번호);
            if (Azal >= 0xd800 && Azal <= 0xdbff && 번호 + 1 < 글.length()) {
                int Ddaw = 글.charAt(번호 + 1);
                if (Ddaw >= 0xdc00 && Ddaw <= 0xdfff) {
                    Azal = 0x10000 + ((Azal - 0xd800) << 10) + Ddaw - 0xdc00; 번호++;
                }
            }
            if (Azal >= 0xd800 && Azal <= 0xdfff) Azal = 0xfffd;
            asekkil(Azal);
        }
    }
    static void 수(int Azal) {
        if (Azal < 0) asekkil('-'); else Azal = -Azal;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Azal / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { asekkil('0' + 숫자); 시작 = true; }
            Azal %= 자리; 자리 /= 10;
        }
    }
}
