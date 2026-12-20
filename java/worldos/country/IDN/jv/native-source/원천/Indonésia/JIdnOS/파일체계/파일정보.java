// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Indonésia.JIdnOS.파일체계;

public final class 파일정보 {
    private final int Ukuran_bèt;
    private final int 형태;

    public 파일정보(int Ukuran_bèt, int 형태) {
        this.Ukuran_bèt = Ukuran_bèt;
        this.형태 = 형태;
    }

    public int Ukuran_bèt() {
        return Ukuran_bèt;
    }

    public int 형태() {
        return 형태;
    }
}

