// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package CHN.JChnOS.파일체계;

public final class 파일정보 {
    private final int ꓪꓴꓺ;
    private final int 형태;

    public 파일정보(int ꓪꓴꓺ, int 형태) {
        this.ꓪꓴꓺ = ꓪꓴꓺ;
        this.형태 = 형태;
    }

    public int ꓪꓴꓺ() {
        return ꓪꓴꓺ;
    }

    public int 형태() {
        return 형태;
    }
}

