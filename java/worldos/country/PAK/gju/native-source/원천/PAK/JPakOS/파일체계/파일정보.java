// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package PAK.JPakOS.파일체계;

public final class 파일정보 {
    private final int ناپ;
    private final int 형태;

    public 파일정보(int ناپ, int 형태) {
        this.ناپ = ناپ;
        this.형태 = 형태;
    }

    public int ناپ() {
        return ناپ;
    }

    public int 형태() {
        return 형태;
    }
}

