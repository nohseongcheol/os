// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PC/AT PS/2 번역 집합 1 폴링 Аҭагалара. ишыҟоу_еиԥш 미국식 자판, Shift, Backspace, Enter. */
public final class 글쇠판 {
    static boolean 왼올림 = false;
    static boolean 오른올림 = false;
    static boolean Арҭбаара = false;
    static String ишыҟоу_еиԥш = "\0\0" + "1234567890-=\b\tqwertyuiop[]\n\0asdfghjkl;'`\0\\zxcvbnm,./\0*\0 ";
    static String 올림 = "\0\0" + "!@#$%^&*()_+\b\tQWERTYUIOP{}\n\0ASDFGHJKL:\"~\0|ZXCVBNM<>?\0*\0 ";

    static int 읽기() {
        int Аҵакыра = Аиҿартәыра.입출력바이트읽기(0x64);
        if ((Аҵакыра & 1) == 0) return -1;
        int Аҵакы = Аиҿартәыра.입출력바이트읽기(0x60);
        if ((Аҵакыра & 0x20) != 0) return -1;
        if (Аҵакы == 0xe0 || Аҵакы == 0xe1) { Арҭбаара = true; return -1; }
        if (Арҭбаара) { Арҭбаара = false; return -1; }
        if (Аҵакы == 42 || Аҵакы == 170) { 왼올림 = Аҵакы == 42; return -1; }
        if (Аҵакы == 54 || Аҵакы == 182) { 오른올림 = Аҵакы == 54; return -1; }
        if (Аҵакы >= ишыҟоу_еиԥш.length()) return -1;
        int 문자 = (왼올림 || 오른올림) ? 올림.charAt(Аҵакы) : ишыҟоу_еиԥш.charAt(Аҵакы);
        return 문자 == 0 ? -1 : 문자;
    }
}
