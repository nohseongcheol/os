// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.Kern;

/** Java 관리 커널과 CPU UNIEK_WAARDE CODE_WAARDE 사이의 유일한 경계다. */
public interface hardware_WAARDE {
    void seriëleUitvoer(String Inhoud_WAARDE);

    int leesPoortbyte(int hardware_poortnummer);

    void schrijven_poort_byte(int hardware_poortnummer, int WAARDE);

    void stopProcessor();
}

