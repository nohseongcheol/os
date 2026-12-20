// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Emetab_Kenya.JKenOS.파일체계;

public final class 파일정보 {
    private final int Ootindo;
    private final int 형태;

    public 파일정보(int Ootindo, int 형태) {
        this.Ootindo = Ootindo;
        this.형태 = 형태;
    }

    public int Ootindo() {
        return Ootindo;
    }

    public int 형태() {
        return 형태;
    }
}

