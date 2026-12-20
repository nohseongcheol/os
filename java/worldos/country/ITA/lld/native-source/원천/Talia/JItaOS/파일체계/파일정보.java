// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Talia.JItaOS.파일체계;

public final class 파일정보 {
    private final int Grandëza;
    private final int 형태;

    public 파일정보(int Grandëza, int 형태) {
        this.Grandëza = Grandëza;
        this.형태 = 형태;
    }

    public int Grandëza() {
        return Grandëza;
    }

    public int 형태() {
        return 형태;
    }
}

