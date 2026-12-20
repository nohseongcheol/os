// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Suopma.JFinOS.파일체계;

public final class 파일정보 {
    private final int Sturrodat;
    private final int 형태;

    public 파일정보(int Sturrodat, int 형태) {
        this.Sturrodat = Sturrodat;
        this.형태 = 형태;
    }

    public int Sturrodat() {
        return Sturrodat;
    }

    public int 형태() {
        return 형태;
    }
}

