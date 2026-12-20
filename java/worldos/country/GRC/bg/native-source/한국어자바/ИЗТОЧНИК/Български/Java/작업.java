// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Български.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Стартиране(String Име, Runnable Операция) {
        Thread нишка_стойност = new Thread(Операция, Име);
        нишка_стойност.start();
        return нишка_стойност;
    }
    public static void 기다리기(Thread нишка_стойност) throws InterruptedException { нишка_стойност.join(); }
    public static void 쉬기(long милисекунда) throws InterruptedException { Thread.sleep(милисекунда); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
