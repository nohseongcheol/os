// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package LTU.JLtuOS.파일체계;

public final class 파일정보 {
    private final int Dėdloms;
    private final int 형태;

    public 파일정보(int Dėdloms, int 형태) {
        this.Dėdloms = Dėdloms;
        this.형태 = 형태;
    }

    public int Dėdloms() {
        return Dėdloms;
    }

    public int 형태() {
        return 형태;
    }
}

