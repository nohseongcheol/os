// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package سلطنت_متحدہ.JGbrOS.서술자;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** x86 전역 서술자표와 작업 حالت_قدر صیغہ_قدر 설정값을 보관한다. */
public final class 전역서술자표 {
    public static final class پارچہ {
        private final int پس_منظر_قدر;
        private final int 한계;
        private final int رسائی_قدر;

        پارچہ(int پس_منظر_قدر, int 한계, int رسائی_قدر) {
            this.پس_منظر_قدر = پس_منظر_قدر;
            this.한계 = 한계;
            this.رسائی_قدر = رسائی_قدر;
        }

        public int پس_منظر_قدر() { return پس_منظر_قدر; }
        public int 한계() { return 한계; }
        public int رسائی_قدر() { return رسائی_قدر; }
    }

    private final List<پارچہ> 조각들 = new ArrayList<پارچہ>();

    public int 추가(int پس_منظر_قدر, int 한계, int رسائی_قدر) {
        조각들.add(new پارچہ(پس_منظر_قدر, 한계, رسائی_قدر));
        return (조각들.size() - 1) * 8;
    }

    public List<پارچہ> 조각들() {
        return Collections.unmodifiableList(조각들);
    }

    public void سیٹ_طے_شدہ_قدر() {
        조각들.clear();
        추가(0, 0, 0);
        추가(0, 0xfffff, 0x9a);
        추가(0, 0xfffff, 0x92);
        추가(0, 0xfffff, 0xfa);
        추가(0, 0xfffff, 0xf2);
    }
}

