// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package SWE.JSweOS.파일체계;

public final class 파일정보 {
    private final int Stoerre;
    private final int 형태;

    public 파일정보(int Stoerre, int 형태) {
        this.Stoerre = Stoerre;
        this.형태 = 형태;
    }

    public int Stoerre() {
        return Stoerre;
    }

    public int 형태() {
        return 형태;
    }
}

