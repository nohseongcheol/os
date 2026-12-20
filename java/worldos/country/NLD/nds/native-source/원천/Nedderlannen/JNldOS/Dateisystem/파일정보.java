// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nedderlannen.JNldOS.Dateisystem;

public final class 파일정보 {
    private final int Gröte;
    private final int 형태;

    public 파일정보(int Gröte, int 형태) {
        this.Gröte = Gröte;
        this.형태 = 형태;
    }

    public int Gröte() {
        return Gröte;
    }

    public int 형태() {
        return 형태;
    }
}

