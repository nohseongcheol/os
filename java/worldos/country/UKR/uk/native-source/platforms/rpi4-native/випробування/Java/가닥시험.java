// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class лічильник_значення {
    int числівник;
    synchronized void плюс() { int фронтальна_камера_значення = числівник; Thread.yield(); числівник = фронтальна_камера_значення + 1; }
}
class справа_Дія implements Runnable {
    лічильник_значення лічильник_довідка; справа_Дія(лічильник_значення лічильник_довідка) { this.лічильник_довідка = лічильник_довідка; }
    public void run() { for (int i = 0; i < 20; i++) лічильник_довідка.плюс(); }
}
class потік_значення_5b72a632 extends Thread { public void run() { synchronized (가닥시험.блокувати_значення) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object блокувати_значення = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        лічильник_значення лічильник_довідка = new лічильник_значення(); Thread один = new Thread(new справа_Дія(лічильник_довідка)); Thread два = new Thread(new справа_Дія(лічильник_довідка));
        один.start(); два.start(); один.join(); два.join(); System.out.println(лічильник_довідка.числівник); System.out.println(один.isAlive());
        потік_значення_5b72a632 셋 = new потік_значення_5b72a632(); 셋.start(); 셋.join(); System.out.println(완료);
        try { один.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 відхилити_значення"); }
        System.out.println("потік_значення_5b72a632 완료");
    }
}
