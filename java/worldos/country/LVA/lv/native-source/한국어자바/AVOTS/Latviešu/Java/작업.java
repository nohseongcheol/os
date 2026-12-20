// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Latviešu.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Palaist(String Nosaukums, Runnable Darbība) {
        Thread saruna_VALUE = new Thread(Darbība, Nosaukums);
        saruna_VALUE.start();
        return saruna_VALUE;
    }
    public static void 기다리기(Thread saruna_VALUE) throws InterruptedException { saruna_VALUE.join(); }
    public static void 쉬기(long milisekunde) throws InterruptedException { Thread.sleep(milisekunde); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int saruna_COUNT) { return Executors.newFixedThreadPool(saruna_COUNT); }
}
