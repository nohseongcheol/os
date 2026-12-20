// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ռուսաստան.JRusOS.Մուտք;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 կոդ_արժեք 사이에서 Մուտք 사건을 안전하게 넘긴다. */
public final class 입력관리자 {
    private final Queue<입력사건> Դեպքեր_Ցուցակ = new ArrayDeque<입력사건>();
    private final int 최대사건수;
    private int 버린사건수;

    public 입력관리자(int 최대사건수) {
        if (최대사건수 <= 0) {
            throw new IllegalArgumentException("միջոցառում 수가 올바르지 않습니다.");
        }
        this.최대사건수 = 최대사건수;
    }

    public synchronized void 키누름(int ստեղն_տվյալ) {
        넣기(new 입력사건(입력사건.տեսակ.키누름, ստեղն_տվյալ & 0xff, 0));
    }

    public synchronized void 키놓음(int ստեղն_տվյալ) {
        넣기(new 입력사건(입력사건.տեսակ.키놓음, ստեղն_տվյալ & 0xff, 0));
    }

    public synchronized void 쥐이동(int 가로, int Ուղղահայաց_դիրք) {
        넣기(new 입력사건(입력사건.տեսակ.쥐이동, 가로, Ուղղահայաց_դիրք));
    }

    public synchronized 입력사건 Հաջորդը_միջոցառում() {
        return Դեպքեր_Ցուցակ.poll();
    }

    public synchronized int 버린사건수() {
        return 버린사건수;
    }

    private void 넣기(입력사건 միջոցառում) {
        if (Դեպքեր_Ցուցակ.size() == 최대사건수) {
            Դեպքեր_Ցուցակ.poll();
            버린사건수++;
        }
        Դեպքեր_Ցուցակ.offer(միջոցառում);
    }
}

