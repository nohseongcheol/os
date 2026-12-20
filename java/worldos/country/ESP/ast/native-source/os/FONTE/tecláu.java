// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PC/AT PS/2 번역 집합 1 폴링 Entrada. predetermináu 미국식 자판, Shift, Backspace, Enter. */
public final class tecláu {
    static boolean 왼올림 = false;
    static boolean 오른올림 = false;
    static boolean Estensión = false;
    static String predetermináu = "\0\0" + "1234567890-=\b\tqwertyuiop[]\n\0asdfghjkl;'`\0\\zxcvbnm,./\0*\0 ";
    static String 올림 = "\0\0" + "!@#$%^&*()_+\b\tQWERTYUIOP{}\n\0ASDFGHJKL:\"~\0|ZXCVBNM<>?\0*\0 ";

    static int Llectura() {
        int 상태 = Preséu.입출력바이트읽기(0x64);
        if ((상태 & 1) == 0) return -1;
        int Valor = Preséu.입출력바이트읽기(0x60);
        if ((상태 & 0x20) != 0) return -1;
        if (Valor == 0xe0 || Valor == 0xe1) { Estensión = true; return -1; }
        if (Estensión) { Estensión = false; return -1; }
        if (Valor == 42 || Valor == 170) { 왼올림 = Valor == 42; return -1; }
        if (Valor == 54 || Valor == 182) { 오른올림 = Valor == 54; return -1; }
        if (Valor >= predetermináu.length()) return -1;
        int 문자 = (왼올림 || 오른올림) ? 올림.charAt(Valor) : predetermináu.charAt(Valor);
        return 문자 == 0 ? -1 : 문자;
    }
}
