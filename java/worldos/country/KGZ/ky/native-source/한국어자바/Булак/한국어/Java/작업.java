// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Жүргүзүү(String Аты, Runnable Аракети) {
        Thread трэд_маани = new Thread(Аракети, Аты);
        трэд_маани.start();
        return трэд_маани;
    }
    public static void 기다리기(Thread трэд_маани) throws InterruptedException { трэд_маани.join(); }
    public static void 쉬기(long миллисекунд) throws InterruptedException { Thread.sleep(миллисекунд); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
