// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package الإمارات_العربية_المتحدة.JAreOS.جهاز_تخزين;

import java.util.Arrays;

/** ATA 28비트 أمر 계층과 같은 512바이트 논리 قسم_قيمة_366e0bfa 장치다. */
public final class واجهة_الأقراص_ATA {
    public static final int قسم_يغير_الحجم = 512;
    private final byte[] بيانات;
    private final boolean للقراءة_فقط_قيمة;

    public واجهة_الأقراص_ATA(int عدد_الأقسام, boolean للقراءة_فقط_قيمة) {
        if (عدد_الأقسام <= 0) {
            throw new IllegalArgumentException("قسم_قيمة_366e0bfa 수가 올바르지 않습니다.");
        }
        بيانات = new byte[Math.multiplyExact(عدد_الأقسام, قسم_يغير_الحجم)];
        this.للقراءة_فقط_قيمة = للقراءة_فقط_قيمة;
    }

    public int عدد_الأقسام() {
        return بيانات.length / قسم_يغير_الحجم;
    }

    public void قراءة(int قسم_فهرس, byte[] يستلم_وجهة) {
        شيك_نطاق(قسم_فهرس, يستلم_وجهة);
        System.arraycopy(بيانات, قسم_فهرس * قسم_يغير_الحجم, يستلم_وجهة, 0, قسم_يغير_الحجم);
    }

    public void كتابة(int قسم_فهرس, byte[] البيانات_المراد_كتابتها) {
        if (للقراءة_فقط_قيمة) {
            throw new IllegalStateException("قراءة 전용 장치입니다.");
        }
        شيك_نطاق(قسم_فهرس, البيانات_المراد_كتابتها);
        System.arraycopy(البيانات_المراد_كتابتها, 0, بيانات, قسم_فهرس * قسم_يغير_الحجم, قسم_يغير_الحجم);
    }

    public void مسح_إدخال() {
        if (للقراءة_فقط_قيمة) {
            throw new IllegalStateException("قراءة 전용 장치입니다.");
        }
        Arrays.fill(بيانات, (byte) 0);
    }

    private void شيك_نطاق(int قسم_فهرس, byte[] مساحة_مؤقتة) {
        if (قسم_فهرس < 0 || قسم_فهرس >= عدد_الأقسام() || مساحة_مؤقتة.length < قسم_يغير_الحجم) {
            throw new IllegalArgumentException("ATA قسم_قيمة_366e0bfa 범위가 올바르지 않습니다.");
        }
    }
}

