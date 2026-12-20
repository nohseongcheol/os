// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package AZE.JAzeOS.파일체계;

public final class 파일정보 {
    private final int Pamjə;
    private final int 형태;

    public 파일정보(int Pamjə, int 형태) {
        this.Pamjə = Pamjə;
        this.형태 = 형태;
    }

    public int Pamjə() {
        return Pamjə;
    }

    public int 형태() {
        return 형태;
    }
}

