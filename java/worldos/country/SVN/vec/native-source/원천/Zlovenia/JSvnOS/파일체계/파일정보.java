// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Zlovenia.JSvnOS.파일체계;

public final class 파일정보 {
    private final int Dimension_in_byte;
    private final int 형태;

    public 파일정보(int Dimension_in_byte, int 형태) {
        this.Dimension_in_byte = Dimension_in_byte;
        this.형태 = 형태;
    }

    public int Dimension_in_byte() {
        return Dimension_in_byte;
    }

    public int 형태() {
        return 형태;
    }
}

