// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package eSwatini.JSwzOS.파일체계;

public final class 파일정보 {
    private final int Isayizi;
    private final int 형태;

    public 파일정보(int Isayizi, int 형태) {
        this.Isayizi = Isayizi;
        this.형태 = 형태;
    }

    public int Isayizi() {
        return Isayizi;
    }

    public int 형태() {
        return 형태;
    }
}

