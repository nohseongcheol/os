// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package UKR.JUkrOS.파일체계;

public final class 파일정보 {
    private final int Розмір_в_байтах;
    private final int 형태;

    public 파일정보(int Розмір_в_байтах, int 형태) {
        this.Розмір_в_байтах = Розмір_в_байтах;
        this.형태 = 형태;
    }

    public int Розмір_в_байтах() {
        return Розмір_в_байтах;
    }

    public int 형태() {
        return 형태;
    }
}

