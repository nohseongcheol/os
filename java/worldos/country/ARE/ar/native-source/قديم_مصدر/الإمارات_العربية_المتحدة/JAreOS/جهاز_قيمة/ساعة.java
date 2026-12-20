// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package الإمارات_العربية_المتحدة.JAreOS.جهاز_قيمة;

/** PIT 계층이 올리는 틱과 선점 시점을 관리한다. */
public final class ساعة {
    private final int عدد_النبضات_في_الثانية;
    private long عدد_التغييرات;

    public ساعة(int عدد_النبضات_في_الثانية) {
        if (عدد_النبضات_في_الثانية <= 0) {
            throw new IllegalArgumentException("초당 قيمة_النبضة 수가 올바르지 않습니다.");
        }
        this.عدد_النبضات_في_الثانية = عدد_النبضات_في_الثانية;
    }

    public long قيمة_النبضة() {
        return ++عدد_التغييرات;
    }

    public long عدد_التغييرات() {
        return عدد_التغييرات;
    }

    public long الزمن_المنقضي_بالملي_ثانية() {
        return عدد_التغييرات * 1000L / عدد_النبضات_في_الثانية;
    }
}

