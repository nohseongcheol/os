// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Tjiisklun.JDeuOS.파일체계;

public final class 파일정보 {
    private final int Grate;
    private final int 형태;

    public 파일정보(int Grate, int 형태) {
        this.Grate = Grate;
        this.형태 = 형태;
    }

    public int Grate() {
        return Grate;
    }

    public int 형태() {
        return 형태;
    }
}

