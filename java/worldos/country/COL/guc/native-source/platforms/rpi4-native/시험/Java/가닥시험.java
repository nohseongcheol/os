// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int 수;
    synchronized void 더하기() { int 앞 = 수; Thread.yield(); 수 = 앞 + 1; }
}
class aa_innajatü_aa_inra_awai implements Runnable {
    셈통 통; aa_innajatü_aa_inra_awai(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.더하기(); }
}
class akumajia_ipa_ajutuu extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread wane = new Thread(new aa_innajatü_aa_inra_awai(통)); Thread piama = new Thread(new aa_innajatü_aa_inra_awai(통));
        wane.start(); piama.start(); wane.join(); piama.join(); System.out.println(통.수); System.out.println(wane.isAlive());
        akumajia_ipa_ajutuu 셋 = new akumajia_ipa_ajutuu(); 셋.start(); 셋.join(); System.out.println(완료);
        try { wane.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 거부"); }
        System.out.println("akumajia_ipa_ajutuu 완료");
    }
}
