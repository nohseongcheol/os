// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PC/AT PS/2 번역 집합 1 폴링 Anekcam. lexṣas 미국식 자판, Shift, Backspace, Enter. */
public final class anasiw {
    static boolean 왼올림 = false;
    static boolean 오른올림 = false;
    static boolean Asiɣzef = false;
    static String lexṣas = "\0\0" + "1234567890-=\b\tqwertyuiop[]\n\0asdfghjkl;'`\0\\zxcvbnm,./\0*\0 ";
    static String 올림 = "\0\0" + "!@#$%^&*()_+\b\tQWERTYUIOP{}\n\0ASDFGHJKL:\"~\0|ZXCVBNM<>?\0*\0 ";

    static int 읽기() {
        int Addad = Ibenk.입출력바이트읽기(0x64);
        if ((Addad & 1) == 0) return -1;
        int Azal = Ibenk.입출력바이트읽기(0x60);
        if ((Addad & 0x20) != 0) return -1;
        if (Azal == 0xe0 || Azal == 0xe1) { Asiɣzef = true; return -1; }
        if (Asiɣzef) { Asiɣzef = false; return -1; }
        if (Azal == 42 || Azal == 170) { 왼올림 = Azal == 42; return -1; }
        if (Azal == 54 || Azal == 182) { 오른올림 = Azal == 54; return -1; }
        if (Azal >= lexṣas.length()) return -1;
        int asekkil = (왼올림 || 오른올림) ? 올림.charAt(Azal) : lexṣas.charAt(Azal);
        return asekkil == 0 ? -1 : asekkil;
    }
}
