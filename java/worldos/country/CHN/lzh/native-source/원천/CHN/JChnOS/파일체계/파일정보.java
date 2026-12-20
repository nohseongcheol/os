// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package CHN.JChnOS.파일체계;

public final class 파일정보 {
    private final int 幅_位元組;
    private final int 형태;

    public 파일정보(int 幅_位元組, int 형태) {
        this.幅_位元組 = 幅_位元組;
        this.형태 = 형태;
    }

    public int 幅_位元組() {
        return 幅_位元組;
    }

    public int 형태() {
        return 형태;
    }
}

