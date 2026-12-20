// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Waerd) {
        if (Waerd < 0x80) 보드.직렬쓰기(Waerd);
        else if (Waerd < 0x800) {
            보드.직렬쓰기(0xc0 | (Waerd >> 6)); 보드.직렬쓰기(0x80 | (Waerd & 63));
        } else if (Waerd < 0x10000) {
            보드.직렬쓰기(0xe0 | (Waerd >> 12)); 보드.직렬쓰기(0x80 | ((Waerd >> 6) & 63)); 보드.직렬쓰기(0x80 | (Waerd & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Waerd >> 18)); 보드.직렬쓰기(0x80 | ((Waerd >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Waerd >> 6) & 63)); 보드.직렬쓰기(0x80 | (Waerd & 63));
        }
    }
    static void Sjrieve(String Teks) {
        for (int 번호 = 0; 번호 < Teks.length(); 번호++) {
            int Waerd = Teks.charAt(번호);
            if (Waerd >= 0xd800 && Waerd <= 0xdbff && 번호 + 1 < Teks.length()) {
                int 아래 = Teks.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Waerd = 0x10000 + ((Waerd - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Waerd >= 0xd800 && Waerd <= 0xdfff) Waerd = 0xfffd;
            문자(Waerd);
        }
    }
    static void nómmer(int Waerd) {
        if (Waerd < 0) 문자('-'); else Waerd = -Waerd;
        int 자리 = 1000000000;
        boolean Oetveure = false;
        while (자리 > 0) {
            int 숫자 = -(Waerd / 자리);
            if (숫자 != 0 || Oetveure || 자리 == 1) { 문자('0' + 숫자); Oetveure = true; }
            Waerd %= 자리; 자리 /= 10;
        }
    }
}
