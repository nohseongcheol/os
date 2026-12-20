// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Città_del_Vaticano.JVatOS.Nucleo;

/** Java 관리 커널과 CPU UNICI_VALORE CODICE_VALORE 사이의 유일한 경계다. */
public interface hardware_VALORE {
    void seriale_output(String Contenuto_VALORE);

    int leggiByteDallaPorta(int hardware_numero_di_porta);

    void scrivere_porta_byte(int hardware_numero_di_porta, int VALORE);

    void arrestaProcessore();
}

