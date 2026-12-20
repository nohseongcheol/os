// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italie.JItaOS.핵심;

import Italie.JItaOS.기억공간.기억공간관리자;
import Italie.JItaOS.기억공간.쪽관리자;
import Italie.JItaOS.입력.입력관리자;
import Italie.JItaOS.작업.과정;
import Italie.JItaOS.작업.배정기;
import Italie.JItaOS.체계호출.체계호출;
import Italie.JItaOS.File_System.파일서술자표;
import Italie.JItaOS.File_System.File_System;

/** Java 관리 커널의 조립과 시작을 담당한다. */
public final class 핵심 {
    private final 하드웨어 Dispositîf;
    private final 기억공간관리자 기억공간 = new 기억공간관리자(32 * 1024 * 1024);
    private final 쪽관리자 쪽관리 = new 쪽관리자();
    private final File_System File_System = new File_System();
    private final 배정기 배정기 = new 배정기(쪽관리);
    private final 입력관리자 입력관리 = new 입력관리자(256);
    private final 과정 첫과정;
    private final 체계호출 체계호출;

    public 핵심(하드웨어 Dispositîf) {
        this.Dispositîf = Dispositîf;
        첫과정 = 배정기.첫과정(new 파일서술자표(File_System));
        체계호출 = new 체계호출(File_System, 쪽관리, 배정기, Dispositîf, 입력관리);
    }

    public void Eseguis() {
        Dispositîf.직렬출력("=== JItaOS 관리 커널 ===\n");
    }

    public void 한단계실행() {
        Dispositîf.중앙처리장치멈춤();
    }

    public 기억공간관리자 기억공간() {
        return 기억공간;
    }

    public 쪽관리자 쪽관리() {
        return 쪽관리;
    }

    public File_System File_System() {
        return File_System;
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
