// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Němska.JDeuOS.파일체계;

public final class 파일정보 {
    private final int wulkosć_byte;
    private final int 형태;

    public 파일정보(int wulkosć_byte, int 형태) {
        this.wulkosć_byte = wulkosć_byte;
        this.형태 = 형태;
    }

    public int wulkosć_byte() {
        return wulkosć_byte;
    }

    public int 형태() {
        return 형태;
    }
}

