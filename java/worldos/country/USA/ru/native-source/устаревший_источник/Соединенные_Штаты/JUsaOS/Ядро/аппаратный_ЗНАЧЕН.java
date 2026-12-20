// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Соединенные_Штаты.JUsaOS.Ядро;

/** Java 관리 커널과 CPU УНИК_ЗНАЧЕН кодовое_значение 사이의 유일한 경계다. */
public interface аппаратный_ЗНАЧЕН {
    void последовательныйВывод(String контент_ЗНАЧЕН);

    int чтение_порт_байт(int аппаратный_номер_порта);

    void запись_порт_байт(int аппаратный_номер_порта, int ЗНАЧЕН);

    void остановитьПроцессор();
}

