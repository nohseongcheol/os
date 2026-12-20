// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Republica_Moldova.JMdaOS.nucleu;

/** Java 관리 커널과 CPU UNIQUE_VALUE cod_VALUE 사이의 유일한 경계다. */
public interface hardware {
    void 직렬출력(String Conținut_VALUE);

    int 포트바이트읽기(int 포트번호);

    void scriere_muta_byte(int 포트번호, int VALUE);

    void 중앙처리장치멈춤();
}

