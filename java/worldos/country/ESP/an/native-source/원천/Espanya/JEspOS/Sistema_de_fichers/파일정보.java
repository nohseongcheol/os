// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Espanya.JEspOS.Sistema_de_fichers;

public final class 파일정보 {
    private final int Grandaria;
    private final int 형태;

    public 파일정보(int Grandaria, int 형태) {
        this.Grandaria = Grandaria;
        this.형태 = 형태;
    }

    public int Grandaria() {
        return Grandaria;
    }

    public int 형태() {
        return 형태;
    }
}

