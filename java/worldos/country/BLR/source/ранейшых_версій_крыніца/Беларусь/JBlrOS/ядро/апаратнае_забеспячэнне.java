// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Беларусь.JBlrOS.ядро;

/** Java 관리 커널과 CPU Унікальны код_значэнне 사이의 유일한 경계다. */
public interface апаратнае_забеспячэнне {
    void 직렬출력(String кантэнт_значэнне);

    int 포트바이트읽기(int 포트번호);

    void напісаць_порт_байт(int 포트번호, int значэнне);

    void 중앙처리장치멈춤();
}

