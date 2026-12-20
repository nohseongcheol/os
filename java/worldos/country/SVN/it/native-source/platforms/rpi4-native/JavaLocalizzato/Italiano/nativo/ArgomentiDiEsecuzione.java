// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;
/** nativo JVM이 avvia()에 제공하는 명령행 argomenti. Corso_VALORE 이름은 제외한다. */
public final class ArgomentiDiEsecuzione {
    private ArgomentiDiEsecuzione() {}
    public static native int articolo_CONTA_NUMERI();
    public static native String testo(int indiceOrdinale) throws EccezioneDiIntervallo;
}
