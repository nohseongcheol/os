// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package BLZ.JBlzOS.파일체계;

public final class 파일정보 {
    private final int saiz;
    private final int 형태;

    public 파일정보(int saiz, int 형태) {
        this.saiz = saiz;
        this.형태 = 형태;
    }

    public int saiz() {
        return saiz;
    }

    public int 형태() {
        return 형태;
    }
}

