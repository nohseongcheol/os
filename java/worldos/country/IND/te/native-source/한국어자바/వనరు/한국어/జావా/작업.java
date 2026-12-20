// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.జావా;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread నడుపుము(String పేరు, Runnable చర్య) {
        Thread థ్రెడ్_మూల్యం = new Thread(చర్య, పేరు);
        థ్రెడ్_మూల్యం.start();
        return థ్రెడ్_మూల్యం;
    }
    public static void 기다리기(Thread థ్రెడ్_మూల్యం) throws InterruptedException { థ్రెడ్_మూల్యం.join(); }
    public static void 쉬기(long మిల్లీసెకను) throws InterruptedException { Thread.sleep(మిల్లీసెకను); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
