// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int čisło;
    synchronized void znamješko_plus() { int 앞 = čisło; Thread.yield(); čisło = 앞 + 1; }
}
class 할일 implements Runnable {
    셈통 통; 할일(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.znamješko_plus(); }
}
class 가닥 extends Thread { public void run() { synchronized (가닥시험.Zawrěć) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object Zawrěć = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread jedyn = new Thread(new 할일(통)); Thread dwaj = new Thread(new 할일(통));
        jedyn.start(); dwaj.start(); jedyn.join(); dwaj.join(); System.out.println(통.čisło); System.out.println(jedyn.isAlive());
        가닥 셋 = new 가닥(); 셋.start(); 셋.join(); System.out.println(완료);
        try { jedyn.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 Wotpokazać"); }
        System.out.println("가닥 완료");
    }
}
