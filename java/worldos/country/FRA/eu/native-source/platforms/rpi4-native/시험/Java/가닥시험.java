// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int 수;
    synchronized void plus() { int aurrekoa_balio = 수; Thread.yield(); 수 = aurrekoa_balio + 1; }
}
class ataza_ekintza implements Runnable {
    셈통 통; ataza_ekintza(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.plus(); }
}
class hari_balio extends Thread { public void run() { synchronized (가닥시험.Blokeatu) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object Blokeatu = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread bat = new Thread(new ataza_ekintza(통)); Thread bi = new Thread(new ataza_ekintza(통));
        bat.start(); bi.start(); bat.join(); bi.join(); System.out.println(통.수); System.out.println(bat.isAlive());
        hari_balio 셋 = new hari_balio(); 셋.start(); 셋.join(); System.out.println(완료);
        try { bat.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 baztertu_balio"); }
        System.out.println("hari_balio 완료");
    }
}
