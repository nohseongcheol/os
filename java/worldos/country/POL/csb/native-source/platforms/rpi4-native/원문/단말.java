// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Wôrtnota) {
        if (Wôrtnota < 0x80) 보드.직렬쓰기(Wôrtnota);
        else if (Wôrtnota < 0x800) {
            보드.직렬쓰기(0xc0 | (Wôrtnota >> 6)); 보드.직렬쓰기(0x80 | (Wôrtnota & 63));
        } else if (Wôrtnota < 0x10000) {
            보드.직렬쓰기(0xe0 | (Wôrtnota >> 12)); 보드.직렬쓰기(0x80 | ((Wôrtnota >> 6) & 63)); 보드.직렬쓰기(0x80 | (Wôrtnota & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Wôrtnota >> 18)); 보드.직렬쓰기(0x80 | ((Wôrtnota >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Wôrtnota >> 6) & 63)); 보드.직렬쓰기(0x80 | (Wôrtnota & 63));
        }
    }
    static void Zapiszë(String Tekst) {
        for (int 번호 = 0; 번호 < Tekst.length(); 번호++) {
            int Wôrtnota = Tekst.charAt(번호);
            if (Wôrtnota >= 0xd800 && Wôrtnota <= 0xdbff && 번호 + 1 < Tekst.length()) {
                int 아래 = Tekst.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Wôrtnota = 0x10000 + ((Wôrtnota - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Wôrtnota >= 0xd800 && Wôrtnota <= 0xdfff) Wôrtnota = 0xfffd;
            문자(Wôrtnota);
        }
    }
    static void lëczba(int Wôrtnota) {
        if (Wôrtnota < 0) 문자('-'); else Wôrtnota = -Wôrtnota;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Wôrtnota / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Wôrtnota %= 자리; 자리 /= 10;
        }
    }
}
