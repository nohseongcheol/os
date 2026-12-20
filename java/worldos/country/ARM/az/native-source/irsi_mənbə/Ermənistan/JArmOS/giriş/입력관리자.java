// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ermənistan.JArmOS.giriş;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 kod_VALUE 사이에서 giriş 사건을 안전하게 넘긴다. */
public final class 입력관리자 {
    private final Queue<입력사건> Hadisələr_Siyahı = new ArrayDeque<입력사건>();
    private final int 최대사건수;
    private int 버린사건수;

    public 입력관리자(int 최대사건수) {
        if (최대사건수 <= 0) {
            throw new IllegalArgumentException("hadisə 수가 올바르지 않습니다.");
        }
        this.최대사건수 = 최대사건수;
    }

    public synchronized void 키누름(int Açar_verilənlər) {
        넣기(new 입력사건(입력사건.tip.키누름, Açar_verilənlər & 0xff, 0));
    }

    public synchronized void 키놓음(int Açar_verilənlər) {
        넣기(new 입력사건(입력사건.tip.키놓음, Açar_verilənlər & 0xff, 0));
    }

    public synchronized void 쥐이동(int 가로, int Şaquli_yerinə_qoymaq) {
        넣기(new 입력사건(입력사건.tip.쥐이동, 가로, Şaquli_yerinə_qoymaq));
    }

    public synchronized 입력사건 Sonrakı_hadisə() {
        return Hadisələr_Siyahı.poll();
    }

    public synchronized int 버린사건수() {
        return 버린사건수;
    }

    private void 넣기(입력사건 hadisə) {
        if (Hadisələr_Siyahı.size() == 최대사건수) {
            Hadisələr_Siyahı.poll();
            버린사건수++;
        }
        Hadisələr_Siyahı.offer(hadisə);
    }
}

