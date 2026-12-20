// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class лічыльнік_значэнне {
    int 수;
    synchronized void знак_складання() { int пярэдняя_камера_значэнне = 수; Thread.yield(); 수 = пярэдняя_камера_значэнне + 1; }
}
class задача_дзеянне implements Runnable {
    лічыльнік_значэнне лічыльнік_Даведачныя_матэрыялы; задача_дзеянне(лічыльнік_значэнне лічыльнік_Даведачныя_матэрыялы) { this.лічыльнік_Даведачныя_матэрыялы = лічыльнік_Даведачныя_матэрыялы; }
    public void run() { for (int i = 0; i < 20; i++) лічыльнік_Даведачныя_матэрыялы.знак_складання(); }
}
class паток_значэнне_5b72a632 extends Thread { public void run() { synchronized (가닥시험.Заблакіраваць) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object Заблакіраваць = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        лічыльнік_значэнне лічыльнік_Даведачныя_матэрыялы = new лічыльнік_значэнне(); Thread адзін = new Thread(new задача_дзеянне(лічыльнік_Даведачныя_матэрыялы)); Thread два = new Thread(new задача_дзеянне(лічыльнік_Даведачныя_матэрыялы));
        адзін.start(); два.start(); адзін.join(); два.join(); System.out.println(лічыльнік_Даведачныя_матэрыялы.수); System.out.println(адзін.isAlive());
        паток_значэнне_5b72a632 셋 = new паток_значэнне_5b72a632(); 셋.start(); 셋.join(); System.out.println(완료);
        try { адзін.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 адхіліць_значэнне"); }
        System.out.println("паток_значэнне_5b72a632 완료");
    }
}
