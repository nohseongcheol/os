// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class কাউণ্টাৰ_মান {
    int 수;
    synchronized void যোগ() { int 앞 = 수; Thread.yield(); 수 = 앞 + 1; }
}
class কার্য্য_কাৰ্য implements Runnable {
    কাউণ্টাৰ_মান 통; কার্য্য_কাৰ্য(কাউণ্টাৰ_মান 통) { this.통 = 통; }
    public void run() { for (int i = 0; i < 20; i++) 통.যোগ(); }
}
class আঁহ_মান extends Thread { public void run() { synchronized (가닥시험.잠금) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object 잠금 = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        কাউণ্টাৰ_মান 통 = new কাউণ্টাৰ_মান(); Thread এক = new Thread(new কার্য্য_কাৰ্য(통)); Thread দুই = new Thread(new কার্য্য_কাৰ্য(통));
        এক.start(); দুই.start(); এক.join(); দুই.join(); System.out.println(통.수); System.out.println(এক.isAlive());
        আঁহ_মান 셋 = new আঁহ_মান(); 셋.start(); 셋.join(); System.out.println(완료);
        try { এক.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 অস্বীকাৰ_কৰক"); }
        System.out.println("আঁহ_মান 완료");
    }
}
