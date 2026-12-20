// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Somaaliyaa.JSomOS.파일체계;

public final class 파일정보 {
    private final int hammamaa;
    private final int 형태;

    public 파일정보(int hammamaa, int 형태) {
        this.hammamaa = hammamaa;
        this.형태 = 형태;
    }

    public int hammamaa() {
        return hammamaa;
    }

    public int 형태() {
        return 형태;
    }
}

