// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class kontatur_VALUE {
    int 수;
    synchronized void sinjal_plus_grassett() { int 앞 = 수; Thread.yield(); 수 = 앞 + 1; }
}
class attività_azzjoni implements Runnable {
    kontatur_VALUE kontatur_Referenza; attività_azzjoni(kontatur_VALUE kontatur_Referenza) { this.kontatur_Referenza = kontatur_Referenza; }
    public void run() { for (int i = 0; i < 20; i++) kontatur_Referenza.sinjal_plus_grassett(); }
}
class fil_VALUE extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        kontatur_VALUE kontatur_Referenza = new kontatur_VALUE(); Thread wieħed = new Thread(new attività_azzjoni(kontatur_Referenza)); Thread tnejn = new Thread(new attività_azzjoni(kontatur_Referenza));
        wieħed.start(); tnejn.start(); wieħed.join(); tnejn.join(); System.out.println(kontatur_Referenza.수); System.out.println(wieħed.isAlive());
        fil_VALUE 셋 = new fil_VALUE(); 셋.start(); 셋.join(); System.out.println(완료);
        try { wieħed.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 거부"); }
        System.out.println("fil_VALUE 완료");
    }
}
