// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ITA.JItaOS.파일체계;

public final class 파일정보 {
    private final int Misuri_in_byte;
    private final int 형태;

    public 파일정보(int Misuri_in_byte, int 형태) {
        this.Misuri_in_byte = Misuri_in_byte;
        this.형태 = 형태;
    }

    public int Misuri_in_byte() {
        return Misuri_in_byte;
    }

    public int 형태() {
        return 형태;
    }
}

