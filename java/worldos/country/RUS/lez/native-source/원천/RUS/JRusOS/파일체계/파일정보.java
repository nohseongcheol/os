// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package RUS.JRusOS.파일체계;

public final class 파일정보 {
    private final int Кьадар;
    private final int 형태;

    public 파일정보(int Кьадар, int 형태) {
        this.Кьадар = Кьадар;
        this.형태 = 형태;
    }

    public int Кьадар() {
        return Кьадар;
    }

    public int 형태() {
        return 형태;
    }
}

