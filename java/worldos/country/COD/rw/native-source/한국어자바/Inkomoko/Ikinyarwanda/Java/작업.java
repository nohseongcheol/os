// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ikinyarwanda.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread ihuriro(String Izina, Runnable Igikorwa) {
        Thread mugenaporogaramu_agaciro = new Thread(Igikorwa, Izina);
        mugenaporogaramu_agaciro.start();
        return mugenaporogaramu_agaciro;
    }
    public static void 기다리기(Thread mugenaporogaramu_agaciro) throws InterruptedException { mugenaporogaramu_agaciro.join(); }
    public static void 쉬기(long milisegonda) throws InterruptedException { Thread.sleep(milisegonda); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int 가닥수) { return Executors.newFixedThreadPool(가닥수); }
}
