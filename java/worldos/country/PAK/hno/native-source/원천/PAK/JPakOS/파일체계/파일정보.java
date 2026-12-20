// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package PAK.JPakOS.파일체계;

public final class 파일정보 {
    private final int قد;
    private final int 형태;

    public 파일정보(int قد, int 형태) {
        this.قد = قد;
        this.형태 = 형태;
    }

    public int قد() {
        return قد;
    }

    public int 형태() {
        return 형태;
    }
}

