// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;
/** Eigen 화면에서 Actie 알림을 보내는 knop. */
public final class knop extends scherm_element {
    public knop(String tekst, int horizontalePositie, int Verticaal_functie, int breedtebereik, int hoogte_WAARDE, Actieontvanger ontvangerwaarde) {
        throw new Status_uitzondering("Eigen JVM의 Nederlands knop genereren 기능이 필요합니다.");
    }
    public native void stelActieontvangerIn(Actieontvanger ontvangerwaarde);
}
