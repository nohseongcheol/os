// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class ڳڻندڙ_قدر {
    int عَدَدُ;
    synchronized void واڌو_جي_نشاني() { int 앞 = عَدَدُ; Thread.yield(); عَدَدُ = 앞 + 1; }
}
class ٽاسڪ_عمل implements Runnable {
    ڳڻندڙ_قدر ڳڻندڙ_حوالو; ٽاسڪ_عمل(ڳڻندڙ_قدر ڳڻندڙ_حوالو) { this.ڳڻندڙ_حوالو = ڳڻندڙ_حوالو; }
    public void run() { for (int i = 0; i < 20; i++) ڳڻندڙ_حوالو.واڌو_جي_نشاني(); }
}
class لڙي_قدر extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        ڳڻندڙ_قدر ڳڻندڙ_حوالو = new ڳڻندڙ_قدر(); Thread هڪ = new Thread(new ٽاسڪ_عمل(ڳڻندڙ_حوالو)); Thread ٻَه = new Thread(new ٽاسڪ_عمل(ڳڻندڙ_حوالو));
        هڪ.start(); ٻَه.start(); هڪ.join(); ٻَه.join(); System.out.println(ڳڻندڙ_حوالو.عَدَدُ); System.out.println(هڪ.isAlive());
        لڙي_قدر 셋 = new لڙي_قدر(); 셋.start(); 셋.join(); System.out.println(완료);
        try { هڪ.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 거부"); }
        System.out.println("لڙي_قدر 완료");
    }
}
