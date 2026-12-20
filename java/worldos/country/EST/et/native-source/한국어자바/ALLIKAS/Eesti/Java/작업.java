// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Eesti.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Käivita_2(String Nimi_2, Runnable Nimi) {
        Thread lõim_VALUE = new Thread(Nimi, Nimi_2);
        lõim_VALUE.start();
        return lõim_VALUE;
    }
    public static void 기다리기(Thread lõim_VALUE) throws InterruptedException { lõim_VALUE.join(); }
    public static void 쉬기(long millisekund) throws InterruptedException { Thread.sleep(millisekund); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int lõim_COUNT) { return Executors.newFixedThreadPool(lõim_COUNT); }
}
