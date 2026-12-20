// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class contor_VALUE {
    int număr;
    synchronized void plus() { int frontală_VALUE = număr; Thread.yield(); număr = frontală_VALUE + 1; }
}
class sarcină_Acțiune implements Runnable {
    contor_VALUE contor_referință; sarcină_Acțiune(contor_VALUE contor_referință) { this.contor_referință = contor_referință; }
    public void run() { for (int i = 0; i < 20; i++) contor_referință.plus(); }
}
class fir_VALUE extends Thread { public void run() { synchronized (가닥시험.blocare_VALUE) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object blocare_VALUE = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        contor_VALUE contor_referință = new contor_VALUE(); Thread unu = new Thread(new sarcină_Acțiune(contor_referință)); Thread doi = new Thread(new sarcină_Acțiune(contor_referință));
        unu.start(); doi.start(); unu.join(); doi.join(); System.out.println(contor_referință.număr); System.out.println(unu.isAlive());
        fir_VALUE 셋 = new fir_VALUE(); 셋.start(); 셋.join(); System.out.println(완료);
        try { unu.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 respinge_VALUE"); }
        System.out.println("fir_VALUE 완료");
    }
}
