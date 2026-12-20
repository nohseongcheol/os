// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class काउंटर_मान {
    int संख्या;
    synchronized void धन_चिह्न() { int सामने_मान = संख्या; Thread.yield(); संख्या = सामने_मान + 1; }
}
class कार्य_एक्शन implements Runnable {
    काउंटर_मान काउंटर_संदर्भ; कार्य_एक्शन(काउंटर_मान काउंटर_संदर्भ) { this.काउंटर_संदर्भ = काउंटर_संदर्भ; }
    public void run() { for (int i = 0; i < 20; i++) काउंटर_संदर्भ.धन_चिह्न(); }
}
class थ्रेड_मान extends Thread { public void run() { synchronized (가닥시험.लॉक_मान) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object लॉक_मान = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        काउंटर_मान काउंटर_संदर्भ = new काउंटर_मान(); Thread एक = new Thread(new कार्य_एक्शन(काउंटर_संदर्भ)); Thread दो = new Thread(new कार्य_एक्शन(काउंटर_संदर्भ));
        एक.start(); दो.start(); एक.join(); दो.join(); System.out.println(काउंटर_संदर्भ.संख्या); System.out.println(एक.isAlive());
        थ्रेड_मान 셋 = new थ्रेड_मान(); 셋.start(); 셋.join(); System.out.println(완료);
        try { एक.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 अस्वीकृत_करें_मान"); }
        System.out.println("थ्रेड_मान 완료");
    }
}
