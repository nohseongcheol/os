// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Danmark.JDnkOS.체계호출;

public final class 체계정보 {
    private final String 체계이름;
    private final String 마디이름;
    private final String 배포판;
    private final String útgáva;
    private final String maskina;

    public 체계정보(String 체계이름, String 마디이름, String 배포판, String útgáva, String maskina) {
        this.체계이름 = 체계이름;
        this.마디이름 = 마디이름;
        this.배포판 = 배포판;
        this.útgáva = útgáva;
        this.maskina = maskina;
    }

    public String 체계이름() { return 체계이름; }
    public String 마디이름() { return 마디이름; }
    public String 배포판() { return 배포판; }
    public String útgáva() { return útgáva; }
    public String maskina() { return maskina; }
}
