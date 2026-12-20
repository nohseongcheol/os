// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ᱤᱱᱰᱤᱭᱟ.JIndOS.파일체계;

public final class 파일정보 {
    private final int ᱢᱟᱯ;
    private final int 형태;

    public 파일정보(int ᱢᱟᱯ, int 형태) {
        this.ᱢᱟᱯ = ᱢᱟᱯ;
        this.형태 = 형태;
    }

    public int ᱢᱟᱯ() {
        return ᱢᱟᱯ;
    }

    public int 형태() {
        return 형태;
    }
}

