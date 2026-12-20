// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 جافا أدوات 전용 SVC اتصال. 기존 x86 أدوات 원문을 함께 빌드한다. */
public final class فضاء_المستخدم {
    public static native int فتح_واصف_الملف(int[] اسم, int إعدادات);
    public static native int قراءة_بايت_واحد_من_الملف(int مدخل_الواصف);
    public static native int كتابة_بايت_واحد_في_الملف(int مدخل_الواصف, int قيمة);
    public static native int إغلاق_واصف_الملف(int مدخل_الواصف);
    public static native int يقرأ_ملف(int[] اسم, int[] بيانات);
    public static native int كتابة_ملف(int[] اسم, int[] بيانات, int الطُّول);
    public static native int كتابة(String نص);
    public static native int كتابة_حرف_قيمة(int قيمة);
    public static native int عدد_الوسائط();
    public static native String وسائط(int فهرس);
    public static native int أداة_رقم();
    public static native int اتصال_الشاشة(int إجراء, int فهرس, int المعامل_الأول, int المعامل_الثاني, int المعامل_الثالث, int المعامل_الرابع);
    public static native int نص_الشاشة(int فهرس, int[] نص, int الطُّول);
    public static native int عرض_الشاشة();
    public static native int ارتفاع_الشاشة();
    public static native int بث_تحكم(int إجراء, int مدخل_الواصف, int قيمة);
    public static native int يتصل_بث(int مدخل_الواصف, int عنوان, int منفذ_قيمة);
    public static native int فتح_شبكة(int منفذ_قيمة);
    public static native int يرسل_شبكة(int مدخل_الواصف, int عنوان, int منفذ_قيمة, int[] بيانات, int الطُّول);
    public static native int يستلم_شبكة(int مدخل_الواصف, int[] بيانات, int الطُّول);
    public static native int شبكة_منفذ(int مدخل_الواصف);
    public static native int ملي_ثانية();
    public static native int انتظار_الصورة();
    public static native int مستطيل(int الموضع_الأفقي, int عمودي_منصب, int امتداد_العرض, int ارتفاع_قيمة, int لون);
}
