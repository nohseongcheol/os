// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Polska.JPolOS.파일체계;

public final class 파일정보 {
    private final int Rozmior_bajty;
    private final int 형태;

    public 파일정보(int Rozmior_bajty, int 형태) {
        this.Rozmior_bajty = Rozmior_bajty;
        this.형태 = 형태;
    }

    public int Rozmior_bajty() {
        return Rozmior_bajty;
    }

    public int 형태() {
        return 형태;
    }
}

