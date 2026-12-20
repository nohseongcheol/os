// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package IRN.JIrnOS.파일체계;

public final class 파일정보 {
    private final int ئەنازە;
    private final int 형태;

    public 파일정보(int ئەنازە, int 형태) {
        this.ئەنازە = ئەنازە;
        this.형태 = 형태;
    }

    public int ئەنازە() {
        return ئەنازە;
    }

    public int 형태() {
        return 형태;
    }
}

