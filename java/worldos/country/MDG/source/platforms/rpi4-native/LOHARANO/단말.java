// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Sanda) {
        if (Sanda < 0x80) 보드.직렬쓰기(Sanda);
        else if (Sanda < 0x800) {
            보드.직렬쓰기(0xc0 | (Sanda >> 6)); 보드.직렬쓰기(0x80 | (Sanda & 63));
        } else if (Sanda < 0x10000) {
            보드.직렬쓰기(0xe0 | (Sanda >> 12)); 보드.직렬쓰기(0x80 | ((Sanda >> 6) & 63)); 보드.직렬쓰기(0x80 | (Sanda & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Sanda >> 18)); 보드.직렬쓰기(0x80 | ((Sanda >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Sanda >> 6) & 63)); 보드.직렬쓰기(0x80 | (Sanda & 63));
        }
    }
    static void Manoratra(String Soratra) {
        for (int 번호 = 0; 번호 < Soratra.length(); 번호++) {
            int Sanda = Soratra.charAt(번호);
            if (Sanda >= 0xd800 && Sanda <= 0xdbff && 번호 + 1 < Soratra.length()) {
                int 아래 = Soratra.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Sanda = 0x10000 + ((Sanda - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Sanda >= 0xd800 && Sanda <= 0xdfff) Sanda = 0xfffd;
            문자(Sanda);
        }
    }
    static void nomerao(int Sanda) {
        if (Sanda < 0) 문자('-'); else Sanda = -Sanda;
        int 자리 = 1000000000;
        boolean Alefaso = false;
        while (자리 > 0) {
            int 숫자 = -(Sanda / 자리);
            if (숫자 != 0 || Alefaso || 자리 == 1) { 문자('0' + 숫자); Alefaso = true; }
            Sanda %= 자리; 자리 /= 10;
        }
    }
}
