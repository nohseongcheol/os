// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.ذاتي;

/** فحوص(檢査): ينفذ_أمر 예제와 시험에서 기대한 조건을 확인한다. */
public final class فحوص {
    private فحوص() {}
    public static void اشتراط_الشرط(boolean شرط, String سَبَب) {
        if (!شرط) throw new غير_صالح_وسيطة_استثناء(سَبَب);
    }
}
