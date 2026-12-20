// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Latvija.JLvaOS.Ievade;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 CODE_VALUE 사이에서 Ievade 사건을 안전하게 넘긴다. */
public final class 입력관리자 {
    private final Queue<입력사건> Notikumi_Saraksts = new ArrayDeque<입력사건>();
    private final int 최대사건수;
    private int 버린사건수;

    public 입력관리자(int 최대사건수) {
        if (최대사건수 <= 0) {
            throw new IllegalArgumentException("Notikums 수가 올바르지 않습니다.");
        }
        this.최대사건수 = 최대사건수;
    }

    public synchronized void Atslēga_nedarbojas(int Atslēga_dati) {
        넣기(new 입력사건(입력사건.종류.Atslēga_nedarbojas, Atslēga_dati & 0xff, 0));
    }

    public synchronized void 키놓음(int Atslēga_dati) {
        넣기(new 입력사건(입력사건.종류.키놓음, Atslēga_dati & 0xff, 0));
    }

    public synchronized void 쥐이동(int 가로, int vertikāle_amats) {
        넣기(new 입력사건(입력사건.종류.쥐이동, 가로, vertikāle_amats));
    }

    public synchronized 입력사건 Tālāk_notikums() {
        return Notikumi_Saraksts.poll();
    }

    public synchronized int 버린사건수() {
        return 버린사건수;
    }

    private void 넣기(입력사건 Notikums) {
        if (Notikumi_Saraksts.size() == 최대사건수) {
            Notikumi_Saraksts.poll();
            버린사건수++;
        }
        Notikumi_Saraksts.offer(Notikums);
    }
}

