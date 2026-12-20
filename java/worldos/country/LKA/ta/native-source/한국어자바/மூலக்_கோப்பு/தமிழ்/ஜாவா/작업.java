// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package தமிழ்.ஜாவா;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread செயல்படுத்துக(String பெயர், Runnable செயல்) {
        Thread தொடரிழை_மதிப்பு = new Thread(செயல், பெயர்);
        தொடரிழை_மதிப்பு.start();
        return தொடரிழை_மதிப்பு;
    }
    public static void 기다리기(Thread தொடரிழை_மதிப்பு) throws InterruptedException { தொடரிழை_மதிப்பு.join(); }
    public static void 쉬기(long மில்லிவிநாடி) throws InterruptedException { Thread.sleep(மில்லிவிநாடி); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
