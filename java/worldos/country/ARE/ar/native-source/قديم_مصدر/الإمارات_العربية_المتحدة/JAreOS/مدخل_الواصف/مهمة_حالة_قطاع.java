// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package الإمارات_العربية_المتحدة.JAreOS.مدخل_الواصف;

/** x86 تنفيذ_المهمة تبديل_الوضع 때 특권 쌓임공간을 제공하는 TSS 관리 표현이다. */
public final class مهمة_حالة_قطاع {
    private int رمز_صفر_حظر;
    private int رمز_صفر_عنوان;
    private int موضع_جدول_أذونات_الدخل_والخرج = 104;

    public void ضبط_مكدس_الامتياز(int قيمة_الجزء, int عنوان) {
        رمز_صفر_حظر = قيمة_الجزء;
        رمز_صفر_عنوان = عنوان;
    }

    public int رمز_صفر_حظر() { return رمز_صفر_حظر; }
    public int رمز_صفر_عنوان() { return رمز_صفر_عنوان; }
    public int موضع_جدول_أذونات_الدخل_والخرج() { return موضع_جدول_أذونات_الدخل_والخرج; }
}

