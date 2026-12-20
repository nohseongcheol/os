// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Lezzayer.JDzaOS.핵심;

import Lezzayer.JDzaOS.기억공간.기억공간관리자;
import Lezzayer.JDzaOS.기억공간.쪽관리자;
import Lezzayer.JDzaOS.Anekcam.입력관리자;
import Lezzayer.JDzaOS.작업.과정;
import Lezzayer.JDzaOS.작업.배정기;
import Lezzayer.JDzaOS.체계호출.체계호출;
import Lezzayer.JDzaOS.Anagraw_n_yifuyla.파일서술자표;
import Lezzayer.JDzaOS.Anagraw_n_yifuyla.Anagraw_n_yifuyla;

/** Java 관리 커널의 조립과 시작을 담당한다. */
public final class 핵심 {
    private final 하드웨어 Ibenk;
    private final 기억공간관리자 기억공간 = new 기억공간관리자(32 * 1024 * 1024);
    private final 쪽관리자 쪽관리 = new 쪽관리자();
    private final Anagraw_n_yifuyla Anagraw_n_yifuyla = new Anagraw_n_yifuyla();
    private final 배정기 배정기 = new 배정기(쪽관리);
    private final 입력관리자 입력관리 = new 입력관리자(256);
    private final 과정 첫과정;
    private final 체계호출 체계호출;

    public 핵심(하드웨어 Ibenk) {
        this.Ibenk = Ibenk;
        첫과정 = 배정기.첫과정(new 파일서술자표(Anagraw_n_yifuyla));
        체계호출 = new 체계호출(Anagraw_n_yifuyla, 쪽관리, 배정기, Ibenk, 입력관리);
    }

    public void 시작() {
        Ibenk.직렬출력("=== JDzaOS 관리 커널 ===\n");
    }

    public void 한단계실행() {
        Ibenk.중앙처리장치멈춤();
    }

    public 기억공간관리자 기억공간() {
        return 기억공간;
    }

    public 쪽관리자 쪽관리() {
        return 쪽관리;
    }

    public Anagraw_n_yifuyla Anagraw_n_yifuyla() {
        return Anagraw_n_yifuyla;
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
