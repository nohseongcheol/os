// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Portugal.JPrtOS.kernel;

/** Java 관리 커널과 CPU ÚNICO_VALOR CÓDIGO_VALOR 사이의 유일한 경계다. */
public interface hardware {
    void 직렬출력(String Contido_VALOR);

    int 포트바이트읽기(int 포트번호);

    void escribir_porto_byte(int 포트번호, int VALOR);

    void 중앙처리장치멈춤();
}

