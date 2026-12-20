// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package SWZ.JSwzOS.파일체계;

public final class 파일정보 {
    private final int Sayizi;
    private final int 형태;

    public 파일정보(int Sayizi, int 형태) {
        this.Sayizi = Sayizi;
        this.형태 = 형태;
    }

    public int Sayizi() {
        return Sayizi;
    }

    public int 형태() {
        return 형태;
    }
}

