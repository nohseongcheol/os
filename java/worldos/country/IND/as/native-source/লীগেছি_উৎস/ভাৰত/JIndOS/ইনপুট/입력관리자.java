// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ভাৰত.JIndOS.ইনপুট;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 코드 사이에서 ইনপুট 사건을 안전하게 넘긴다. */
public final class 입력관리자 {
    private final Queue<입력사건> ইভেণ্টসমূহ_সূচী = new ArrayDeque<입력사건>();
    private final int 최대사건수;
    private int 버린사건수;

    public 입력관리자(int 최대사건수) {
        if (최대사건수 <= 0) {
            throw new IllegalArgumentException("ইভেণ্ট 수가 올바르지 않습니다.");
        }
        this.최대사건수 = 최대사건수;
    }

    public synchronized void 키누름(int কী_ডাটা) {
        넣기(new 입력사건(입력사건.종류.키누름, কী_ডাটা & 0xff, 0));
    }

    public synchronized void 키놓음(int কী_ডাটা) {
        넣기(new 입력사건(입력사건.종류.키놓음, কী_ডাটা & 0xff, 0));
    }

    public synchronized void 쥐이동(int 가로, int উলম্ব_স্থান_সলনি_কৰক) {
        넣기(new 입력사건(입력사건.종류.쥐이동, 가로, উলম্ব_স্থান_সলনি_কৰক));
    }

    public synchronized 입력사건 পৰৱৰ্তী_ইভেণ্ট() {
        return ইভেণ্টসমূহ_সূচী.poll();
    }

    public synchronized int 버린사건수() {
        return 버린사건수;
    }

    private void 넣기(입력사건 ইভেণ্ট) {
        if (ইভেণ্টসমূহ_সূচী.size() == 최대사건수) {
            ইভেণ্টসমূহ_সূচী.poll();
            버린사건수++;
        }
        ইভেণ্টসমূহ_সূচী.offer(ইভেণ্ট);
    }
}

