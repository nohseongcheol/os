// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package الإمارات_العربية_المتحدة.JAreOS.إدخال_قيمة;

public final class إدخال_حدث {
    public enum قيمة_النوع {
        مفتاح_متوقف_عن_التشغيل,
        تحرير_المفتاح,
        حركة_الفأرة,
        زر_الفأرة_المضغوط,
        زر_الفأرة_المحرر
    }

    private final قيمة_النوع نوع_الحدث;
    private final int القيمة_الأولى;
    private final int القيمة_الثانية;

    public إدخال_حدث(قيمة_النوع نوع_الحدث, int القيمة_الأولى, int القيمة_الثانية) {
        this.نوع_الحدث = نوع_الحدث;
        this.القيمة_الأولى = القيمة_الأولى;
        this.القيمة_الثانية = القيمة_الثانية;
    }

    public قيمة_النوع نوع_الحدث() {
        return نوع_الحدث;
    }

    public int القيمة_الأولى() {
        return القيمة_الأولى;
    }

    public int القيمة_الثانية() {
        return القيمة_الثانية;
    }
}

