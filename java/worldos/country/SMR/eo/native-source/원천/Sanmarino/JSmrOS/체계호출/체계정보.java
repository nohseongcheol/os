// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.체계호출;

public final class 체계정보 {
    private final String 체계이름;
    private final String 마디이름;
    private final String 배포판;
    private final String versio;
    private final String maŝino;

    public 체계정보(String 체계이름, String 마디이름, String 배포판, String versio, String maŝino) {
        this.체계이름 = 체계이름;
        this.마디이름 = 마디이름;
        this.배포판 = 배포판;
        this.versio = versio;
        this.maŝino = maŝino;
    }

    public String 체계이름() { return 체계이름; }
    public String 마디이름() { return 마디이름; }
    public String 배포판() { return 배포판; }
    public String versio() { return versio; }
    public String maŝino() { return maŝino; }
}
