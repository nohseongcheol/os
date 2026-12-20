// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int numer;
    synchronized void znamuško_plus() { int 앞 = numer; Thread.yield(); numer = 앞 + 1; }
}
class 할일 implements Runnable {
    셈통 통; 할일(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.znamuško_plus(); }
}
class 가닥 extends Thread { public void run() { synchronized (가닥시험.Zastajiś) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object Zastajiś = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread jaden = new Thread(new 할일(통)); Thread dwa = new Thread(new 할일(통));
        jaden.start(); dwa.start(); jaden.join(); dwa.join(); System.out.println(통.numer); System.out.println(jaden.isAlive());
        가닥 셋 = new 가닥(); 셋.start(); 셋.join(); System.out.println(완료);
        try { jaden.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 Wótpokazaś"); }
        System.out.println("가닥 완료");
    }
}
