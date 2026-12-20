// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class ગણક_મૂલ્ય {
    int નંબર;
    synchronized void વત્તા() { int 앞 = નંબર; Thread.yield(); નંબર = 앞 + 1; }
}
class કાર્ય_સંદેશ implements Runnable {
    ગણક_મૂલ્ય ગણક_સંદર્ભ; કાર્ય_સંદેશ(ગણક_મૂલ્ય ગણક_સંદર્ભ) { this.ગણક_સંદર્ભ = ગણક_સંદર્ભ; }
    public void run() { for (int i = 0; i < 20; i++) ગણક_સંદર્ભ.વત્તા(); }
}
class થ્રેડ_મૂલ્ય extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        ગણક_મૂલ્ય ગણક_સંદર્ભ = new ગણક_મૂલ્ય(); Thread એક = new Thread(new કાર્ય_સંદેશ(ગણક_સંદર્ભ)); Thread બે = new Thread(new કાર્ય_સંદેશ(ગણક_સંદર્ભ));
        એક.start(); બે.start(); એક.join(); બે.join(); System.out.println(ગણક_સંદર્ભ.નંબર); System.out.println(એક.isAlive());
        થ્રેડ_મૂલ્ય 셋 = new થ્રેડ_મૂલ્ય(); 셋.start(); 셋.join(); System.out.println(완료);
        try { એક.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 નકારો_મૂલ્ય"); }
        System.out.println("થ્રેડ_મૂલ્ય 완료");
    }
}
