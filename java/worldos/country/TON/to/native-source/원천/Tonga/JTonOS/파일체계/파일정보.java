// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Tonga.JTonOS.파일체계;

public final class 파일정보 {
    private final int Hono_lahi_ʻū_valu;
    private final int 형태;

    public 파일정보(int Hono_lahi_ʻū_valu, int 형태) {
        this.Hono_lahi_ʻū_valu = Hono_lahi_ʻū_valu;
        this.형태 = 형태;
    }

    public int Hono_lahi_ʻū_valu() {
        return Hono_lahi_ʻū_valu;
    }

    public int 형태() {
        return 형태;
    }
}

