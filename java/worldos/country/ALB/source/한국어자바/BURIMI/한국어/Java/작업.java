// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Ekzekuto(String Emër, Runnable Veprim) {
        Thread thread_VALUE = new Thread(Veprim, Emër);
        thread_VALUE.start();
        return thread_VALUE;
    }
    public static void 기다리기(Thread thread_VALUE) throws InterruptedException { thread_VALUE.join(); }
    public static void 쉬기(long milisekondë) throws InterruptedException { Thread.sleep(milisekondë); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int thread_COUNT) { return Executors.newFixedThreadPool(thread_COUNT); }
}
