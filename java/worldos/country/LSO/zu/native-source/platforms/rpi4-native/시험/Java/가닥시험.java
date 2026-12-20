// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class isibali_inani {
    int 수;
    synchronized void hlanganisa() { int 앞 = 수; Thread.yield(); 수 = 앞 + 1; }
}
class umsebenzi_isenzo implements Runnable {
    isibali_inani isibali_Ireferensi; umsebenzi_isenzo(isibali_inani isibali_Ireferensi) { this.isibali_Ireferensi = isibali_Ireferensi; }
    public void run() { for (int i = 0; i < 20; i++) isibali_Ireferensi.hlanganisa(); }
}
class uhlu_lwemilayezo_inani extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        isibali_inani isibali_Ireferensi = new isibali_inani(); Thread nye = new Thread(new umsebenzi_isenzo(isibali_Ireferensi)); Thread bili = new Thread(new umsebenzi_isenzo(isibali_Ireferensi));
        nye.start(); bili.start(); nye.join(); bili.join(); System.out.println(isibali_Ireferensi.수); System.out.println(nye.isAlive());
        uhlu_lwemilayezo_inani 셋 = new uhlu_lwemilayezo_inani(); 셋.start(); 셋.join(); System.out.println(완료);
        try { nye.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 거부"); }
        System.out.println("uhlu_lwemilayezo_inani 완료");
    }
}
