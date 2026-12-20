// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class počítadlo_VALUE {
    int číslo;
    synchronized void plus() { int predný_VALUE = číslo; Thread.yield(); číslo = predný_VALUE + 1; }
}
class úloha_Akcia implements Runnable {
    počítadlo_VALUE počítadlo_zdroj; úloha_Akcia(počítadlo_VALUE počítadlo_zdroj) { this.počítadlo_zdroj = počítadlo_zdroj; }
    public void run() { for (int i = 0; i < 20; i++) počítadlo_zdroj.plus(); }
}
class vlákno_VALUE extends Thread { public void run() { synchronized (가닥시험.zámok_VALUE) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object zámok_VALUE = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        počítadlo_VALUE počítadlo_zdroj = new počítadlo_VALUE(); Thread jeden = new Thread(new úloha_Akcia(počítadlo_zdroj)); Thread dvaja = new Thread(new úloha_Akcia(počítadlo_zdroj));
        jeden.start(); dvaja.start(); jeden.join(); dvaja.join(); System.out.println(počítadlo_zdroj.číslo); System.out.println(jeden.isAlive());
        vlákno_VALUE 셋 = new vlákno_VALUE(); 셋.start(); 셋.join(); System.out.println(완료);
        try { jeden.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 odmietnuť_VALUE"); }
        System.out.println("vlákno_VALUE 완료");
    }
}
