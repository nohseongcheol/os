// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italia.JItaOS.파일체계;

public final class 파일정보 {
    private final int Grandezza_in_bait;
    private final int 형태;

    public 파일정보(int Grandezza_in_bait, int 형태) {
        this.Grandezza_in_bait = Grandezza_in_bait;
        this.형태 = 형태;
    }

    public int Grandezza_in_bait() {
        return Grandezza_in_bait;
    }

    public int 형태() {
        return 형태;
    }
}

