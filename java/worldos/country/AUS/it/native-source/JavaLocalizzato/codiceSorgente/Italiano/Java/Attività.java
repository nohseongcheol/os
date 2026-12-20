// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class Attività {
    private Attività() {}
    public static Thread avvia(String Nome, Runnable Azione) {
        Thread thread_VALORE = new Thread(Azione, Nome);
        thread_VALORE.start();
        return thread_VALORE;
    }
    public static void attendiCompletamento(Thread thread_VALORE) throws InterruptedException { thread_VALORE.join(); }
    public static void sospendiBrevemente(long millisecondo) throws InterruptedException { Thread.sleep(millisecondo); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService Workbench_VALORE(int Conteggio_dei_thread) { return Executors.newFixedThreadPool(Conteggio_dei_thread); }
}
