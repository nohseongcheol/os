// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Zimbabwe.JZweOS.파일체계;

public final class 파일정보 {
    private final int Makuriro;
    private final int 형태;

    public 파일정보(int Makuriro, int 형태) {
        this.Makuriro = Makuriro;
        this.형태 = 형태;
    }

    public int Makuriro() {
        return Makuriro;
    }

    public int 형태() {
        return 형태;
    }
}

