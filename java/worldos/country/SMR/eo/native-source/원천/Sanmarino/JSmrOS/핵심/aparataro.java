// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.핵심;

/** Java 관리 커널과 CPU Unika kodo 사이의 유일한 경계다. */
public interface aparataro {
    void 직렬출력(String enhavo);

    int 포트바이트읽기(int 포트번호);

    void 포트바이트쓰기(int 포트번호, int Valoro);

    void 중앙처리장치멈춤();
}

