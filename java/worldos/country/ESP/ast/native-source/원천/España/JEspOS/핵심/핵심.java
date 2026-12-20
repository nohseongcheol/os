// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package España.JEspOS.핵심;

import España.JEspOS.기억공간.기억공간관리자;
import España.JEspOS.기억공간.쪽관리자;
import España.JEspOS.Entrada.입력관리자;
import España.JEspOS.작업.과정;
import España.JEspOS.작업.배정기;
import España.JEspOS.체계호출.체계호출;
import España.JEspOS.Sistema_de_Ficheros.파일서술자표;
import España.JEspOS.Sistema_de_Ficheros.Sistema_de_Ficheros;

/** Java 관리 커널의 조립과 시작을 담당한다. */
public final class 핵심 {
    private final 하드웨어 Preséu;
    private final 기억공간관리자 기억공간 = new 기억공간관리자(32 * 1024 * 1024);
    private final 쪽관리자 쪽관리 = new 쪽관리자();
    private final Sistema_de_Ficheros Sistema_de_Ficheros = new Sistema_de_Ficheros();
    private final 배정기 배정기 = new 배정기(쪽관리);
    private final 입력관리자 입력관리 = new 입력관리자(256);
    private final 과정 첫과정;
    private final 체계호출 체계호출;

    public 핵심(하드웨어 Preséu) {
        this.Preséu = Preséu;
        첫과정 = 배정기.첫과정(new 파일서술자표(Sistema_de_Ficheros));
        체계호출 = new 체계호출(Sistema_de_Ficheros, 쪽관리, 배정기, Preséu, 입력관리);
    }

    public void Executar_2() {
        Preséu.직렬출력("=== JEspOS 관리 커널 ===\n");
    }

    public void 한단계실행() {
        Preséu.중앙처리장치멈춤();
    }

    public 기억공간관리자 기억공간() {
        return 기억공간;
    }

    public 쪽관리자 쪽관리() {
        return 쪽관리;
    }

    public Sistema_de_Ficheros Sistema_de_Ficheros() {
        return Sistema_de_Ficheros;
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
