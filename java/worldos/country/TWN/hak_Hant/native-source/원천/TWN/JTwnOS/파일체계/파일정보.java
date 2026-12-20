// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package TWN.JTwnOS.파일체계;

public final class 파일정보 {
    private final int 大細;
    private final int 형태;

    public 파일정보(int 大細, int 형태) {
        this.大細 = 大細;
        this.형태 = 형태;
    }

    public int 大細() {
        return 大細;
    }

    public int 형태() {
        return 형태;
    }
}

