// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package MYS.JMysOS.파일체계;

public final class 파일정보 {
    private final int Tipong;
    private final int 형태;

    public 파일정보(int Tipong, int 형태) {
        this.Tipong = Tipong;
        this.형태 = 형태;
    }

    public int Tipong() {
        return Tipong;
    }

    public int 형태() {
        return 형태;
    }
}

