// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package GRC.JGrcOS.파일체계;

public final class 파일정보 {
    private final int Μέγεθος;
    private final int 형태;

    public 파일정보(int Μέγεθος, int 형태) {
        this.Μέγεθος = Μέγεθος;
        this.형태 = 형태;
    }

    public int Μέγεθος() {
        return Μέγεθος;
    }

    public int 형태() {
        return 형태;
    }
}

