// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.جافا;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class تنفيذ_المهمة {
    private تنفيذ_المهمة() {}
    public static Thread تشغيل(String اسم, Runnable إجراء) {
        Thread محادثة_قيمة = new Thread(إجراء, اسم);
        محادثة_قيمة.start();
        return محادثة_قيمة;
    }
    public static void انتظار_الاكتمال(Thread محادثة_قيمة) throws InterruptedException { محادثة_قيمة.join(); }
    public static void استراحة_وجيزة(long ملي_ثانية) throws InterruptedException { Thread.sleep(ملي_ثانية); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService قيمة_منضدة_العمل(int عدد_العمليات_الجزئية) { return Executors.newFixedThreadPool(عدد_العمليات_الجزئية); }
}
