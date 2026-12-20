// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package USA.JUsaOS.Dokumenta_Sistemo;

public final class 파일정보 {
    private final int Grandeso;
    private final int 형태;

    public 파일정보(int Grandeso, int 형태) {
        this.Grandeso = Grandeso;
        this.형태 = 형태;
    }

    public int Grandeso() {
        return Grandeso;
    }

    public int 형태() {
        return 형태;
    }
}

