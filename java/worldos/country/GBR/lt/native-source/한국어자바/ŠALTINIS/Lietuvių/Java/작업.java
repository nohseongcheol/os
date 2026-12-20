// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Lietuvių.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Paleisti(String Pavadinimas_2, Runnable Veiksmas) {
        Thread gija_VALUE = new Thread(Veiksmas, Pavadinimas_2);
        gija_VALUE.start();
        return gija_VALUE;
    }
    public static void 기다리기(Thread gija_VALUE) throws InterruptedException { gija_VALUE.join(); }
    public static void 쉬기(long milisekundė) throws InterruptedException { Thread.sleep(milisekundė); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int gija_COUNT) { return Executors.newFixedThreadPool(gija_COUNT); }
}
