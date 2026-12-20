// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Kenya.JKenOS.파일체계;

public final class 파일정보 {
    private final int Mapimo;
    private final int 형태;

    public 파일정보(int Mapimo, int 형태) {
        this.Mapimo = Mapimo;
        this.형태 = 형태;
    }

    public int Mapimo() {
        return Mapimo;
    }

    public int 형태() {
        return 형태;
    }
}

