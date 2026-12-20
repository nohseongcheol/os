// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package المملكة_العربية_السعودية.JSauOS.مدخل_الواصف;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** x86 전역 서술자표와 تنفيذ_المهمة حالة_قيمة قسم_قيمة_366e0bfa 설정값을 보관한다. */
public final class جدول_واصف_عمومي {
    public static final class قيمة_الجزء {
        private final int خلفية_قيمة;
        private final int حد_المنطقة;
        private final int يصل_قيمة;

        قيمة_الجزء(int خلفية_قيمة, int حد_المنطقة, int يصل_قيمة) {
            this.خلفية_قيمة = خلفية_قيمة;
            this.حد_المنطقة = حد_المنطقة;
            this.يصل_قيمة = يصل_قيمة;
        }

        public int خلفية_قيمة() { return خلفية_قيمة; }
        public int حد_المنطقة() { return حد_المنطقة; }
        public int يصل_قيمة() { return يصل_قيمة; }
    }

    private final List<قيمة_الجزء> قائمة_الأجزاء = new ArrayList<قيمة_الجزء>();

    public int إلحاق_إدخال(int خلفية_قيمة, int حد_المنطقة, int يصل_قيمة) {
        قائمة_الأجزاء.add(new قيمة_الجزء(خلفية_قيمة, حد_المنطقة, يصل_قيمة));
        return (قائمة_الأجزاء.size() - 1) * 8;
    }

    public List<قيمة_الجزء> قائمة_الأجزاء() {
        return Collections.unmodifiableList(قائمة_الأجزاء);
    }

    public void مجموعة_قيمة_افتراضية() {
        قائمة_الأجزاء.clear();
        إلحاق_إدخال(0, 0, 0);
        إلحاق_إدخال(0, 0xfffff, 0x9a);
        إلحاق_إدخال(0, 0xfffff, 0x92);
        إلحاق_إدخال(0, 0xfffff, 0xfa);
        إلحاق_إدخال(0, 0xfffff, 0xf2);
    }
}

