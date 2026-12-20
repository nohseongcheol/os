// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italia.JItaOS.파일체계;

public final class 파일정보 {
    private final int Dimensción;
    private final int 형태;

    public 파일정보(int Dimensción, int 형태) {
        this.Dimensción = Dimensción;
        this.형태 = 형태;
    }

    public int Dimensción() {
        return Dimensción;
    }

    public int 형태() {
        return 형태;
    }
}

