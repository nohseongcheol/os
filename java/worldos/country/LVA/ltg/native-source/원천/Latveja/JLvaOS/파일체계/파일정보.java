// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Latveja.JLvaOS.파일체계;

public final class 파일정보 {
    private final int Mārs;
    private final int 형태;

    public 파일정보(int Mārs, int 형태) {
        this.Mārs = Mārs;
        this.형태 = 형태;
    }

    public int Mārs() {
        return Mārs;
    }

    public int 형태() {
        return 형태;
    }
}

