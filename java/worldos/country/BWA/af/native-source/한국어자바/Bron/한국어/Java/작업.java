// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Loop(String Naam, Runnable Aksie) {
        Thread draad_VALUE = new Thread(Aksie, Naam);
        draad_VALUE.start();
        return draad_VALUE;
    }
    public static void 기다리기(Thread draad_VALUE) throws InterruptedException { draad_VALUE.join(); }
    public static void 쉬기(long millisekonde) throws InterruptedException { Thread.sleep(millisekonde); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int draad_COUNT) { return Executors.newFixedThreadPool(draad_COUNT); }
}
