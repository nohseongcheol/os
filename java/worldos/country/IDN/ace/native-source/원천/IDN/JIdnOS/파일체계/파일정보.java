// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package IDN.JIdnOS.파일체계;

public final class 파일정보 {
    private final int Rayek;
    private final int 형태;

    public 파일정보(int Rayek, int 형태) {
        this.Rayek = Rayek;
        this.형태 = 형태;
    }

    public int Rayek() {
        return Rayek;
    }

    public int 형태() {
        return 형태;
    }
}

