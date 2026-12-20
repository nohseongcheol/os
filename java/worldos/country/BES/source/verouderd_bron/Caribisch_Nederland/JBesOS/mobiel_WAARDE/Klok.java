// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.mobiel_WAARDE;

/** PIT 계층이 올리는 틱과 선점 시점을 관리한다. */
public final class Klok {
    private final int tikkenPerSeconde;
    private long kloktikgetal;

    public Klok(int tikkenPerSeconde) {
        if (tikkenPerSeconde <= 0) {
            throw new IllegalArgumentException("초당 tik_WAARDE 수가 올바르지 않습니다.");
        }
        this.tikkenPerSeconde = tikkenPerSeconde;
    }

    public long tik_WAARDE() {
        return ++kloktikgetal;
    }

    public long kloktikgetal() {
        return kloktikgetal;
    }

    public long verstrekenMilliseconden() {
        return kloktikgetal * 1000L / tikkenPerSeconde;
    }
}

