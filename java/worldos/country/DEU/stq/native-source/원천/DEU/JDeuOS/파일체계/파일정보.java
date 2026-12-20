// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package DEU.JDeuOS.파일체계;

public final class 파일정보 {
    private final int Grööte;
    private final int 형태;

    public 파일정보(int Grööte, int 형태) {
        this.Grööte = Grööte;
        this.형태 = 형태;
    }

    public int Grööte() {
        return Grööte;
    }

    public int 형태() {
        return 형태;
    }
}

