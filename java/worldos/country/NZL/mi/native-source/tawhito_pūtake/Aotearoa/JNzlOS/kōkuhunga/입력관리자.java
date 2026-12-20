// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Aotearoa.JNzlOS.kōkuhunga;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 CODE_uara 사이에서 kōkuhunga 사건을 안전하게 넘긴다. */
public final class 입력관리자 {
    private final Queue<입력사건> Takahanga_Rārangi = new ArrayDeque<입력사건>();
    private final int 최대사건수;
    private int 버린사건수;

    public 입력관리자(int 최대사건수) {
        if (최대사건수 <= 0) {
            throw new IllegalArgumentException("hui 수가 올바르지 않습니다.");
        }
        this.최대사건수 = 최대사건수;
    }

    public synchronized void 키누름(int kī_raraunga) {
        넣기(new 입력사건(입력사건.종류.키누름, kī_raraunga & 0xff, 0));
    }

    public synchronized void 키놓음(int kī_raraunga) {
        넣기(new 입력사건(입력사건.종류.키놓음, kī_raraunga & 0xff, 0));
    }

    public synchronized void 쥐이동(int 가로, int Poutū_tūranga) {
        넣기(new 입력사건(입력사건.종류.쥐이동, 가로, Poutū_tūranga));
    }

    public synchronized 입력사건 Panuku_hui() {
        return Takahanga_Rārangi.poll();
    }

    public synchronized int 버린사건수() {
        return 버린사건수;
    }

    private void 넣기(입력사건 hui) {
        if (Takahanga_Rārangi.size() == 최대사건수) {
            Takahanga_Rārangi.poll();
            버린사건수++;
        }
        Takahanga_Rārangi.offer(hui);
    }
}

