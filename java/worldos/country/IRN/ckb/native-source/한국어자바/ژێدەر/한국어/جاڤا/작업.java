// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.جاڤا;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread ڕادان(String ناو, Runnable ئاکشن) {
        Thread ڕستە_نرخ = new Thread(ئاکشن, ناو);
        ڕستە_نرخ.start();
        return ڕستە_نرخ;
    }
    public static void 기다리기(Thread ڕستە_نرخ) throws InterruptedException { ڕستە_نرخ.join(); }
    public static void 쉬기(long 밀리초) throws InterruptedException { Thread.sleep(밀리초); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
