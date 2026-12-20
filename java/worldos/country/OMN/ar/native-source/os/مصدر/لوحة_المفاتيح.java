// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PC/AT PS/2 تحويل_مصدر 집합 1 폴링 إدخال_قيمة. قيمة_افتراضية 미국식 자판, Shift, Backspace, Enter. */
public final class لوحة_المفاتيح {
    static boolean إزاحة_إلى_اليسار = false;
    static boolean إزاحة_إلى_اليمين = false;
    static boolean ملحق_قيمة = false;
    static String قيمة_افتراضية = "\0\0" + "1234567890-=\b\tqwertyuiop[]\n\0asdfghjkl;'`\0\\zxcvbnm,./\0*\0 ";
    static String مقدار_الإزاحة = "\0\0" + "!@#$%^&*()_+\b\tQWERTYUIOP{}\n\0ASDFGHJKL:\"~\0|ZXCVBNM<>?\0*\0 ";

    static int قراءة() {
        int حالة_قيمة = جهاز_قيمة.قراءة_بايت_إدخال_وإخراج(0x64);
        if ((حالة_قيمة & 1) == 0) return -1;
        int قيمة = جهاز_قيمة.قراءة_بايت_إدخال_وإخراج(0x60);
        if ((حالة_قيمة & 0x20) != 0) return -1;
        if (قيمة == 0xe0 || قيمة == 0xe1) { ملحق_قيمة = true; return -1; }
        if (ملحق_قيمة) { ملحق_قيمة = false; return -1; }
        if (قيمة == 42 || قيمة == 170) { إزاحة_إلى_اليسار = قيمة == 42; return -1; }
        if (قيمة == 54 || قيمة == 182) { إزاحة_إلى_اليمين = قيمة == 54; return -1; }
        if (قيمة >= قيمة_افتراضية.length()) return -1;
        int المحارف = (إزاحة_إلى_اليسار || إزاحة_إلى_اليمين) ? مقدار_الإزاحة.charAt(قيمة) : قيمة_افتراضية.charAt(قيمة);
        return المحارف == 0 ? -1 : المحارف;
    }
}
