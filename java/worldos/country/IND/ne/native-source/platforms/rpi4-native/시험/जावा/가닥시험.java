// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class बाह्य_आकृति_मान {
    int 수;
    synchronized void जोड() { int 앞 = 수; Thread.yield(); 수 = 앞 + 1; }
}
class कार्य_कार्य implements Runnable {
    बाह्य_आकृति_मान बाह्य_आकृति_निर्देश; कार्य_कार्य(बाह्य_आकृति_मान बाह्य_आकृति_निर्देश) { this.बाह्य_आकृति_निर्देश = बाह्य_आकृति_निर्देश; }
    public void run() { for (int i = 0; i < 20; i++) बाह्य_आकृति_निर्देश.जोड(); }
}
class धागो_मान extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        बाह्य_आकृति_मान बाह्य_आकृति_निर्देश = new बाह्य_आकृति_मान(); Thread एक = new Thread(new कार्य_कार्य(बाह्य_आकृति_निर्देश)); Thread दुई = new Thread(new कार्य_कार्य(बाह्य_आकृति_निर्देश));
        एक.start(); दुई.start(); एक.join(); दुई.join(); System.out.println(बाह्य_आकृति_निर्देश.수); System.out.println(एक.isAlive());
        धागो_मान 셋 = new धागो_मान(); 셋.start(); 셋.join(); System.out.println(완료);
        try { एक.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 अस्वीकार_गर्नुहोस्"); }
        System.out.println("धागो_मान 완료");
    }
}
