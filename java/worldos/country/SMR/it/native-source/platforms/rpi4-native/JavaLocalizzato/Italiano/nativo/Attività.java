// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;
/** Attività thread_VALORE: 하나의 Esegui_comando Stream_VALORE. nativo JVM 안에서 comando 수를 기준으로 번갈아 실행한다. */
public final class Attività {
    private Attività() {}
    public static esecutoreAsincrono avvia(AttivitàEseguibile task_Action) { esecutoreAsincrono thread_VALORE = new esecutoreAsincrono(task_Action); thread_VALORE.START_task(); return thread_VALORE; }
    public static void attendiCompletamento(esecutoreAsincrono thread_VALORE) throws EccezioneDiAttesaInterrotta { thread_VALORE.attendiCompletamento(); }
    public static boolean èAttivo(esecutoreAsincrono thread_VALORE) { return thread_VALORE.èAttivo(); }
    public static void REND_task() { esecutoreAsincrono.REND_task(); }
}
