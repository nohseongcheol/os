// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 جهاز حَدّ. 포인터를 Java int로 잘라 넘기지 않는다. */
public final class لوحة {
    public static native int قراءةبكسلالعرض(int الموضع_الأفقي, int عمودي_منصب);
    public static native void كتابةبكسلالعرض(int الموضع_الأفقي, int عمودي_منصب, int لون);
    public static native int تحكم_عن_بعد(int قيمة_النوع, int إجراء);
    public static native void إنهاء_مكالمة_بعيد_أمر(int حالة_قيمة);
    public static native void بعيد_انتظر(int حالة_قيمة);
    public static native void الكتابة_على_المنفذ_التسلسلي(int قيمة);
    public static native int القراءة_من_المنفذ_التسلسلي();
    public static native int ملي_ثانية();
    public static native int معالج_إذن_مستوى();
    public static native int إعداد_الشاشة();
    public static native int عرض_الشاشة();
    public static native int ارتفاع_الشاشة();
    public static native void وضع_بكسل_على_الشاشة(int الموضع_الأفقي, int عمودي_منصب, int لون);
    public static native void العائد_معالج();
    public static native int فتح_مهمة(int فهرس);
    public static native int مهمة_حالة(int فهرس);
    public static native void إيقاف(int حالة_قيمة);
    public static native int اختبار_Cpp();
    public static native int يشغّل_مستخدم_تطبيق(int فهرس);
    public static native int شيك_مستخدم_تطبيق();
    public static native int إعداد_الوسائط(int عدد_العناصر);
    public static native int ينفذ_مستخدم_ملف();
    public static native int تشغيل_ملف_لينكس();
    public static native int وسيطة_بايت(int فهرس, int موضع, int قيمة);
    public static native int طرفية(int إجراء);
    public static native int تحكم_مستخدم_تطبيق(int إجراء);
    public static native void تبديل_الدخل_والخرج(int إجراء);
    public static native int نقل_الملفات_خدمة(int إجراء);
    public static native int شبكة_توفر(int إدخال_قيمة_962f286b, int فهرس);
    public static native int شبكة_إعدادات(int إجراء, int عنوان, int قناع_قيمة, int بوابة_قيمة);
    public static native int يرسل_رد(int عنوان, int أمر_قيمة);
    public static native int يقرأ_رد(int إدخال_قيمة_962f286b);
    public static native int يستعلم_نظام(int إدخال_قيمة_962f286b, int فهرس);
    public static native void قطع_التغذية();
}
