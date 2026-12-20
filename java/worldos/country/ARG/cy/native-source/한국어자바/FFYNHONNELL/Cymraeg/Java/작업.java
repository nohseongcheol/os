// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Cymraeg.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Gweithredu_2(String Enw, Runnable Gweithrediad) {
        Thread edefyn_VALUE = new Thread(Gweithrediad, Enw);
        edefyn_VALUE.start();
        return edefyn_VALUE;
    }
    public static void 기다리기(Thread edefyn_VALUE) throws InterruptedException { edefyn_VALUE.join(); }
    public static void 쉬기(long milieiliad) throws InterruptedException { Thread.sleep(milieiliad); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int edefyn_COUNT) { return Executors.newFixedThreadPool(edefyn_COUNT); }
}
