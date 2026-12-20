// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Frañs.JFraOS.핵심;

import Frañs.JFraOS.기억공간.기억공간관리자;
import Frañs.JFraOS.기억공간.쪽관리자;
import Frañs.JFraOS.Enankañ.입력관리자;
import Frañs.JFraOS.작업.과정;
import Frañs.JFraOS.작업.배정기;
import Frañs.JFraOS.체계호출.체계호출;
import Frañs.JFraOS.Reizhiad_restroù.파일서술자표;
import Frañs.JFraOS.Reizhiad_restroù.Reizhiad_restroù;

/** Java 관리 커널의 조립과 시작을 담당한다. */
public final class 핵심 {
    private final periant Trobarzhell;
    private final 기억공간관리자 기억공간 = new 기억공간관리자(32 * 1024 * 1024);
    private final 쪽관리자 쪽관리 = new 쪽관리자();
    private final Reizhiad_restroù Reizhiad_restroù = new Reizhiad_restroù();
    private final 배정기 배정기 = new 배정기(쪽관리);
    private final 입력관리자 입력관리 = new 입력관리자(256);
    private final 과정 첫과정;
    private final 체계호출 체계호출;

    public 핵심(periant Trobarzhell) {
        this.Trobarzhell = Trobarzhell;
        첫과정 = 배정기.첫과정(new 파일서술자표(Reizhiad_restroù));
        체계호출 = new 체계호출(Reizhiad_restroù, 쪽관리, 배정기, Trobarzhell, 입력관리);
    }

    public void Seveniñ_2() {
        Trobarzhell.직렬출력("=== JFraOS 관리 커널 ===\n");
    }

    public void 한단계실행() {
        Trobarzhell.중앙처리장치멈춤();
    }

    public 기억공간관리자 기억공간() {
        return 기억공간;
    }

    public 쪽관리자 쪽관리() {
        return 쪽관리;
    }

    public Reizhiad_restroù Reizhiad_restroù() {
        return Reizhiad_restroù;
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
