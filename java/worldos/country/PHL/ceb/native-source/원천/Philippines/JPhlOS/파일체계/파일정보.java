// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Philippines.JPhlOS.파일체계;

public final class 파일정보 {
    private final int gidak_on;
    private final int 형태;

    public 파일정보(int gidak_on, int 형태) {
        this.gidak_on = gidak_on;
        this.형태 = 형태;
    }

    public int gidak_on() {
        return gidak_on;
    }

    public int 형태() {
        return 형태;
    }
}

