// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package اردو.جاوا;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread چلائیں(String نام, Runnable عمل) {
        Thread تھریڈ_قدر = new Thread(عمل, نام);
        تھریڈ_قدر.start();
        return تھریڈ_قدر;
    }
    public static void 기다리기(Thread تھریڈ_قدر) throws InterruptedException { تھریڈ_قدر.join(); }
    public static void 쉬기(long ملی_سیکنڈ) throws InterruptedException { Thread.sleep(ملی_سیکنڈ); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
