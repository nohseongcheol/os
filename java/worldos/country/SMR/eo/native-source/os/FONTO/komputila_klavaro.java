// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PC/AT PS/2 번역 집합 1 폴링 Enigo. defaŭlto 미국식 자판, Shift, Backspace, Enter. */
public final class komputila_klavaro {
    static boolean 왼올림 = false;
    static boolean 오른올림 = false;
    static boolean Sufikso = false;
    static String defaŭlto = "\0\0" + "1234567890-=\b\tqwertyuiop[]\n\0asdfghjkl;'`\0\\zxcvbnm,./\0*\0 ";
    static String 올림 = "\0\0" + "!@#$%^&*()_+\b\tQWERTYUIOP{}\n\0ASDFGHJKL:\"~\0|ZXCVBNM<>?\0*\0 ";

    static int Lego() {
        int Stato = aparato.입출력바이트읽기(0x64);
        if ((Stato & 1) == 0) return -1;
        int Valoro = aparato.입출력바이트읽기(0x60);
        if ((Stato & 0x20) != 0) return -1;
        if (Valoro == 0xe0 || Valoro == 0xe1) { Sufikso = true; return -1; }
        if (Sufikso) { Sufikso = false; return -1; }
        if (Valoro == 42 || Valoro == 170) { 왼올림 = Valoro == 42; return -1; }
        if (Valoro == 54 || Valoro == 182) { 오른올림 = Valoro == 54; return -1; }
        if (Valoro >= defaŭlto.length()) return -1;
        int 문자 = (왼올림 || 오른올림) ? 올림.charAt(Valoro) : defaŭlto.charAt(Valoro);
        return 문자 == 0 ? -1 : 문자;
    }
}
