// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package الإمارات_العربية_المتحدة.JAreOS.نظام_الملفات;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** DOS MBR의 네 قيمة_افتراضية 분할 영역을 읽는다. */
public final class القسم_الأساسي_جدول {
    public static final class قسم_قيمة {
        private final int قيمة_النوع;
        private final long بدء_قسم;
        private final long عدد_الأقسام;

        قسم_قيمة(int قيمة_النوع, long بدء_قسم, long عدد_الأقسام) {
            this.قيمة_النوع = قيمة_النوع;
            this.بدء_قسم = بدء_قسم;
            this.عدد_الأقسام = عدد_الأقسام;
        }

        public int قيمة_النوع() { return قيمة_النوع; }
        public long بدء_قسم() { return بدء_قسم; }
        public long عدد_الأقسام() { return عدد_الأقسام; }
    }

    public List<قسم_قيمة> قراءة(byte[] القسم_الأول) {
        if (القسم_الأول == null || القسم_الأول.length < 512
                || (القسم_الأول[510] & 0xff) != 0x55 || (القسم_الأول[511] & 0xff) != 0xaa) {
            throw new IllegalArgumentException("올바른 MBR이 아닙니다.");
        }
        List<قسم_قيمة> نتيجة = new ArrayList<قسم_قيمة>();
        for (int فهرس = 0; فهرس < 4; فهرس++) {
            int موضع = 446 + فهرس * 16;
            int قيمة_النوع = القسم_الأول[موضع + 4] & 0xff;
            long تشغيل = عدد_صحيح_قليل_النهاية(القسم_الأول, موضع + 8);
            long حجم = عدد_صحيح_قليل_النهاية(القسم_الأول, موضع + 12);
            if (قيمة_النوع != 0 && حجم != 0) {
                نتيجة.add(new قسم_قيمة(قيمة_النوع, تشغيل, حجم));
            }
        }
        return Collections.unmodifiableList(نتيجة);
    }

    private long عدد_صحيح_قليل_النهاية(byte[] بيانات, int موضع) {
        return (بيانات[موضع] & 0xffL)
                | ((بيانات[موضع + 1] & 0xffL) << 8)
                | ((بيانات[موضع + 2] & 0xffL) << 16)
                | ((بيانات[موضع + 3] & 0xffL) << 24);
    }
}

