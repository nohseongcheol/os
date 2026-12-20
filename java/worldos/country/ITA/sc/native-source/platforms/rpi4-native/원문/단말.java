// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Valore) {
        if (Valore < 0x80) 보드.직렬쓰기(Valore);
        else if (Valore < 0x800) {
            보드.직렬쓰기(0xc0 | (Valore >> 6)); 보드.직렬쓰기(0x80 | (Valore & 63));
        } else if (Valore < 0x10000) {
            보드.직렬쓰기(0xe0 | (Valore >> 12)); 보드.직렬쓰기(0x80 | ((Valore >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valore & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Valore >> 18)); 보드.직렬쓰기(0x80 | ((Valore >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Valore >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valore & 63));
        }
    }
    static void 쓰기(String Testu) {
        for (int 번호 = 0; 번호 < Testu.length(); 번호++) {
            int Valore = Testu.charAt(번호);
            if (Valore >= 0xd800 && Valore <= 0xdbff && 번호 + 1 < Testu.length()) {
                int 아래 = Testu.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Valore = 0x10000 + ((Valore - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Valore >= 0xd800 && Valore <= 0xdfff) Valore = 0xfffd;
            문자(Valore);
        }
    }
    static void numeru(int Valore) {
        if (Valore < 0) 문자('-'); else Valore = -Valore;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Valore / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Valore %= 자리; 자리 /= 10;
        }
    }
}
