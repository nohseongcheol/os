// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package MAR.JMarOS.파일체계;

public final class 파일정보 {
    private final int لحجم;
    private final int 형태;

    public 파일정보(int لحجم, int 형태) {
        this.لحجم = لحجم;
        this.형태 = 형태;
    }

    public int لحجم() {
        return لحجم;
    }

    public int 형태() {
        return 형태;
    }
}

