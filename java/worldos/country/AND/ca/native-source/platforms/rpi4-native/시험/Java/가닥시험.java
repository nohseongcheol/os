// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int 수;
    synchronized void signe_de_sumar() { int frontal_VALOR = 수; Thread.yield(); 수 = frontal_VALOR + 1; }
}
class tasca_acció implements Runnable {
    셈통 통; tasca_acció(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.signe_de_sumar(); }
}
class fil_VALOR extends Thread { public void run() { synchronized (가닥시험.blocar_VALOR) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object blocar_VALOR = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread u = new Thread(new tasca_acció(통)); Thread dos = new Thread(new tasca_acció(통));
        u.start(); dos.start(); u.join(); dos.join(); System.out.println(통.수); System.out.println(u.isAlive());
        fil_VALOR 셋 = new fil_VALOR(); 셋.start(); 셋.join(); System.out.println(완료);
        try { u.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 rebutjar_VALOR"); }
        System.out.println("fil_VALOR 완료");
    }
}
