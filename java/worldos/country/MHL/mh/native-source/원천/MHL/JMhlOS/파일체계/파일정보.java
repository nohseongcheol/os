// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package MHL.JMhlOS.파일체계;

public final class 파일정보 {
    private final int jaij;
    private final int 형태;

    public 파일정보(int jaij, int 형태) {
        this.jaij = jaij;
        this.형태 = 형태;
    }

    public int jaij() {
        return jaij;
    }

    public int 형태() {
        return 형태;
    }
}

