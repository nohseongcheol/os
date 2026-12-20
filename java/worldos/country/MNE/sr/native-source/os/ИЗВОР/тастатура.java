// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PC/AT PS/2 번역 집합 1 폴링 Унос. Подразумевано 미국식 자판, Shift, Backspace, Enter. */
public final class тастатура {
    static boolean 왼올림 = false;
    static boolean 오른올림 = false;
    static boolean Проширење = false;
    static String Подразумевано = "\0\0" + "1234567890-=\b\tqwertyuiop[]\n\0asdfghjkl;'`\0\\zxcvbnm,./\0*\0 ";
    static String 올림 = "\0\0" + "!@#$%^&*()_+\b\tQWERTYUIOP{}\n\0ASDFGHJKL:\"~\0|ZXCVBNM<>?\0*\0 ";

    static int Чита() {
        int 상태 = Уређај.입출력바이트읽기(0x64);
        if ((상태 & 1) == 0) return -1;
        int Вредност = Уређај.입출력바이트읽기(0x60);
        if ((상태 & 0x20) != 0) return -1;
        if (Вредност == 0xe0 || Вредност == 0xe1) { Проширење = true; return -1; }
        if (Проширење) { Проширење = false; return -1; }
        if (Вредност == 42 || Вредност == 170) { 왼올림 = Вредност == 42; return -1; }
        if (Вредност == 54 || Вредност == 182) { 오른올림 = Вредност == 54; return -1; }
        if (Вредност >= Подразумевано.length()) return -1;
        int 문자 = (왼올림 || 오른올림) ? 올림.charAt(Вредност) : Подразумевано.charAt(Вредност);
        return 문자 == 0 ? -1 : 문자;
    }
}
