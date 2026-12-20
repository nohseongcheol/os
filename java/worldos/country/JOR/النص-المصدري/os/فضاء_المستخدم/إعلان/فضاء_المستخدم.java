// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** jkoros فضاء_المستخدم ELF 전용 API. Linux/JVM용 JNI 또는 java.net API가 아니다. */
public final class فضاء_المستخدم {
    public static native int فتح_واصف_الملف(int[] ملف_إدخال_اسم, int فتح_إعدادات);
    public static native int قراءة_بايت_واحد_من_الملف(int واصف_الملف);
    public static native int كتابة_بايت_واحد_في_الملف(int واصف_الملف, int بايت_قيمة);
    public static native int إغلاق_واصف_الملف(int واصف_الملف);
    public static native int تثبيت_تخزين_الملفات(int واصف_الملف);
    public static native int يقرأ_ملف(int[] اسم, int[] بيانات);
    public static native int كتابة_حرف_قيمة(int المحارف);
    public static native int كتابة_ملف(int[] اسم, int[] بيانات, int الطُّول);
    public static native int كتابة(String محتوى_قيمة);
    public static native int عدد_الوسائط();
    public static native String وسائط(int فهرس);
    public static native int إذن_التنفيذ();
    public static native int فتح_شبكة(int محلي_منفذ);
    public static native int يرسل_بيانات(int مؤشر_قيمة, int عنوان, int وجهة_منفذ, int[] بيانات, int الطُّول);
    public static native int يستلم_بيانات(int مؤشر_قيمة, int[] بيانات, int الحد_بالملي_ثانية);
    public static native int يغلق_شبكة(int مؤشر_قيمة);
    public static native int العنوان_الذاتي();
    public static native int عنوان_الإرسال(int مؤشر_قيمة);
    public static native int منفذ_الإرسال(int مؤشر_قيمة);
}
