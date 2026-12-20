// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PC/AT PS/2 TRANSLATE_sursă 집합 1 폴링 intrare. valoare_implicită 미국식 자판, Shift, Backspace, Enter. */
public final class tastatură {
    static boolean 왼올림 = false;
    static boolean 오른올림 = false;
    static boolean extensie_VALUE = false;
    static String valoare_implicită = "\0\0" + "1234567890-=\b\tqwertyuiop[]\n\0asdfghjkl;'`\0\\zxcvbnm,./\0*\0 ";
    static String 올림 = "\0\0" + "!@#$%^&*()_+\b\tQWERTYUIOP{}\n\0ASDFGHJKL:\"~\0|ZXCVBNM<>?\0*\0 ";

    static int Citire() {
        int Stare_VALUE = mobil_VALUE.입출력바이트읽기(0x64);
        if ((Stare_VALUE & 1) == 0) return -1;
        int VALUE = mobil_VALUE.입출력바이트읽기(0x60);
        if ((Stare_VALUE & 0x20) != 0) return -1;
        if (VALUE == 0xe0 || VALUE == 0xe1) { extensie_VALUE = true; return -1; }
        if (extensie_VALUE) { extensie_VALUE = false; return -1; }
        if (VALUE == 42 || VALUE == 170) { 왼올림 = VALUE == 42; return -1; }
        if (VALUE == 54 || VALUE == 182) { 오른올림 = VALUE == 54; return -1; }
        if (VALUE >= valoare_implicită.length()) return -1;
        int 문자 = (왼올림 || 오른올림) ? 올림.charAt(VALUE) : valoare_implicită.charAt(VALUE);
        return 문자 == 0 ? -1 : 문자;
    }
}
