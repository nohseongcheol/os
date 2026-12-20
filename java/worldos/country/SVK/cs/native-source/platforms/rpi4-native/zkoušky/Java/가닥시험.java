// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class čítač_HODNOTA {
    int číslo;
    synchronized void znak_plus() { int přední_fotoaparát_HODNOTA = číslo; Thread.yield(); číslo = přední_fotoaparát_HODNOTA + 1; }
}
class úkol_Akce implements Runnable {
    čítač_HODNOTA čítač_odkaz; úkol_Akce(čítač_HODNOTA čítač_odkaz) { this.čítač_odkaz = čítač_odkaz; }
    public void run() { for (int i = 0; i < 20; i++) čítač_odkaz.znak_plus(); }
}
class vlákno_HODNOTA extends Thread { public void run() { synchronized (가닥시험.zámek_HODNOTA) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object zámek_HODNOTA = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        čítač_HODNOTA čítač_odkaz = new čítač_HODNOTA(); Thread jeden = new Thread(new úkol_Akce(čítač_odkaz)); Thread dva = new Thread(new úkol_Akce(čítač_odkaz));
        jeden.start(); dva.start(); jeden.join(); dva.join(); System.out.println(čítač_odkaz.číslo); System.out.println(jeden.isAlive());
        vlákno_HODNOTA 셋 = new vlákno_HODNOTA(); 셋.start(); 셋.join(); System.out.println(완료);
        try { jeden.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 odmítnout_HODNOTA"); }
        System.out.println("vlákno_HODNOTA 완료");
    }
}
