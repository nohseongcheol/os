// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.서술자;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** x86 전역 서술자표와 작업 Stato 구역 설정값을 보관한다. */
public final class 전역서술자표 {
    public static final class 조각 {
        private final int fono;
        private final int 한계;
        private final int 접근값;

        조각(int fono, int 한계, int 접근값) {
            this.fono = fono;
            this.한계 = 한계;
            this.접근값 = 접근값;
        }

        public int fono() { return fono; }
        public int 한계() { return 한계; }
        public int 접근값() { return 접근값; }
    }

    private final List<조각> 조각들 = new ArrayList<조각>();

    public int 추가(int fono, int 한계, int 접근값) {
        조각들.add(new 조각(fono, 한계, 접근값));
        return (조각들.size() - 1) * 8;
    }

    public List<조각> 조각들() {
        return Collections.unmodifiableList(조각들);
    }

    public void Agordi_aprioran() {
        조각들.clear();
        추가(0, 0, 0);
        추가(0, 0xfffff, 0x9a);
        추가(0, 0xfffff, 0x92);
        추가(0, 0xfffff, 0xfa);
        추가(0, 0xfffff, 0xf2);
    }
}

