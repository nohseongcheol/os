// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Ջավա;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Գործարկել(String Անուն, Runnable Գործողություն) {
        Thread շղթա_արժեք = new Thread(Գործողություն, Անուն);
        շղթա_արժեք.start();
        return շղթա_արժեք;
    }
    public static void 기다리기(Thread շղթա_արժեք) throws InterruptedException { շղթա_արժեք.join(); }
    public static void 쉬기(long միլիվայրկյան) throws InterruptedException { Thread.sleep(միլիվայրկյան); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
