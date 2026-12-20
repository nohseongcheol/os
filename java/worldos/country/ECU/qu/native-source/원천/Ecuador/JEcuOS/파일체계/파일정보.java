// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ecuador.JEcuOS.파일체계;

public final class 파일정보 {
    private final int Hatun_kay;
    private final int 형태;

    public 파일정보(int Hatun_kay, int 형태) {
        this.Hatun_kay = Hatun_kay;
        this.형태 = 형태;
    }

    public int Hatun_kay() {
        return Hatun_kay;
    }

    public int 형태() {
        return 형태;
    }
}

