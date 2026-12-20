// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package TKL.JTklOS.파일체계;

public final class 파일정보 {
    private final int lahi;
    private final int 형태;

    public 파일정보(int lahi, int 형태) {
        this.lahi = lahi;
        this.형태 = 형태;
    }

    public int lahi() {
        return lahi;
    }

    public int 형태() {
        return 형태;
    }
}

