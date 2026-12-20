// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Doütschland.JDeuOS.파일체계;

public final class 파일정보 {
    private final int Byte;
    private final int 형태;

    public 파일정보(int Byte, int 형태) {
        this.Byte = Byte;
        this.형태 = 형태;
    }

    public int Byte() {
        return Byte;
    }

    public int 형태() {
        return 형태;
    }
}

