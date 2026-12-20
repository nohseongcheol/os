// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Выканаць(String Назва, Runnable Дзеянне) {
        Thread паток_значэнне_5b72a632 = new Thread(Дзеянне, Назва);
        паток_значэнне_5b72a632.start();
        return паток_значэнне_5b72a632;
    }
    public static void 기다리기(Thread паток_значэнне_5b72a632) throws InterruptedException { паток_значэнне_5b72a632.join(); }
    public static void 쉬기(long мілісекунда) throws InterruptedException { Thread.sleep(мілісекунда); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
