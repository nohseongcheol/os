// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PC/AT PS/2 번역 집합 1 폴링 입력. Predefinide 미국식 자판, Shift, Backspace, Enter. */
public final class tastiere {
    static boolean 왼올림 = false;
    static boolean 오른올림 = false;
    static boolean Estension = false;
    static String Predefinide = "\0\0" + "1234567890-=\b\tqwertyuiop[]\n\0asdfghjkl;'`\0\\zxcvbnm,./\0*\0 ";
    static String 올림 = "\0\0" + "!@#$%^&*()_+\b\tQWERTYUIOP{}\n\0ASDFGHJKL:\"~\0|ZXCVBNM<>?\0*\0 ";

    static int Lei() {
        int Stât = Dispositîf.입출력바이트읽기(0x64);
        if ((Stât & 1) == 0) return -1;
        int Valôr = Dispositîf.입출력바이트읽기(0x60);
        if ((Stât & 0x20) != 0) return -1;
        if (Valôr == 0xe0 || Valôr == 0xe1) { Estension = true; return -1; }
        if (Estension) { Estension = false; return -1; }
        if (Valôr == 42 || Valôr == 170) { 왼올림 = Valôr == 42; return -1; }
        if (Valôr == 54 || Valôr == 182) { 오른올림 = Valôr == 54; return -1; }
        if (Valôr >= Predefinide.length()) return -1;
        int 문자 = (왼올림 || 오른올림) ? 올림.charAt(Valôr) : Predefinide.charAt(Valôr);
        return 문자 == 0 ? -1 : 문자;
    }
}
