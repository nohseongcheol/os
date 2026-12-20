// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package IND.JIndOS.파일체계;

public final class 파일정보 {
    private final int ಗಾತ್ರೊ;
    private final int 형태;

    public 파일정보(int ಗಾತ್ರೊ, int 형태) {
        this.ಗಾತ್ರೊ = ಗಾತ್ರೊ;
        this.형태 = 형태;
    }

    public int ಗಾತ್ರೊ() {
        return ಗಾತ್ರೊ;
    }

    public int 형태() {
        return 형태;
    }
}

