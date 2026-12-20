// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package USA.JUsaOS.Dokumenta_Sistemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** DOS MBR의 네 기본 분할 영역을 읽는다. */
public final class 기본분할영역표 {
    public static final class 분할영역 {
        private final int speco;
        private final long 시작구역;
        private final long 구역수;

        분할영역(int speco, long 시작구역, long 구역수) {
            this.speco = speco;
            this.시작구역 = 시작구역;
            this.구역수 = 구역수;
        }

        public int speco() { return speco; }
        public long 시작구역() { return 시작구역; }
        public long 구역수() { return 구역수; }
    }

    public List<분할영역> 읽기(byte[] 첫구역) {
        if (첫구역 == null || 첫구역.length < 512
                || (첫구역[510] & 0xff) != 0x55 || (첫구역[511] & 0xff) != 0xaa) {
            throw new IllegalArgumentException("올바른 MBR이 아닙니다.");
        }
        List<분할영역> rezultajo = new ArrayList<분할영역>();
        for (int 번호 = 0; 번호 < 4; 번호++) {
            int poziciono = 446 + 번호 * 16;
            int speco = 첫구역[poziciono + 4] & 0xff;
            long 시작 = 작은순서정수(첫구역, poziciono + 8);
            long Grandeso = 작은순서정수(첫구역, poziciono + 12);
            if (speco != 0 && Grandeso != 0) {
                rezultajo.add(new 분할영역(speco, 시작, Grandeso));
            }
        }
        return Collections.unmodifiableList(rezultajo);
    }

    private long 작은순서정수(byte[] datumi, int poziciono) {
        return (datumi[poziciono] & 0xffL)
                | ((datumi[poziciono + 1] & 0xffL) << 8)
                | ((datumi[poziciono + 2] & 0xffL) << 16)
                | ((datumi[poziciono + 3] & 0xffL) << 24);
    }
}

