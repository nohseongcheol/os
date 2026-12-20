// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class räknare_värde {
    int nummer;
    synchronized void addera() { int framåtvänd_värde = nummer; Thread.yield(); nummer = framåtvänd_värde + 1; }
}
class uppgift_Action implements Runnable {
    räknare_värde räknare_referens; uppgift_Action(räknare_värde räknare_referens) { this.räknare_referens = räknare_referens; }
    public void run() { for (int i = 0; i < 20; i++) räknare_referens.addera(); }
}
class tråd_värde extends Thread { public void run() { synchronized (가닥시험.lås_värde) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object lås_värde = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        räknare_värde räknare_referens = new räknare_värde(); Thread ett = new Thread(new uppgift_Action(räknare_referens)); Thread två = new Thread(new uppgift_Action(räknare_referens));
        ett.start(); två.start(); ett.join(); två.join(); System.out.println(räknare_referens.nummer); System.out.println(ett.isAlive());
        tråd_värde 셋 = new tråd_värde(); 셋.start(); 셋.join(); System.out.println(완료);
        try { ett.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 avvisa_värde"); }
        System.out.println("tråd_värde 완료");
    }
}
