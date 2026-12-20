// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PC/AT PS/2 번역 집합 1 폴링 Ynfier. standert 미국식 자판, Shift, Backspace, Enter. */
public final class kaaiboerd {
    static boolean 왼올림 = false;
    static boolean 오른올림 = false;
    static boolean Tafoeging = false;
    static String standert = "\0\0" + "1234567890-=\b\tqwertyuiop[]\n\0asdfghjkl;'`\0\\zxcvbnm,./\0*\0 ";
    static String 올림 = "\0\0" + "!@#$%^&*()_+\b\tQWERTYUIOP{}\n\0ASDFGHJKL:\"~\0|ZXCVBNM<>?\0*\0 ";

    static int Lêze() {
        int 상태 = Apparaat.입출력바이트읽기(0x64);
        if ((상태 & 1) == 0) return -1;
        int Wearde = Apparaat.입출력바이트읽기(0x60);
        if ((상태 & 0x20) != 0) return -1;
        if (Wearde == 0xe0 || Wearde == 0xe1) { Tafoeging = true; return -1; }
        if (Tafoeging) { Tafoeging = false; return -1; }
        if (Wearde == 42 || Wearde == 170) { 왼올림 = Wearde == 42; return -1; }
        if (Wearde == 54 || Wearde == 182) { 오른올림 = Wearde == 54; return -1; }
        if (Wearde >= standert.length()) return -1;
        int 문자 = (왼올림 || 오른올림) ? 올림.charAt(Wearde) : standert.charAt(Wearde);
        return 문자 == 0 ? -1 : 문자;
    }
}
