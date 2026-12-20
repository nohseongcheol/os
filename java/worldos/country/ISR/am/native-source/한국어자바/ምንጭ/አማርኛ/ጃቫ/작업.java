// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package አማርኛ.ጃቫ;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread ማስኬጃ(String ስም, Runnable ተግባር) {
        Thread ክር_እሴት = new Thread(ተግባር, ስም);
        ክር_እሴት.start();
        return ክር_እሴት;
    }
    public static void 기다리기(Thread ክር_እሴት) throws InterruptedException { ክር_እሴት.join(); }
    public static void 쉬기(long ሚሊሰከንድ) throws InterruptedException { Thread.sleep(ሚሊሰከንድ); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
