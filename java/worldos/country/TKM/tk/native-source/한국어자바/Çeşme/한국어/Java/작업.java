// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Bitir(String Ad, Runnable iş) {
        Thread akym_baha = new Thread(iş, Ad);
        akym_baha.start();
        return akym_baha;
    }
    public static void 기다리기(Thread akym_baha) throws InterruptedException { akym_baha.join(); }
    public static void 쉬기(long millisekunt) throws InterruptedException { Thread.sleep(millisekunt); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
