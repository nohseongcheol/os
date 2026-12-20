// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package RUS.JRusOS.파일체계;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** DOS MBR의 네 기본 분할 영역을 읽는다. */
public final class 기본분할영역표 {
    public static final class 분할영역 {
        private final int tiippa;
        private final long 시작구역;
        private final long 구역수;

        분할영역(int tiippa, long 시작구역, long 구역수) {
            this.tiippa = tiippa;
            this.시작구역 = 시작구역;
            this.구역수 = 구역수;
        }

        public int tiippa() { return tiippa; }
        public long 시작구역() { return 시작구역; }
        public long 구역수() { return 구역수; }
    }

    public List<분할영역> 읽기(byte[] 첫구역) {
        if (첫구역 == null || 첫구역.length < 512
                || (첫구역[510] & 0xff) != 0x55 || (첫구역[511] & 0xff) != 0xaa) {
            throw new IllegalArgumentException("올바른 MBR이 아닙니다.");
        }
        List<분할영역> 결과 = new ArrayList<분할영역>();
        for (int 번호 = 0; 번호 < 4; 번호++) {
            int positsia = 446 + 번호 * 16;
            int tiippa = 첫구역[positsia + 4] & 0xff;
            long 시작 = 작은순서정수(첫구역, positsia + 8);
            long suurus = 작은순서정수(첫구역, positsia + 12);
            if (tiippa != 0 && suurus != 0) {
                결과.add(new 분할영역(tiippa, 시작, suurus));
            }
        }
        return Collections.unmodifiableList(결과);
    }

    private long 작은순서정수(byte[] 자료, int positsia) {
        return (자료[positsia] & 0xffL)
                | ((자료[positsia + 1] & 0xffL) << 8)
                | ((자료[positsia + 2] & 0xffL) << 16)
                | ((자료[positsia + 3] & 0xffL) << 24);
    }
}

