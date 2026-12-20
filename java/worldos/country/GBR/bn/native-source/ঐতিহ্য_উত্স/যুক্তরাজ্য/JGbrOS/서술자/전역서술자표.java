// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package যুক্তরাজ্য.JGbrOS.서술자;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** x86 전역 서술자표와 작업 অবস্হা_মান শাখা_মান_366e0bfa 설정값을 보관한다. */
public final class 전역서술자표 {
    public static final class খণ্ড {
        private final int পটভূমি_মান;
        private final int 한계;
        private final int অ্যাক্সেস_মান;

        খণ্ড(int পটভূমি_মান, int 한계, int অ্যাক্সেস_মান) {
            this.পটভূমি_মান = পটভূমি_মান;
            this.한계 = 한계;
            this.অ্যাক্সেস_মান = অ্যাক্সেস_মান;
        }

        public int পটভূমি_মান() { return পটভূমি_মান; }
        public int 한계() { return 한계; }
        public int অ্যাক্সেস_মান() { return অ্যাক্সেস_মান; }
    }

    private final List<খণ্ড> 조각들 = new ArrayList<খণ্ড>();

    public int 추가(int পটভূমি_মান, int 한계, int অ্যাক্সেস_মান) {
        조각들.add(new খণ্ড(পটভূমি_মান, 한계, অ্যাক্সেস_মান));
        return (조각들.size() - 1) * 8;
    }

    public List<খণ্ড> 조각들() {
        return Collections.unmodifiableList(조각들);
    }

    public void সেট_অমনোনীত_মান() {
        조각들.clear();
        추가(0, 0, 0);
        추가(0, 0xfffff, 0x9a);
        추가(0, 0xfffff, 0x92);
        추가(0, 0xfffff, 0xfa);
        추가(0, 0xfffff, 0xf2);
    }
}

