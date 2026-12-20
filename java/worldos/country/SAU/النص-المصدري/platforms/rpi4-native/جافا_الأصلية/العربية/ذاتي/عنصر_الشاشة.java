// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.ذاتي;
/** ذاتي JVM شَاشَة 객체의 قيمة_مشتركة 계약. 표준 Swing 객체를 보관하지 않는다. */
public abstract class عنصر_الشاشة {
    public native String يقرأ_نص();
    public native void كتابة_نص(String نص);
    public native void ضبط_الحدود(int الموضع_الأفقي, int عمودي_منصب, int امتداد_العرض, int ارتفاع_قيمة);
}
