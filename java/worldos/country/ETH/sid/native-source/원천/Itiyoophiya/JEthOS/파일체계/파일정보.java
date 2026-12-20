// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Itiyoophiya.JEthOS.파일체계;

public final class 파일정보 {
    private final int Bikka;
    private final int 형태;

    public 파일정보(int Bikka, int 형태) {
        this.Bikka = Bikka;
        this.형태 = 형태;
    }

    public int Bikka() {
        return Bikka;
    }

    public int 형태() {
        return 형태;
    }
}

