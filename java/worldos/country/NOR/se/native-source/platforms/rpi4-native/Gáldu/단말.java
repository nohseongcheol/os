// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void čálamearka(int Árvu) {
        if (Árvu < 0x80) 보드.직렬쓰기(Árvu);
        else if (Árvu < 0x800) {
            보드.직렬쓰기(0xc0 | (Árvu >> 6)); 보드.직렬쓰기(0x80 | (Árvu & 63));
        } else if (Árvu < 0x10000) {
            보드.직렬쓰기(0xe0 | (Árvu >> 12)); 보드.직렬쓰기(0x80 | ((Árvu >> 6) & 63)); 보드.직렬쓰기(0x80 | (Árvu & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Árvu >> 18)); 보드.직렬쓰기(0x80 | ((Árvu >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Árvu >> 6) & 63)); 보드.직렬쓰기(0x80 | (Árvu & 63));
        }
    }
    static void Čále(String teaksta) {
        for (int 번호 = 0; 번호 < teaksta.length(); 번호++) {
            int Árvu = teaksta.charAt(번호);
            if (Árvu >= 0xd800 && Árvu <= 0xdbff && 번호 + 1 < teaksta.length()) {
                int 아래 = teaksta.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Árvu = 0x10000 + ((Árvu - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Árvu >= 0xd800 && Árvu <= 0xdfff) Árvu = 0xfffd;
            čálamearka(Árvu);
        }
    }
    static void nummar(int Árvu) {
        if (Árvu < 0) čálamearka('-'); else Árvu = -Árvu;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Árvu / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { čálamearka('0' + 숫자); 시작 = true; }
            Árvu %= 자리; 자리 /= 10;
        }
    }
}
