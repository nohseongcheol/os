// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;
/** nativo JVM 스케줄러가 관리하는 Esegui_comando Stream_VALORE. 표준 Thread를 감싸지 않는다. */
public final class esecutoreAsincrono {
    public esecutoreAsincrono(AttivitàEseguibile task_Action) {
        throw new Stato_eccezione("nativo JVM의 Italiano Attività thread_VALORE generare 기능이 필요합니다.");
    }
    public native void START_task() throws thread_Stato_eccezione;
    public native void attendiCompletamento() throws EccezioneDiAttesaInterrotta;
    public native boolean èAttivo();
    public static native void REND_task();
}
