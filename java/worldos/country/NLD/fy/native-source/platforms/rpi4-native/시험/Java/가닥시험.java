// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int nûmer;
    synchronized void 더하기() { int 앞 = nûmer; Thread.yield(); nûmer = 앞 + 1; }
}
class 할일 implements Runnable {
    셈통 통; 할일(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.더하기(); }
}
class 가닥 extends Thread { public void run() { synchronized (가닥시험.Beskoattele) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object Beskoattele = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread ien = new Thread(new 할일(통)); Thread twa = new Thread(new 할일(통));
        ien.start(); twa.start(); ien.join(); twa.join(); System.out.println(통.nûmer); System.out.println(ien.isAlive());
        가닥 셋 = new 가닥(); 셋.start(); 셋.join(); System.out.println(완료);
        try { ien.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 Ofkarre"); }
        System.out.println("가닥 완료");
    }
}
