// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package An_Rìoghachd_Aonaichte.JGbrOS.eitean;

/** Java 관리 커널과 CPU UNIQUE_VALUE CODE_VALUE 사이의 유일한 경계다. */
public interface bathar_cruaidh {
    void 직렬출력(String susbaint_VALUE);

    int 포트바이트읽기(int 포트번호);

    void sgrìobh_port_baidht(int 포트번호, int VALUE);

    void 중앙처리장치멈춤();
}

