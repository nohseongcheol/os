// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Босна_и_Херцеговина.JBihOS.Систем_датотека;

public final class 파일정보 {
    private final int Величина;
    private final int 형태;

    public 파일정보(int Величина, int 형태) {
        this.Величина = Величина;
        this.형태 = 형태;
    }

    public int Величина() {
        return Величина;
    }

    public int 형태() {
        return 형태;
    }
}

