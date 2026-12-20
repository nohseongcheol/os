// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;
/** Eigen JVM 스케줄러가 관리하는 Uitvoeren_opdracht Stream_WAARDE. 표준 Thread를 감싸지 않는다. */
public final class achtergrondwerker {
    public achtergrondwerker(UitvoerbareTaak taak_Actie) {
        throw new Status_uitzondering("Eigen JVM의 Nederlands voerTaakUit thread_WAARDE genereren 기능이 필요합니다.");
    }
    public native void START_taak() throws thread_Status_uitzondering;
    public native void wachtTotGereed() throws WachtenOnderbroken;
    public native boolean leeft();
    public static native void RENDEMENT_taak();
}
