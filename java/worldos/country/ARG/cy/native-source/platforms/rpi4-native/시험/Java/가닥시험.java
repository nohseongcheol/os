// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class rhifydd_VALUE {
    int 수;
    synchronized void adio() { int 앞 = 수; Thread.yield(); 수 = 앞 + 1; }
}
class tasg_gweithred implements Runnable {
    rhifydd_VALUE rhifydd_cyfeiriad; tasg_gweithred(rhifydd_VALUE rhifydd_cyfeiriad) { this.rhifydd_cyfeiriad = rhifydd_cyfeiriad; }
    public void run() { for (int i = 0; i < 20; i++) rhifydd_cyfeiriad.adio(); }
}
class edefyn_VALUE extends Thread { public void run() { synchronized (가닥시험.Cloi) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object Cloi = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        rhifydd_VALUE rhifydd_cyfeiriad = new rhifydd_VALUE(); Thread un = new Thread(new tasg_gweithred(rhifydd_cyfeiriad)); Thread dau = new Thread(new tasg_gweithred(rhifydd_cyfeiriad));
        un.start(); dau.start(); un.join(); dau.join(); System.out.println(rhifydd_cyfeiriad.수); System.out.println(un.isAlive());
        edefyn_VALUE 셋 = new edefyn_VALUE(); 셋.start(); 셋.join(); System.out.println(완료);
        try { un.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 gwrthod_VALUE"); }
        System.out.println("edefyn_VALUE 완료");
    }
}
