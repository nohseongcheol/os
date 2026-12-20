// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int 수;
    synchronized void Al_Etal_rech_Mulinem() { int 앞 = 수; Thread.yield(); 수 = 앞 + 1; }
}
class 할일 implements Runnable {
    셈통 통; 할일(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.Al_Etal_rech_Mulinem(); }
}
class 가닥 extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread jun = new Thread(new 할일(통)); Thread kieb = new Thread(new 할일(통));
        jun.start(); kieb.start(); jun.join(); kieb.join(); System.out.println(통.수); System.out.println(jun.isAlive());
        가닥 셋 = new 가닥(); 셋.start(); 셋.join(); System.out.println(완료);
        try { jun.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 거부"); }
        System.out.println("가닥 완료");
    }
}
