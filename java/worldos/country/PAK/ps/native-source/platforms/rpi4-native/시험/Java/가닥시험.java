// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int 수;
    synchronized void د_جمع_نښه() { int 앞 = 수; Thread.yield(); 수 = 앞 + 1; }
}
class دنده_کړ implements Runnable {
    셈통 통; دنده_کړ(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.د_جمع_نښه(); }
}
class مزى_ارزښت extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread یو = new Thread(new دنده_کړ(통)); Thread دوه = new Thread(new دنده_کړ(통));
        یو.start(); دوه.start(); یو.join(); دوه.join(); System.out.println(통.수); System.out.println(یو.isAlive());
        مزى_ارزښت 셋 = new مزى_ارزښت(); 셋.start(); 셋.join(); System.out.println(완료);
        try { یو.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 거부"); }
        System.out.println("مزى_ارزښت 완료");
    }
}
