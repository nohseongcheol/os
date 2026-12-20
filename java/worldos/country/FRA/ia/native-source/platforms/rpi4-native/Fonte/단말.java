// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Valor) {
        if (Valor < 0x80) 보드.직렬쓰기(Valor);
        else if (Valor < 0x800) {
            보드.직렬쓰기(0xc0 | (Valor >> 6)); 보드.직렬쓰기(0x80 | (Valor & 63));
        } else if (Valor < 0x10000) {
            보드.직렬쓰기(0xe0 | (Valor >> 12)); 보드.직렬쓰기(0x80 | ((Valor >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valor & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Valor >> 18)); 보드.직렬쓰기(0x80 | ((Valor >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Valor >> 6) & 63)); 보드.직렬쓰기(0x80 | (Valor & 63));
        }
    }
    static void Scribe(String texto) {
        for (int 번호 = 0; 번호 < texto.length(); 번호++) {
            int Valor = texto.charAt(번호);
            if (Valor >= 0xd800 && Valor <= 0xdbff && 번호 + 1 < texto.length()) {
                int 아래 = texto.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Valor = 0x10000 + ((Valor - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Valor >= 0xd800 && Valor <= 0xdfff) Valor = 0xfffd;
            문자(Valor);
        }
    }
    static void numero(int Valor) {
        if (Valor < 0) 문자('-'); else Valor = -Valor;
        int 자리 = 1000000000;
        boolean Exeque = false;
        while (자리 > 0) {
            int 숫자 = -(Valor / 자리);
            if (숫자 != 0 || Exeque || 자리 == 1) { 문자('0' + 숫자); Exeque = true; }
            Valor %= 자리; 자리 /= 10;
        }
    }
}
