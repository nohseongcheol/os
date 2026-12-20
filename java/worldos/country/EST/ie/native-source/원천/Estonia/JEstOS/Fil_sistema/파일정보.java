// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Estonia.JEstOS.Fil_sistema;

public final class 파일정보 {
    private final int Grandore;
    private final int 형태;

    public 파일정보(int Grandore, int 형태) {
        this.Grandore = Grandore;
        this.형태 = 형태;
    }

    public int Grandore() {
        return Grandore;
    }

    public int 형태() {
        return 형태;
    }
}

