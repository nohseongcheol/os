// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package MEX.JMexOS.파일체계;

public final class 파일정보 {
    private final int Tamaño;
    private final int 형태;

    public 파일정보(int Tamaño, int 형태) {
        this.Tamaño = Tamaño;
        this.형태 = 형태;
    }

    public int Tamaño() {
        return Tamaño;
    }

    public int 형태() {
        return 형태;
    }
}

