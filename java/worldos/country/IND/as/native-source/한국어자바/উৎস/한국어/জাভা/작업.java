// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.জাভা;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread সঞ্চালন(String নাম, Runnable কাৰ্য্য) {
        Thread আঁহ_মান = new Thread(কাৰ্য্য, নাম);
        আঁহ_মান.start();
        return আঁহ_মান;
    }
    public static void 기다리기(Thread আঁহ_মান) throws InterruptedException { আঁহ_মান.join(); }
    public static void 쉬기(long মিলিছেকেণ্ড) throws InterruptedException { Thread.sleep(মিলিছেকেণ্ড); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
