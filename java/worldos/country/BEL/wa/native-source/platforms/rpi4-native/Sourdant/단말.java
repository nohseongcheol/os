// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Valixhance) {
        if (Valixhance < 0x80) 보드.직렬쓰기(Valixhance);
        else if (Valixhance < 0x800) {
            보드.직렬쓰기(0xc0 | (Valixhance >> 6)); 보드.직렬쓰기(0x80 | (Valixhance & 63));
        } else if (Valixhance < 0x10000) {
            보드.직렬쓰기(0xe0 | (Valixhance >> 12)); 보드.직렬쓰기(0x80 | ((Valixhance >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valixhance & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Valixhance >> 18)); 보드.직렬쓰기(0x80 | ((Valixhance >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Valixhance >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valixhance & 63));
        }
    }
    static void Sicrire(String Tecse) {
        for (int 번호 = 0; 번호 < Tecse.length(); 번호++) {
            int Valixhance = Tecse.charAt(번호);
            if (Valixhance >= 0xd800 && Valixhance <= 0xdbff && 번호 + 1 < Tecse.length()) {
                int 아래 = Tecse.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Valixhance = 0x10000 + ((Valixhance - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Valixhance >= 0xd800 && Valixhance <= 0xdfff) Valixhance = 0xfffd;
            문자(Valixhance);
        }
    }
    static void limero(int Valixhance) {
        if (Valixhance < 0) 문자('-'); else Valixhance = -Valixhance;
        int 자리 = 1000000000;
        boolean Enonder_2 = false;
        while (자리 > 0) {
            int 숫자 = -(Valixhance / 자리);
            if (숫자 != 0 || Enonder_2 || 자리 == 1) { 문자('0' + 숫자); Enonder_2 = true; }
            Valixhance %= 자리; 자리 /= 10;
        }
    }
}
