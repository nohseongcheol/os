// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Melayu.Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class 작업 {
    private 작업() {}
    public static Thread Jalan(String Nama, Runnable Aksi) {
        Thread urutan_VALUE = new Thread(Aksi, Nama);
        urutan_VALUE.start();
        return urutan_VALUE;
    }
    public static void 기다리기(Thread urutan_VALUE) throws InterruptedException { urutan_VALUE.join(); }
    public static void 쉬기(long milisaat) throws InterruptedException { Thread.sleep(milisaat); }
    /** 호출자가 shutdown()으로 자원을 반환해야 한다. */
    public static ExecutorService 작업대(int urutan_COUNT) { return Executors.newFixedThreadPool(urutan_COUNT); }
}
