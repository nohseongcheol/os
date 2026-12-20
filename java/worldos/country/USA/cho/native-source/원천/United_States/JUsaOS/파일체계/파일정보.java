// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package United_States.JUsaOS.파일체계;

public final class 파일정보 {
    private final int chito;
    private final int 형태;

    public 파일정보(int chito, int 형태) {
        this.chito = chito;
        this.형태 = 형태;
    }

    public int chito() {
        return chito;
    }

    public int 형태() {
        return 형태;
    }
}

