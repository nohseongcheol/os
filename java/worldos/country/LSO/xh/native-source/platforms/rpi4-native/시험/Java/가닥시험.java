// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class ikhawunta_ixabiso {
    int inamba;
    synchronized void uphawu_lokudibanisa_olungqindilili() { int 앞 = inamba; Thread.yield(); inamba = 앞 + 1; }
}
class umsebenzi_Isenzo implements Runnable {
    ikhawunta_ixabiso ikhawunta_Isalathiso; umsebenzi_Isenzo(ikhawunta_ixabiso ikhawunta_Isalathiso) { this.ikhawunta_Isalathiso = ikhawunta_Isalathiso; }
    public void run() { for (int i = 0; i < 20; i++) ikhawunta_Isalathiso.uphawu_lokudibanisa_olungqindilili(); }
}
class ithredi_ixabiso extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        ikhawunta_ixabiso ikhawunta_Isalathiso = new ikhawunta_ixabiso(); Thread inye = new Thread(new umsebenzi_Isenzo(ikhawunta_Isalathiso)); Thread bini = new Thread(new umsebenzi_Isenzo(ikhawunta_Isalathiso));
        inye.start(); bini.start(); inye.join(); bini.join(); System.out.println(ikhawunta_Isalathiso.inamba); System.out.println(inye.isAlive());
        ithredi_ixabiso 셋 = new ithredi_ixabiso(); 셋.start(); 셋.join(); System.out.println(완료);
        try { inye.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 거부"); }
        System.out.println("ithredi_ixabiso 완료");
    }
}
