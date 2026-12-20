// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ኤርትራ.JEriOS.파일체계;

public final class 파일정보 {
    private final int ሓጅም;
    private final int 형태;

    public 파일정보(int ሓጅም, int 형태) {
        this.ሓጅም = ሓጅም;
        this.형태 = 형태;
    }

    public int ሓጅም() {
        return ሓጅም;
    }

    public int 형태() {
        return 형태;
    }
}

