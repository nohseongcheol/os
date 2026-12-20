// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package MEX.JMexOS.파일체계;

public final class 파일정보 {
    private final int Bajlip;
    private final int 형태;

    public 파일정보(int Bajlip, int 형태) {
        this.Bajlip = Bajlip;
        this.형태 = 형태;
    }

    public int Bajlip() {
        return Bajlip;
    }

    public int 형태() {
        return 형태;
    }
}

