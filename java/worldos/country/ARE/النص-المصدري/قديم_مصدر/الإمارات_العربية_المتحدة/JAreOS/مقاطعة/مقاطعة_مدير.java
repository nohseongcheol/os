// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package الإمارات_العربية_المتحدة.JAreOS.مقاطعة;

import java.util.Arrays;

/** IDT의 Java 관리 측 معالج 등록과 분배를 담당한다. */
public final class مقاطعة_مدير {
    private final معالج_المقاطعة[] قائمة_المعالجات = new معالج_المقاطعة[256];
    private boolean نشط;

    public void سجل_إدخال(int فهرس, معالج_المقاطعة معالج) {
        يتحقق_رقم(فهرس);
        قائمة_المعالجات[فهرس] = معالج;
    }

    public void إصدار_تخزين(int فهرس) {
        يتحقق_رقم(فهرس);
        قائمة_المعالجات[فهرس] = null;
    }

    public int يوزع_قيمة(int فهرس, int عنوان_المكدس_المحفوظ) {
        يتحقق_رقم(فهرس);
        if (!نشط) {
            return عنوان_المكدس_المحفوظ;
        }
        معالج_المقاطعة معالج = قائمة_المعالجات[فهرس];
        return معالج == null ? عنوان_المكدس_المحفوظ : معالج.عملية_قيمة_إدخال(عنوان_المكدس_المحفوظ);
    }

    public void يشغل() {
        نشط = true;
    }

    public void إيقاف_نشاط() {
        نشط = false;
    }

    public boolean أنظمة_المعلومات_نشط() {
        return نشط;
    }

    public void تحرير_الكل() {
        Arrays.fill(قائمة_المعالجات, null);
    }

    private void يتحقق_رقم(int فهرس) {
        if (فهرس < 0 || فهرس >= قائمة_المعالجات.length) {
            throw new IllegalArgumentException("مقاطعة 번호가 올바르지 않습니다.");
        }
    }
}

