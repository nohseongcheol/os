// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Босна_и_Херцеговина.JBihOS.핵심;

import Босна_и_Херцеговина.JBihOS.기억공간.기억공간관리자;
import Босна_и_Херцеговина.JBihOS.기억공간.쪽관리자;
import Босна_и_Херцеговина.JBihOS.Унос.입력관리자;
import Босна_и_Херцеговина.JBihOS.작업.과정;
import Босна_и_Херцеговина.JBihOS.작업.배정기;
import Босна_и_Херцеговина.JBihOS.체계호출.체계호출;
import Босна_и_Херцеговина.JBihOS.Систем_датотека.파일서술자표;
import Босна_и_Херцеговина.JBihOS.Систем_датотека.Систем_датотека;

/** Java 관리 커널의 조립과 시작을 담당한다. */
public final class 핵심 {
    private final 하드웨어 Уређај;
    private final 기억공간관리자 기억공간 = new 기억공간관리자(32 * 1024 * 1024);
    private final 쪽관리자 쪽관리 = new 쪽관리자();
    private final Систем_датотека Систем_датотека = new Систем_датотека();
    private final 배정기 배정기 = new 배정기(쪽관리);
    private final 입력관리자 입력관리 = new 입력관리자(256);
    private final 과정 첫과정;
    private final 체계호출 체계호출;

    public 핵심(하드웨어 Уређај) {
        this.Уређај = Уређај;
        첫과정 = 배정기.첫과정(new 파일서술자표(Систем_датотека));
        체계호출 = new 체계호출(Систем_датотека, 쪽관리, 배정기, Уређај, 입력관리);
    }

    public void Покрени() {
        Уређај.직렬출력("=== JBihOS 관리 커널 ===\n");
    }

    public void 한단계실행() {
        Уређај.중앙처리장치멈춤();
    }

    public 기억공간관리자 기억공간() {
        return 기억공간;
    }

    public 쪽관리자 쪽관리() {
        return 쪽관리;
    }

    public Систем_датотека Систем_датотека() {
        return Систем_датотека;
    }

    public 배정기 배정기() {
        return 배정기;
    }

    public 입력관리자 입력관리() {
        return 입력관리;
    }

    public 과정 첫과정() {
        return 첫과정;
    }

    public 체계호출 체계호출() {
        return 체계호출;
    }
}
