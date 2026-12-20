// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.Dosiersistemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** DOS MBR의 네 defaŭlto 분할 영역을 읽는다. */
public final class 기본분할영역표 {
    public static final class 분할영역 {
        private final int 종류;
        private final long 시작구역;
        private final long 구역수;

        분할영역(int 종류, long 시작구역, long 구역수) {
            this.종류 = 종류;
            this.시작구역 = 시작구역;
            this.구역수 = 구역수;
        }

        public int 종류() { return 종류; }
        public long 시작구역() { return 시작구역; }
        public long 구역수() { return 구역수; }
    }

    public List<분할영역> Lego(byte[] 첫구역) {
        if (첫구역 == null || 첫구역.length < 512
                || (첫구역[510] & 0xff) != 0x55 || (첫구역[511] & 0xff) != 0xaa) {
            throw new IllegalArgumentException("올바른 MBR이 아닙니다.");
        }
        List<분할영역> rezulto = new ArrayList<분할영역>();
        for (int indekso = 0; indekso < 4; indekso++) {
            int pozicio = 446 + indekso * 16;
            int 종류 = 첫구역[pozicio + 4] & 0xff;
            long Ruli = 작은순서정수(첫구역, pozicio + 8);
            long Amplekso = 작은순서정수(첫구역, pozicio + 12);
            if (종류 != 0 && Amplekso != 0) {
                rezulto.add(new 분할영역(종류, Ruli, Amplekso));
            }
        }
        return Collections.unmodifiableList(rezulto);
    }

    private long 작은순서정수(byte[] datumo, int pozicio) {
        return (datumo[pozicio] & 0xffL)
                | ((datumo[pozicio + 1] & 0xffL) << 8)
                | ((datumo[pozicio + 2] & 0xffL) << 16)
                | ((datumo[pozicio + 3] & 0xffL) << 24);
    }
}

