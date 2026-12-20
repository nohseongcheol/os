// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package الإمارات_العربية_المتحدة.JAreOS.نظام_الملفات;

public final class ملف_معلومات {
    private final int حجم;
    private final int نوع_الشكل;

    public ملف_معلومات(int حجم, int نوع_الشكل) {
        this.حجم = حجم;
        this.نوع_الشكل = نوع_الشكل;
    }

    public int حجم() {
        return حجم;
    }

    public int نوع_الشكل() {
        return نوع_الشكل;
    }
}

