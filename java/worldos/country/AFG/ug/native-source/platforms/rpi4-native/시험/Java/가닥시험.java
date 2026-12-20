// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class سانىغۇچ_قىممىتى {
    int سان;
    synchronized void ئېغىر_قوشۇش_بەلگىسى() { int 앞 = سان; Thread.yield(); سان = 앞 + 1; }
}
class ۋەزىپە_ھەرىكەت implements Runnable {
    سانىغۇچ_قىممىتى سانىغۇچ_پايدىلانما; ۋەزىپە_ھەرىكەت(سانىغۇچ_قىممىتى سانىغۇچ_پايدىلانما) { this.سانىغۇچ_پايدىلانما = سانىغۇچ_پايدىلانما; }
    public void run() { for (int i = 0; i < 20; i++) سانىغۇچ_پايدىلانما.ئېغىر_قوشۇش_بەلگىسى(); }
}
class ئېقىم_قىممىتى_5b72a632 extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        سانىغۇچ_قىممىتى سانىغۇچ_پايدىلانما = new سانىغۇچ_قىممىتى(); Thread بىر = new Thread(new ۋەزىپە_ھەرىكەت(سانىغۇچ_پايدىلانما)); Thread ئىككى = new Thread(new ۋەزىپە_ھەرىكەت(سانىغۇچ_پايدىلانما));
        بىر.start(); ئىككى.start(); بىر.join(); ئىككى.join(); System.out.println(سانىغۇچ_پايدىلانما.سان); System.out.println(بىر.isAlive());
        ئېقىم_قىممىتى_5b72a632 셋 = new ئېقىم_قىممىتى_5b72a632(); 셋.start(); 셋.join(); System.out.println(완료);
        try { بىر.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 رەت_قىل"); }
        System.out.println("ئېقىم_قىممىتى_5b72a632 완료");
    }
}
