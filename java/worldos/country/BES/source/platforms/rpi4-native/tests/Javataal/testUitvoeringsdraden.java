// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class teller_WAARDE {
    int nummer;
    synchronized void plus() { int voorkant_WAARDE = nummer; Thread.yield(); nummer = voorkant_WAARDE + 1; }
}
class taak_Actie implements Runnable {
    teller_WAARDE teller_verwijzen; taak_Actie(teller_WAARDE teller_verwijzen) { this.teller_verwijzen = teller_verwijzen; }
    public void run() { for (int i = 0; i < 20; i++) teller_verwijzen.plus(); }
}
class thread_WAARDE extends Thread { public void run() { synchronized (testUitvoeringsdraden.vergrendelen_WAARDE) { testUitvoeringsdraden.isVoltooid = 1; } } }
public class testUitvoeringsdraden {
    static Object vergrendelen_WAARDE = new Object(); static int isVoltooid;
    public static void main(String[] a) throws Exception {
        teller_WAARDE teller_verwijzen = new teller_WAARDE(); Thread één = new Thread(new taak_Actie(teller_verwijzen)); Thread twee = new Thread(new taak_Actie(teller_verwijzen));
        één.start(); twee.start(); één.join(); twee.join(); System.out.println(teller_verwijzen.nummer); System.out.println(één.isAlive());
        thread_WAARDE derdeElement = new thread_WAARDE(); derdeElement.start(); derdeElement.join(); System.out.println(isVoltooid);
        try { één.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 weigeren_WAARDE"); }
        System.out.println("thread_WAARDE isVoltooid");
    }
}
