// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int earroo;
    synchronized void 더하기() { int 앞 = earroo; Thread.yield(); earroo = 앞 + 1; }
}
class 할일 implements Runnable {
    셈통 통; 할일(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.더하기(); }
}
class 가닥 extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread nane = new Thread(new 할일(통)); Thread daa = new Thread(new 할일(통));
        nane.start(); daa.start(); nane.join(); daa.join(); System.out.println(통.earroo); System.out.println(nane.isAlive());
        가닥 셋 = new 가닥(); 셋.start(); 셋.join(); System.out.println(완료);
        try { nane.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 거부"); }
        System.out.println("가닥 완료");
    }
}
