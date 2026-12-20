// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Città_del_Vaticano.JVatOS.cellulare_VALORE;

/** PIT 계층이 올리는 틱과 선점 시점을 관리한다. */
public final class clock {
    private final int impulsiAlSecondo;
    private long conteggio;

    public clock(int impulsiAlSecondo) {
        if (impulsiAlSecondo <= 0) {
            throw new IllegalArgumentException("초당 tick_VALORE 수가 올바르지 않습니다.");
        }
        this.impulsiAlSecondo = impulsiAlSecondo;
    }

    public long tick_VALORE() {
        return ++conteggio;
    }

    public long conteggio() {
        return conteggio;
    }

    public long millisecondiTrascorsi() {
        return conteggio * 1000L / impulsiAlSecondo;
    }
}

