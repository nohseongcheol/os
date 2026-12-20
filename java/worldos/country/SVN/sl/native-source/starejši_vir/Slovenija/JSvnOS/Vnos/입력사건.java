// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Slovenija.JSvnOS.Vnos;

public final class 입력사건 {
    public enum vrsta {
        Ključ_ne_deluje,
        키놓음,
        쥐이동,
        쥐단추누름,
        쥐단추놓음
    }

    private final vrsta vrsta_dogodka;
    private final int 첫째값;
    private final int SECOND_VALUE;

    public 입력사건(vrsta vrsta_dogodka, int 첫째값, int SECOND_VALUE) {
        this.vrsta_dogodka = vrsta_dogodka;
        this.첫째값 = 첫째값;
        this.SECOND_VALUE = SECOND_VALUE;
    }

    public vrsta vrsta_dogodka() {
        return vrsta_dogodka;
    }

    public int 첫째값() {
        return 첫째값;
    }

    public int SECOND_VALUE() {
        return SECOND_VALUE;
    }
}

