// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class հաշվիչ_արժեք {
    int 수;
    synchronized void գումարման_նշան() { int 앞 = 수; Thread.yield(); 수 = 앞 + 1; }
}
class խնդիր_գործողություն implements Runnable {
    հաշվիչ_արժեք հաշվիչ_Տեղեկատուներ; խնդիր_գործողություն(հաշվիչ_արժեք հաշվիչ_Տեղեկատուներ) { this.հաշվիչ_Տեղեկատուներ = հաշվիչ_Տեղեկատուներ; }
    public void run() { for (int i = 0; i < 20; i++) հաշվիչ_Տեղեկատուներ.գումարման_նշան(); }
}
class շղթա_արժեք extends Thread { public void run() { synchronized (가닥시험.Կողպել) { 가닥시험.완료 = 1; } } }
public class 가닥시험 {
    static Object Կողպել = new Object(); static int 완료;
    public static void main(String[] a) throws Exception {
        հաշվիչ_արժեք հաշվիչ_Տեղեկատուներ = new հաշվիչ_արժեք(); Thread մեկ = new Thread(new խնդիր_գործողություն(հաշվիչ_Տեղեկատուներ)); Thread երկու = new Thread(new խնդիր_գործողություն(հաշվիչ_Տեղեկատուներ));
        մեկ.start(); երկու.start(); մեկ.join(); երկու.join(); System.out.println(հաշվիչ_Տեղեկատուներ.수); System.out.println(մեկ.isAlive());
        շղթա_արժեք 셋 = new շղթա_արժեք(); 셋.start(); 셋.join(); System.out.println(완료);
        try { մեկ.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 Մերժիր"); }
        System.out.println("շղթա_արժեք 완료");
    }
}
