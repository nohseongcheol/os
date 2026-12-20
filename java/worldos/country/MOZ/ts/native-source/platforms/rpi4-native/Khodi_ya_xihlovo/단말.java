// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Ntikelo) {
        if (Ntikelo < 0x80) 보드.직렬쓰기(Ntikelo);
        else if (Ntikelo < 0x800) {
            보드.직렬쓰기(0xc0 | (Ntikelo >> 6)); 보드.직렬쓰기(0x80 | (Ntikelo & 63));
        } else if (Ntikelo < 0x10000) {
            보드.직렬쓰기(0xe0 | (Ntikelo >> 12)); 보드.직렬쓰기(0x80 | ((Ntikelo >> 6) & 63)); 보드.직렬쓰기(0x80 | (Ntikelo & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Ntikelo >> 18)); 보드.직렬쓰기(0x80 | ((Ntikelo >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Ntikelo >> 6) & 63)); 보드.직렬쓰기(0x80 | (Ntikelo & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Ntikelo = 글.charAt(번호);
            if (Ntikelo >= 0xd800 && Ntikelo <= 0xdbff && 번호 + 1 < 글.length()) {
                int Ehansi = 글.charAt(번호 + 1);
                if (Ehansi >= 0xdc00 && Ehansi <= 0xdfff) {
                    Ntikelo = 0x10000 + ((Ntikelo - 0xd800) << 10) + Ehansi - 0xdc00; 번호++;
                }
            }
            if (Ntikelo >= 0xd800 && Ntikelo <= 0xdfff) Ntikelo = 0xfffd;
            문자(Ntikelo);
        }
    }
    static void 수(int Ntikelo) {
        if (Ntikelo < 0) 문자('-'); else Ntikelo = -Ntikelo;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Ntikelo / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Ntikelo %= 자리; 자리 /= 10;
        }
    }
}
