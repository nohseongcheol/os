// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ትግርኛ.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread ኣኺድ(String ሽም, Runnable ስጉምቲ) {
        Thread ፈትሊ_ዋጋ = new Thread(ስጉምቲ, ሽም);
        ፈትሊ_ዋጋ.start();
        return ፈትሊ_ዋጋ;
    }
    public static void 기다리기(Thread ፈትሊ_ዋጋ) throws InterruptedException { ፈትሊ_ዋጋ.join(); }
    public static void 쉬기(long ሚሊሴኮንድ) throws InterruptedException { Thread.sleep(ሚሊሴኮንድ); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
