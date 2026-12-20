// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nimska.JDeuOS.파일체계;

public final class 파일정보 {
    private final int Wjelikosć_byte;
    private final int 형태;

    public 파일정보(int Wjelikosć_byte, int 형태) {
        this.Wjelikosć_byte = Wjelikosć_byte;
        this.형태 = 형태;
    }

    public int Wjelikosć_byte() {
        return Wjelikosć_byte;
    }

    public int 형태() {
        return 형태;
    }
}

