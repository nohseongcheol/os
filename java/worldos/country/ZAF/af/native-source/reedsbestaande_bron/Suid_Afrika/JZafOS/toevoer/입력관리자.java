// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Suid_Afrika.JZafOS.toevoer;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 CODE_VALUE 사이에서 toevoer 사건을 안전하게 넘긴다. */
public final class 입력관리자 {
    private final Queue<입력사건> Geleenthede_Lys = new ArrayDeque<입력사건>();
    private final int 최대사건수;
    private int 버린사건수;

    public 입력관리자(int 최대사건수) {
        if (최대사건수 <= 0) {
            throw new IllegalArgumentException("gebeurtenis 수가 올바르지 않습니다.");
        }
        this.최대사건수 = 최대사건수;
    }

    public synchronized void 키누름(int Sleutel_data) {
        넣기(new 입력사건(입력사건.종류.키누름, Sleutel_data & 0xff, 0));
    }

    public synchronized void 키놓음(int Sleutel_data) {
        넣기(new 입력사건(입력사건.종류.키놓음, Sleutel_data & 0xff, 0));
    }

    public synchronized void 쥐이동(int 가로, int Vertikaal_plaas) {
        넣기(new 입력사건(입력사건.종류.쥐이동, 가로, Vertikaal_plaas));
    }

    public synchronized 입력사건 Volgende_gebeurtenis() {
        return Geleenthede_Lys.poll();
    }

    public synchronized int 버린사건수() {
        return 버린사건수;
    }

    private void 넣기(입력사건 gebeurtenis) {
        if (Geleenthede_Lys.size() == 최대사건수) {
            Geleenthede_Lys.poll();
            버린사건수++;
        }
        Geleenthede_Lys.offer(gebeurtenis);
    }
}

