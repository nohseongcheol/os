// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package EST.JEstOS.파일체계;

public final class 파일정보 {
    private final int Suurus_baidõn;
    private final int 형태;

    public 파일정보(int Suurus_baidõn, int 형태) {
        this.Suurus_baidõn = Suurus_baidõn;
        this.형태 = 형태;
    }

    public int Suurus_baidõn() {
        return Suurus_baidõn;
    }

    public int 형태() {
        return 형태;
    }
}

