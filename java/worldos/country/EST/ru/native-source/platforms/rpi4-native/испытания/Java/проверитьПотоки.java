// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
class счетчик_ЗНАЧЕН {
    int числоЗаписи;
    synchronized void сложитьОперанды() { int лицевая_камера_ЗНАЧЕН = числоЗаписи; Thread.yield(); числоЗаписи = лицевая_камера_ЗНАЧЕН + 1; }
}
class дело_задача implements Runnable {
    счетчик_ЗНАЧЕН счетчик_ссылка; дело_задача(счетчик_ЗНАЧЕН счетчик_ссылка) { this.счетчик_ссылка = счетчик_ссылка; }
    public void run() { for (int i = 0; i < 20; i++) счетчик_ссылка.сложитьОперанды(); }
}
class поток_ЗНАЧЕН_5b72a632 extends Thread { public void run() { synchronized (проверитьПотоки.блокировка_ЗНАЧЕН) { проверитьПотоки.завершено = 1; } } }
public class проверитьПотоки {
    static Object блокировка_ЗНАЧЕН = new Object(); static int завершено;
    public static void main(String[] a) throws Exception {
        счетчик_ЗНАЧЕН счетчик_ссылка = new счетчик_ЗНАЧЕН(); Thread один = new Thread(new дело_задача(счетчик_ссылка)); Thread два = new Thread(new дело_задача(счетчик_ссылка));
        один.start(); два.start(); один.join(); два.join(); System.out.println(счетчик_ссылка.числоЗаписи); System.out.println(один.isAlive());
        поток_ЗНАЧЕН_5b72a632 третийЭлемент = new поток_ЗНАЧЕН_5b72a632(); третийЭлемент.start(); третийЭлемент.join(); System.out.println(завершено);
        try { один.start(); } catch (IllegalThreadStateException e) { System.out.println("재시작 отклонить_ЗНАЧЕН"); }
        System.out.println("поток_ЗНАЧЕН_5b72a632 завершено");
    }
}
