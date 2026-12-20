// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italia.JItaOS.파일체계;

public final class 파일정보 {
    private final int Amzura_an_otet;
    private final int 형태;

    public 파일정보(int Amzura_an_otet, int 형태) {
        this.Amzura_an_otet = Amzura_an_otet;
        this.형태 = 형태;
    }

    public int Amzura_an_otet() {
        return Amzura_an_otet;
    }

    public int 형태() {
        return 형태;
    }
}

