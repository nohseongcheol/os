// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package suomi.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Suorita_2(String Nimi, Runnable Toiminto) {
        Thread säie_ARVO = new Thread(Toiminto, Nimi);
        säie_ARVO.start();
        return säie_ARVO;
    }
    public static void 기다리기(Thread säie_ARVO) throws InterruptedException { säie_ARVO.join(); }
    public static void 쉬기(long millisekunti) throws InterruptedException { Thread.sleep(millisekunti); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int säikeiden_määrä) { return Executors.newFixedThreadPool(säikeiden_määrä); }
}
