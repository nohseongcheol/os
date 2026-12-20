// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class عملية_الحساب {
    static int إجمالي_قيمة(int النهاية) {
        int نتيجة = 0;
        for (int فهرس = 1; فهرس <= النهاية; فهرس++) نتيجة += فهرس;
        return نتيجة;
    }

    public static int تشغيل() {
        int[] مجموعة_القيم = new int[3];
        مجموعة_القيم[0] = إجمالي_قيمة(10);
        مجموعة_القيم[1] = -7 / 3;
        مجموعة_القيم[2] = "한글".length();
        return مجموعة_القيم[0] == 55 && مجموعة_القيم[1] == -2 && مجموعة_القيم[2] == 2 ? 0 : 1;
    }
}
