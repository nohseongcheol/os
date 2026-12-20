// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Sisindvo) {
        if (Sisindvo < 0x80) 보드.직렬쓰기(Sisindvo);
        else if (Sisindvo < 0x800) {
            보드.직렬쓰기(0xc0 | (Sisindvo >> 6)); 보드.직렬쓰기(0x80 | (Sisindvo & 63));
        } else if (Sisindvo < 0x10000) {
            보드.직렬쓰기(0xe0 | (Sisindvo >> 12)); 보드.직렬쓰기(0x80 | ((Sisindvo >> 6) & 63)); 보드.직렬쓰기(0x80 | (Sisindvo & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Sisindvo >> 18)); 보드.직렬쓰기(0x80 | ((Sisindvo >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Sisindvo >> 6) & 63)); 보드.직렬쓰기(0x80 | (Sisindvo & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Sisindvo = 글.charAt(번호);
            if (Sisindvo >= 0xd800 && Sisindvo <= 0xdbff && 번호 + 1 < 글.length()) {
                int Phansi = 글.charAt(번호 + 1);
                if (Phansi >= 0xdc00 && Phansi <= 0xdfff) {
                    Sisindvo = 0x10000 + ((Sisindvo - 0xd800) << 10) + Phansi - 0xdc00; 번호++;
                }
            }
            if (Sisindvo >= 0xd800 && Sisindvo <= 0xdfff) Sisindvo = 0xfffd;
            문자(Sisindvo);
        }
    }
    static void 수(int Sisindvo) {
        if (Sisindvo < 0) 문자('-'); else Sisindvo = -Sisindvo;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Sisindvo / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Sisindvo %= 자리; 자리 /= 10;
        }
    }
}
