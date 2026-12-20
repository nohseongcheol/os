// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italie.JItaOS.File_System;

public final class 파일정보 {
    private final int Dimension;
    private final int 형태;

    public 파일정보(int Dimension, int 형태) {
        this.Dimension = Dimension;
        this.형태 = 형태;
    }

    public int Dimension() {
        return Dimension;
    }

    public int 형태() {
        return 형태;
    }
}

