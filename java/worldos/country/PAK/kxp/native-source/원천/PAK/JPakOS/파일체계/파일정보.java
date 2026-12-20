// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package PAK.JPakOS.파일체계;

public final class 파일정보 {
    private final int مقدار_سائيز;
    private final int 형태;

    public 파일정보(int مقدار_سائيز, int 형태) {
        this.مقدار_سائيز = مقدار_سائيز;
        this.형태 = 형태;
    }

    public int مقدار_سائيز() {
        return مقدار_سائيز;
    }

    public int 형태() {
        return 형태;
    }
}

