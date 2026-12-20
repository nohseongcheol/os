// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package المملكة_العربية_السعودية.JSauOS.نداء_النظام;

public final class نظام_التفاصيل {
    private final String نظام_اسم;
    private final String عقدة_اسم;
    private final String قيمة_الإصدار;
    private final String إصدار_قيمة;
    private final String جهاز;

    public نظام_التفاصيل(String نظام_اسم, String عقدة_اسم, String قيمة_الإصدار, String إصدار_قيمة, String جهاز) {
        this.نظام_اسم = نظام_اسم;
        this.عقدة_اسم = عقدة_اسم;
        this.قيمة_الإصدار = قيمة_الإصدار;
        this.إصدار_قيمة = إصدار_قيمة;
        this.جهاز = جهاز;
    }

    public String نظام_اسم() { return نظام_اسم; }
    public String عقدة_اسم() { return عقدة_اسم; }
    public String قيمة_الإصدار() { return قيمة_الإصدار; }
    public String إصدار_قيمة() { return إصدار_قيمة; }
    public String جهاز() { return جهاز; }
}
