// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PC/AT PS/2 번역 집합 1 폴링 Xinghenisiwa. Difoliti 미국식 자판, Shift, Backspace, Enter. */
public final class 글쇠판 {
    static boolean 왼올림 = false;
    static boolean 오른올림 = false;
    static boolean Ngetelelo = false;
    static String Difoliti = "\0\0" + "1234567890-=\b\tqwertyuiop[]\n\0asdfghjkl;'`\0\\zxcvbnm,./\0*\0 ";
    static String 올림 = "\0\0" + "!@#$%^&*()_+\b\tQWERTYUIOP{}\n\0ASDFGHJKL:\"~\0|ZXCVBNM<>?\0*\0 ";

    static int 읽기() {
        int 상태 = 장치.입출력바이트읽기(0x64);
        if ((상태 & 1) == 0) return -1;
        int Ntikelo = 장치.입출력바이트읽기(0x60);
        if ((상태 & 0x20) != 0) return -1;
        if (Ntikelo == 0xe0 || Ntikelo == 0xe1) { Ngetelelo = true; return -1; }
        if (Ngetelelo) { Ngetelelo = false; return -1; }
        if (Ntikelo == 42 || Ntikelo == 170) { 왼올림 = Ntikelo == 42; return -1; }
        if (Ntikelo == 54 || Ntikelo == 182) { 오른올림 = Ntikelo == 54; return -1; }
        if (Ntikelo >= Difoliti.length()) return -1;
        int 문자 = (왼올림 || 오른올림) ? 올림.charAt(Ntikelo) : Difoliti.charAt(Ntikelo);
        return 문자 == 0 ? -1 : 문자;
    }
}
