// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;
/** voerTaakUit thread_WAARDE: 하나의 Uitvoeren_opdracht Stream_WAARDE. Eigen JVM 안에서 opdracht 수를 기준으로 번갈아 실행한다. */
public final class voerTaakUit {
    private voerTaakUit() {}
    public static achtergrondwerker starten(UitvoerbareTaak taak_Actie) { achtergrondwerker thread_WAARDE = new achtergrondwerker(taak_Actie); thread_WAARDE.START_taak(); return thread_WAARDE; }
    public static void wachtTotGereed(achtergrondwerker thread_WAARDE) throws WachtenOnderbroken { thread_WAARDE.wachtTotGereed(); }
    public static boolean leeft(achtergrondwerker thread_WAARDE) { return thread_WAARDE.leeft(); }
    public static void RENDEMENT_taak() { achtergrondwerker.RENDEMENT_taak(); }
}
