// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class besoekteller_VALUE {
    int aantal;
    synchronized void plus() { int voor_VALUE = aantal; Thread.yield(); aantal = voor_VALUE + 1; }
}
class taak_aksie implements Runnable {
    besoekteller_VALUE besoekteller_Naslaan; taak_aksie(besoekteller_VALUE besoekteller_Naslaan) { this.besoekteller_Naslaan = besoekteller_Naslaan; }
    public void run() { for (int i = 0; i < 20; i++) besoekteller_Naslaan.plus(); }
}
class draad_VALUE extends Thread { public void run() { synchronized (가닥시험.Grendel) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object Grendel = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        besoekteller_VALUE besoekteller_Naslaan = new besoekteller_VALUE(); Thread een = new Thread(new taak_aksie(besoekteller_Naslaan)); Thread twee = new Thread(new taak_aksie(besoekteller_Naslaan));
        een.start(); twee.start(); een.join(); twee.join(); System.out.println(besoekteller_Naslaan.aantal); System.out.println(een.isAlive());
        draad_VALUE 셋 = new draad_VALUE(); 셋.start(); 셋.join(); System.out.println(완료);
        try { een.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 Verwerp"); }
        System.out.println("draad_VALUE 완료");
    }
}
