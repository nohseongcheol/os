// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ລາວ.JLaoOS.ຂາເຂົ້າ;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 ລະຫັດ_ຄ່າ 사이에서 ຂາເຂົ້າ 사건을 안전하게 넘긴다. */
public final class 입력관리자 {
    private final Queue<입력사건> 사건들 = new ArrayDeque<입력사건>();
    private final int 최대사건수;
    private int 버린사건수;

    public 입력관리자(int 최대사건수) {
        if (최대사건수 <= 0) {
            throw new IllegalArgumentException("ງານ 수가 올바르지 않습니다.");
        }
        this.최대사건수 = 최대사건수;
    }

    public synchronized void 키누름(int ກະແຈ_ຂໍ້ມູນ) {
        넣기(new 입력사건(입력사건.종류.키누름, ກະແຈ_ຂໍ້ມູນ & 0xff, 0));
    }

    public synchronized void 키놓음(int ກະແຈ_ຂໍ້ມູນ) {
        넣기(new 입력사건(입력사건.종류.키놓음, ກະແຈ_ຂໍ້ມູນ & 0xff, 0));
    }

    public synchronized void 쥐이동(int 가로, int ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ) {
        넣기(new 입력사건(입력사건.종류.쥐이동, 가로, ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ));
    }

    public synchronized 입력사건 ຕໍ່ໄປ_ງານ() {
        return 사건들.poll();
    }

    public synchronized int 버린사건수() {
        return 버린사건수;
    }

    private void 넣기(입력사건 ງານ) {
        if (사건들.size() == 최대사건수) {
            사건들.poll();
            버린사건수++;
        }
        사건들.offer(ງານ);
    }
}

