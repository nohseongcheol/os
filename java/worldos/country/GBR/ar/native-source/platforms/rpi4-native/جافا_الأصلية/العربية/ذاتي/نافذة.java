// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.ذاتي;
/** ذاتي JVM과 커널의 نافذة 관리 기능에 직접 연결되는 نافذة. */
public final class نافذة extends عنصر_الشاشة {
    public نافذة(String نافذة_عنوان, int امتداد_العرض, int ارتفاع_قيمة) {
        throw new حالة_استثناء("ذاتي JVM의 العربية نافذة إنشاء 기능이 필요합니다.");
    }
    public native void يضيف_عنصر(عنصر_الشاشة عنصر_قيمة);
    public native void عرض_نافذة();
    public native void إغلاق();
    public native boolean مرئي();
}
