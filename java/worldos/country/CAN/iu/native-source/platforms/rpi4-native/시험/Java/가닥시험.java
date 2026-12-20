// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class 셈통 {
    int ᓈᓴᐅᑦ;
    synchronized void 더하기() { int 앞 = ᓈᓴᐅᑦ; Thread.yield(); ᓈᓴᐅᑦ = 앞 + 1; }
}
class sujassaq_sugiarut implements Runnable {
    셈통 통; sujassaq_sugiarut(셈통 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.더하기(); }
}
class aqqusiqtarvik_atuutilik extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        셈통 통 = new 셈통(); Thread ᐊᑕᐅᓯᖅ = new Thread(new sujassaq_sugiarut(통)); Thread ᒪᕐᕉᒃ = new Thread(new sujassaq_sugiarut(통));
        ᐊᑕᐅᓯᖅ.start(); ᒪᕐᕉᒃ.start(); ᐊᑕᐅᓯᖅ.join(); ᒪᕐᕉᒃ.join(); System.out.println(통.ᓈᓴᐅᑦ); System.out.println(ᐊᑕᐅᓯᖅ.isAlive());
        aqqusiqtarvik_atuutilik 셋 = new aqqusiqtarvik_atuutilik(); 셋.start(); 셋.join(); System.out.println(완료);
        try { ᐊᑕᐅᓯᖅ.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 거부"); }
        System.out.println("aqqusiqtarvik_atuutilik 완료");
    }
}
