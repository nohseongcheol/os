// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Рәсәй.JRusOS.파일체계;

public final class 파일정보 {
    private final int Күләм;
    private final int 형태;

    public 파일정보(int Күләм, int 형태) {
        this.Күләм = Күләм;
        this.형태 = 형태;
    }

    public int Күләм() {
        return Күләм;
    }

    public int 형태() {
        return 형태;
    }
}

