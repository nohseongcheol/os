// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package hrvatski.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Pokreni(String Ime, Runnable Aktivnost) {
        Thread nit_VALUE = new Thread(Aktivnost, Ime);
        nit_VALUE.start();
        return nit_VALUE;
    }
    public static void 기다리기(Thread nit_VALUE) throws InterruptedException { nit_VALUE.join(); }
    public static void 쉬기(long milisekunda) throws InterruptedException { Thread.sleep(milisekunda); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int nit_COUNT) { return Executors.newFixedThreadPool(nit_COUNT); }
}
