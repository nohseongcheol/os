// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package COD.JCodOS.nti;

public final class 파일정보 {
    private final int deezolo;
    private final int 형태;

    public 파일정보(int deezolo, int 형태) {
        this.deezolo = deezolo;
        this.형태 = 형태;
    }

    public int deezolo() {
        return deezolo;
    }

    public int 형태() {
        return 형태;
    }
}

