// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Republica_Moldova.JMdaOS.intrare;

public final class 입력사건 {
    public enum tipar {
        Cheie_nefuncțional,
        키놓음,
        쥐이동,
        쥐단추누름,
        쥐단추놓음
    }

    private final tipar natură_eveniment;
    private final int 첫째값;
    private final int SECOND_VALUE;

    public 입력사건(tipar natură_eveniment, int 첫째값, int SECOND_VALUE) {
        this.natură_eveniment = natură_eveniment;
        this.첫째값 = 첫째값;
        this.SECOND_VALUE = SECOND_VALUE;
    }

    public tipar natură_eveniment() {
        return natură_eveniment;
    }

    public int 첫째값() {
        return 첫째값;
    }

    public int SECOND_VALUE() {
        return SECOND_VALUE;
    }
}

