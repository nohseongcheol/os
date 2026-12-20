// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Francia.JFraOS.Systema_de_files;

public final class 파일정보 {
    private final int Grandor;
    private final int 형태;

    public 파일정보(int Grandor, int 형태) {
        this.Grandor = Grandor;
        this.형태 = 형태;
    }

    public int Grandor() {
        return Grandor;
    }

    public int 형태() {
        return 형태;
    }
}

