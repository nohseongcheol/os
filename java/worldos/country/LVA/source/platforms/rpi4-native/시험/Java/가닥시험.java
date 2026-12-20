// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class skaitītājs_VALUE {
    int numurs;
    synchronized void pluszīme() { int priekšējā_VALUE = numurs; Thread.yield(); numurs = priekšējā_VALUE + 1; }
}
class uzdevums_darbība implements Runnable {
    skaitītājs_VALUE skaitītājs_Uzziņas; uzdevums_darbība(skaitītājs_VALUE skaitītājs_Uzziņas) { this.skaitītājs_Uzziņas = skaitītājs_Uzziņas; }
    public void run() { for (int i = 0; i < 20; i++) skaitītājs_Uzziņas.pluszīme(); }
}
class saruna_VALUE extends Thread { public void run() { synchronized (가닥시험.bloķēt_VALUE) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object bloķēt_VALUE = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        skaitītājs_VALUE skaitītājs_Uzziņas = new skaitītājs_VALUE(); Thread viens = new Thread(new uzdevums_darbība(skaitītājs_Uzziņas)); Thread divi = new Thread(new uzdevums_darbība(skaitītājs_Uzziņas));
        viens.start(); divi.start(); viens.join(); divi.join(); System.out.println(skaitītājs_Uzziņas.numurs); System.out.println(viens.isAlive());
        saruna_VALUE 셋 = new saruna_VALUE(); 셋.start(); 셋.join(); System.out.println(완료);
        try { viens.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 noraidīt_VALUE"); }
        System.out.println("saruna_VALUE 완료");
    }
}
