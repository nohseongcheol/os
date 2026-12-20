// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Slovenský.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Spustiť_2(String Názov, Runnable Akcia) {
        Thread vlákno_VALUE = new Thread(Akcia, Názov);
        vlákno_VALUE.start();
        return vlákno_VALUE;
    }
    public static void 기다리기(Thread vlákno_VALUE) throws InterruptedException { vlákno_VALUE.join(); }
    public static void 쉬기(long milisekunda) throws InterruptedException { Thread.sleep(milisekunda); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int počet_vlákien) { return Executors.newFixedThreadPool(počet_vlákien); }
}
