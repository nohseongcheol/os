// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ermenistan.JArmOS.Pergala_Pelan;

public final class 파일정보 {
    private final int Mezinahî;
    private final int 형태;

    public 파일정보(int Mezinahî, int 형태) {
        this.Mezinahî = Mezinahî;
        this.형태 = 형태;
    }

    public int Mezinahî() {
        return Mezinahî;
    }

    public int 형태() {
        return 형태;
    }
}

