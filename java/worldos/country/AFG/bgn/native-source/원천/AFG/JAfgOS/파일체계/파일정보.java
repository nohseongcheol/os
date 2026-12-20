// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package AFG.JAfgOS.파일체계;

public final class 파일정보 {
    private final int اندازه;
    private final int 형태;

    public 파일정보(int اندازه, int 형태) {
        this.اندازه = اندازه;
        this.형태 = 형태;
    }

    public int اندازه() {
        return اندازه;
    }

    public int 형태() {
        return 형태;
    }
}

