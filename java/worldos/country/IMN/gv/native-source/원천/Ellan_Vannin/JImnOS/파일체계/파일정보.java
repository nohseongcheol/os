// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ellan_Vannin.JImnOS.파일체계;

public final class 파일정보 {
    private final int Mooadys;
    private final int 형태;

    public 파일정보(int Mooadys, int 형태) {
        this.Mooadys = Mooadys;
        this.형태 = 형태;
    }

    public int Mooadys() {
        return Mooadys;
    }

    public int 형태() {
        return 형태;
    }
}

