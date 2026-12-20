// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int 수;
    synchronized void timerna() { int 앞 = 수; Thread.yield(); 수 = 앞 + 1; }
}
class 할일 implements Runnable {
    셈통 통; 할일(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.timerna(); }
}
class 가닥 extends Thread { public void run() { synchronized (가닥시험.Sekkeṛ) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object Sekkeṛ = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread yiwen = new Thread(new 할일(통)); Thread sin = new Thread(new 할일(통));
        yiwen.start(); sin.start(); yiwen.join(); sin.join(); System.out.println(통.수); System.out.println(yiwen.isAlive());
        가닥 셋 = new 가닥(); 셋.start(); 셋.join(); System.out.println(완료);
        try { yiwen.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 Agi"); }
        System.out.println("가닥 완료");
    }
}
