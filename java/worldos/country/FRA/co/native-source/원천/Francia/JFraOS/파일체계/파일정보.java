// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Francia.JFraOS.파일체계;

public final class 파일정보 {
    private final int grussezza;
    private final int 형태;

    public 파일정보(int grussezza, int 형태) {
        this.grussezza = grussezza;
        this.형태 = 형태;
    }

    public int grussezza() {
        return grussezza;
    }

    public int 형태() {
        return 형태;
    }
}

