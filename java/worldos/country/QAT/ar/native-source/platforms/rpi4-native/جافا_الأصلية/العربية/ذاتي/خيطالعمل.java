// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.ذاتي;
/** ذاتي JVM 스케줄러가 관리하는 ينفذ_أمر بث_قيمة. 표준 Thread를 감싸지 않는다. */
public final class خيطالعمل {
    public خيطالعمل(مهمة_قابلة_للتشغيل مهمة_إجراء) {
        throw new حالة_استثناء("ذاتي JVM의 العربية تنفيذ_المهمة محادثة_قيمة إنشاء 기능이 필요합니다.");
    }
    public native void بدء_مهمة() throws محادثة_حالة_استثناء;
    public native void انتظار_الاكتمال() throws استثناء_انقطاع_الانتظار;
    public native boolean لا_يزال_حيا();
    public static native void العائد_مهمة();
}
