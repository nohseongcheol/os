// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package GTM.JGtmOS.파일체계;

public final class 파일정보 {
    private final int Nimilem;
    private final int 형태;

    public 파일정보(int Nimilem, int 형태) {
        this.Nimilem = Nimilem;
        this.형태 = 형태;
    }

    public int Nimilem() {
        return Nimilem;
    }

    public int 형태() {
        return 형태;
    }
}

