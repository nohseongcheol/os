// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package POL.JPolOS.파일체계;

public final class 파일정보 {
    private final int Greeße;
    private final int 형태;

    public 파일정보(int Greeße, int 형태) {
        this.Greeße = Greeße;
        this.형태 = 형태;
    }

    public int Greeße() {
        return Greeße;
    }

    public int 형태() {
        return 형태;
    }
}

